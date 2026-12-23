package org.appdevforall.dexstudio.lsp.kotlin.completion

import io.github.rosemoe.sora.widget.CodeEditor
import org.appdevforall.dexstudio.editor.api.ILspEditor
import org.appdevforall.dexstudio.lsp.edits.DefaultEditHandler
import org.appdevforall.dexstudio.lsp.models.Command

/**
 * Implementation of [DefaultEditHandler] which avoids reflection in
 * [DefaultEditHandler.executeCommand].
 *
 * @author Akash Yadav
 */
open class BaseKotlinEditHandler : DefaultEditHandler() {
	override fun executeCommand(
		editor: CodeEditor,
		command: Command?,
	) {
		if (editor is ILspEditor) {
			editor.executeCommand(command)
			return
		}
		super.executeCommand(editor, command)
	}
}
