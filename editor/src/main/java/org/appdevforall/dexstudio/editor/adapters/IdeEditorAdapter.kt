package org.appdevforall.dexstudio.editor.adapters

import android.view.View
import org.appdevforall.dexstudio.actions.MutableTextTarget
import org.appdevforall.dexstudio.editor.ui.IDEEditor

class IdeEditorAdapter(
	private val editor: IDEEditor,
) : MutableTextTarget {
	override fun copyText() = editor.copyText()

	override fun cut() = editor.cutText()

	override fun paste() = editor.pasteText()

	override fun selectAll() = editor.selectAll()

	override fun hasSelection() = editor.cursor.isSelected

	override fun isEditable() = editor.isEditable

	override fun getSelectedText(): String? {
		if (!editor.cursor.isSelected) return null
		val cursor = editor.cursor
		return editor.text.subSequence(cursor.left, cursor.right).toString()
	}

	override fun getAnchorView(): View = editor
}
