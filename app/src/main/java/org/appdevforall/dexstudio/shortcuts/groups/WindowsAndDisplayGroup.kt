package org.appdevforall.dexstudio.shortcuts.groups

import android.view.KeyEvent
import org.appdevforall.dexstudio.actions.main.OpenTerminalAction
import org.appdevforall.dexstudio.actions.main.PreferencesAction
import org.appdevforall.dexstudio.actions.sidebar.FileTreeSidebarAction
import org.appdevforall.dexstudio.actions.sidebar.PreferencesSidebarAction
import org.appdevforall.dexstudio.actions.sidebar.TerminalSidebarAction
import org.appdevforall.dexstudio.commands.DismissCommand
import org.appdevforall.dexstudio.commands.OpenKeymapFileCommand
import org.appdevforall.dexstudio.commands.ShowBottomPanelCommand
import org.appdevforall.dexstudio.commands.ShowSidebarCommand
import org.appdevforall.dexstudio.resources.R
import org.appdevforall.dexstudio.shortcuts.Keybinding
import org.appdevforall.dexstudio.shortcuts.ShortcutContext

internal class WindowsAndDisplayGroup : ShortcutGroup {
	override fun shortcuts(): List<Keybinding> =
		listOf(
			defaultBinding(alt(KeyEvent.KEYCODE_F12), TerminalSidebarAction.ID, ShortcutContext.EDITOR),
			defaultBinding(alt(KeyEvent.KEYCODE_F12), OpenTerminalAction.ID, ShortcutContext.MAIN),
			defaultBinding(ctrlAlt(KeyEvent.KEYCODE_S), PreferencesSidebarAction.ID, ShortcutContext.EDITOR),
			defaultBinding(ctrlAlt(KeyEvent.KEYCODE_S), PreferencesAction.ID, ShortcutContext.MAIN),
			editorCommandBinding(
				alt(KeyEvent.KEYCODE_1),
				ShowSidebarCommand.ID,
				mapOf(ShowSidebarCommand.PARAM_DESTINATION to FileTreeSidebarAction.ID),
			),
			editorCommandBinding(
				// Android Studio binds no key to its Build window; Alt+4 is its Run window, where build output shows.
				alt(KeyEvent.KEYCODE_4),
				ShowBottomPanelCommand.ID,
				mapOf(ShowBottomPanelCommand.PARAM_TAB to "buildOutput"),
			),
			editorCommandBinding(unmodified(KeyEvent.KEYCODE_ESCAPE), DismissCommand.ID, emptyMap()),
			editorCommandBinding(ctrlShift(KeyEvent.KEYCODE_COMMA), OpenKeymapFileCommand.ID, emptyMap()),
		)
}
