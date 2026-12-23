package org.appdevforall.dexstudio.shortcuts.groups

import android.view.KeyEvent
import org.appdevforall.dexstudio.actions.file.CloseFileAction
import org.appdevforall.dexstudio.actions.file.SaveFileAction
import org.appdevforall.dexstudio.resources.R
import org.appdevforall.dexstudio.shortcuts.Keybinding
import org.appdevforall.dexstudio.shortcuts.ShortcutContext

internal class FileManagementGroup : ShortcutGroup {
	override fun shortcuts(): List<Keybinding> =
		listOf(
			defaultBinding(ctrl(KeyEvent.KEYCODE_S), SaveFileAction.ID, ShortcutContext.EDITOR),
			defaultBinding(ctrl(KeyEvent.KEYCODE_F4), CloseFileAction.ID, ShortcutContext.EDITOR),
		)
}
