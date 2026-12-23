package org.appdevforall.dexstudio.lsp.api

import com.google.common.truth.Truth.assertThat
import org.appdevforall.dexstudio.lsp.models.CompletionParams
import org.appdevforall.dexstudio.lsp.models.CompletionResult
import org.appdevforall.dexstudio.lsp.models.DefinitionParams
import org.appdevforall.dexstudio.lsp.models.DefinitionResult
import org.appdevforall.dexstudio.lsp.models.DiagnosticItem
import org.appdevforall.dexstudio.lsp.models.DiagnosticResult
import org.appdevforall.dexstudio.lsp.models.ExpandSelectionParams
import org.appdevforall.dexstudio.lsp.models.PerformCodeActionParams
import org.appdevforall.dexstudio.lsp.models.ReferenceParams
import org.appdevforall.dexstudio.lsp.models.ReferenceResult
import org.appdevforall.dexstudio.lsp.models.ShowDocumentParams
import org.appdevforall.dexstudio.lsp.models.ShowDocumentResult
import org.appdevforall.dexstudio.lsp.models.SignatureHelp
import org.appdevforall.dexstudio.lsp.models.SignatureHelpParams
import org.appdevforall.dexstudio.models.Location
import org.appdevforall.dexstudio.models.Range
import org.appdevforall.dexstudio.projects.api.Workspace
import org.junit.Test
import java.io.File
import java.nio.file.Path

class DefaultLanguageServerRegistryTest {
	@Test
	fun `a server registered after the client connects receives the client`() {
		val registry = DefaultLanguageServerRegistry()
		val client = NoOpClient()
		registry.connectClient(client)

		val late = RecordingServer("late")
		registry.register(late)

		assertThat(late.client).isSameInstanceAs(client)
		registry.destroy()
	}

	@Test
	fun `a destroyed registry does not hand its old client to new servers`() {
		val registry = DefaultLanguageServerRegistry()
		registry.connectClient(NoOpClient())
		registry.destroy()

		val server = RecordingServer("fresh")
		registry.register(server)

		assertThat(server.client).isNull()
		registry.destroy()
	}

	@Test
	fun `a server whose shutdown hits a LinkageError does not stop the others or the clear`() {
		// mRegister is a HashMap; one-letter ids hash to 97, 98, 99 and iterate a, b, c, so the broken server is in the middle.
		val registry = DefaultLanguageServerRegistry()
		val a = RecordingServer("a")
		val b = RecordingServer("b") { throw NoSuchMethodError("keySet") }
		val c = RecordingServer("c")
		registry.register(a)
		registry.register(b)
		registry.register(c)

		registry.destroy()

		assertThat(a.shutdownCalls).isEqualTo(1)
		assertThat(c.shutdownCalls).isEqualTo(1)
		assertThat(registry.getServer("a")).isNull()
		assertThat(registry.getServer("b")).isNull()
		assertThat(registry.getServer("c")).isNull()
	}

	@Test
	fun `a fatal shutdown error still shuts down the other servers, clears the register and propagates`() {
		// Same iteration order as above: a, b, c, with the failing server in the middle.
		val registry = DefaultLanguageServerRegistry()
		val a = RecordingServer("a")
		val b = RecordingServer("b") { throw StackOverflowError() }
		val c = RecordingServer("c")
		registry.register(a)
		registry.register(b)
		registry.register(c)

		val thrown = runCatching { registry.destroy() }.exceptionOrNull()

		assertThat(thrown).isInstanceOf(StackOverflowError::class.java)
		assertThat(a.shutdownCalls).isEqualTo(1)
		assertThat(c.shutdownCalls).isEqualTo(1)
		assertThat(registry.getServer("a")).isNull()
		assertThat(registry.getServer("b")).isNull()
		assertThat(registry.getServer("c")).isNull()
	}

	private class RecordingServer(
		override val serverId: String,
		private val onShutdown: () -> Unit = {},
	) : ILanguageServer {
		var shutdownCalls = 0
		override var client: ILanguageClient? = null

		override fun shutdown() {
			shutdownCalls++
			onShutdown()
		}

		override fun connectClient(client: ILanguageClient?) {
			this.client = client
		}

		override fun applySettings(settings: IServerSettings?) = Unit

		override fun setupWithProject(workspace: Workspace) = Unit

		override fun complete(params: CompletionParams?): CompletionResult = CompletionResult.EMPTY

		override suspend fun findReferences(params: ReferenceParams): ReferenceResult = ReferenceResult.empty()

		override suspend fun findDefinition(params: DefinitionParams): DefinitionResult = DefinitionResult.empty()

		override suspend fun expandSelection(params: ExpandSelectionParams): Range = params.selection

		override suspend fun signatureHelp(params: SignatureHelpParams): SignatureHelp = SignatureHelp.empty()

		override suspend fun analyze(file: Path): DiagnosticResult = DiagnosticResult.NO_UPDATE
	}

	private class NoOpClient : ILanguageClient {
		override fun getDiagnosticAt(
			file: File,
			line: Int,
			column: Int,
		): DiagnosticItem? = null

		override fun performCodeAction(params: PerformCodeActionParams) = Unit

		override fun publishDiagnostics(result: DiagnosticResult) = Unit

		override fun showDocument(params: ShowDocumentParams): ShowDocumentResult = ShowDocumentResult(false)

		override fun showLocations(locations: List<Location>) = Unit
	}
}
