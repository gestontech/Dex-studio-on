package org.appdevforall.dexstudio.shortcuts.groups

import android.view.KeyEvent
import org.appdevforall.dexstudio.actions.etc.FindInFileAction
import org.appdevforall.dexstudio.actions.etc.FindInProjectAction
import org.appdevforall.dexstudio.actions.etc.ReplaceInProjectAction
import org.appdevforall.dexstudio.commands.FindFilesCommand
import org.appdevforall.dexstudio.resources.R
import org.appdevforall.dexstudio.shortcuts.Keybinding
import org.appdevforall.dexstudio.shortcuts.ShortcutContext

internal class SearchAndReplaceGroup : ShortcutGroup {
	override fun shortcuts(): List<Keybinding> =
		listOf(
			defaultBinding(ctrlShift(KeyEvent.KEYCODE_F), FindInProjectAction.ID, ShortcutContext.EDITOR),
			defaultBinding(ctrl(KeyEvent.KEYCODE_F), FindInFileAction.ID, ShortcutContext.EDITOR),
			defaultBinding(ctrlShift(KeyEvent.KEYCODE_R), ReplaceInProjectAction.ID, ShortcutContext.EDITOR),
			editorCommandBinding(ctrlShift(KeyEvent.KEYCODE_N), FindFilesCommand.ID, emptyMap()),
		)
}
