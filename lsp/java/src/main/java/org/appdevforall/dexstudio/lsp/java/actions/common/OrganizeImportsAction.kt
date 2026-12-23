package org.appdevforall.dexstudio.lsp.java.actions.common

import com.google.googlejavaformat.java.FormatterException
import com.google.googlejavaformat.java.ImportOrderer
import io.github.rosemoe.sora.widget.CodeEditor
import org.appdevforall.dexstudio.actions.ActionData
import org.appdevforall.dexstudio.actions.hasRequiredData
import org.appdevforall.dexstudio.actions.markInvisible
import org.appdevforall.dexstudio.actions.requireEditor
import org.appdevforall.dexstudio.editor.api.IEditor
import org.appdevforall.dexstudio.idetooltips.TooltipTag
import org.appdevforall.dexstudio.lsp.java.JavaLanguageServer
import org.appdevforall.dexstudio.lsp.java.actions.BaseJavaCodeAction
import org.appdevforall.dexstudio.lsp.java.models.JavaServerSettings
import org.appdevforall.dexstudio.resources.R.string
import org.slf4j.LoggerFactory

class OrganizeImportsAction : BaseJavaCodeAction() {
	override val id: String = "lsp_java_organizeImports"
	override var label: String = ""
	override val titleTextRes: Int = string.action_organize_imports
	override var tooltipTag: String = TooltipTag.EDITOR_CODE_ACTIONS_ORGANIZE_IMPORTS

	companion object {
		private val log = LoggerFactory.getLogger(OrganizeImportsAction::class.java)
	}

	override fun prepare(data: ActionData) {
		super.prepare(data)
		if (!visible) {
			return
		}

		if (!data.hasRequiredData(CodeEditor::class.java)) {
			markInvisible()
			return
		}

		visible = true
		enabled = true
	}

	override suspend fun execAction(data: ActionData): Any {
		val watch =
			org.appdevforall.dexstudio.utils
				.StopWatch("Organize imports")
		return try {
			val editor = data.requireEditor()
			val content = editor.text
			val server = data[JavaLanguageServer::class.java]
			val settings = server!!.settings as JavaServerSettings
			val output = ImportOrderer.reorderImports(content.toString(), settings.style)
			watch.log()
			output
		} catch (e: FormatterException) {
			log.error("Failed to reorder imports", e)
			false
		}
	}

	override fun postExec(
		data: ActionData,
		result: Any,
	) {
		super.postExec(data, result)
		if (result is String) {
			if (result.isNotEmpty()) {
				val editor = data.requireEditor()
				val cursor = editor.cursor.left()

				editor.text.apply {
					val endLine = getLine(lineCount - 1)
					replace(0, 0, lineCount - 1, endLine.length + endLine.lineSeparator.length, result)
				}

				(editor as? IEditor?)?.also {
					it.setSelectionAround(cursor)
					editor.ensureSelectionVisible()
				}
			}
		}
	}
}
