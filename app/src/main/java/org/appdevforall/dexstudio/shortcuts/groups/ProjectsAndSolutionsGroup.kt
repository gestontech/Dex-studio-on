package org.appdevforall.dexstudio.shortcuts.groups

import android.view.KeyEvent
import org.appdevforall.dexstudio.actions.main.CloneRepositoryAction
import org.appdevforall.dexstudio.actions.main.CreateProjectAction
import org.appdevforall.dexstudio.actions.main.OpenProjectAction
import org.appdevforall.dexstudio.resources.R
import org.appdevforall.dexstudio.shortcuts.Keybinding
import org.appdevforall.dexstudio.shortcuts.ShortcutContext

internal class ProjectsAndSolutionsGroup : ShortcutGroup {
	override fun shortcuts(): List<Keybinding> =
		listOf(
			defaultBinding(ctrl(KeyEvent.KEYCODE_N), CreateProjectAction.ID, ShortcutContext.MAIN),
			defaultBinding(ctrl(KeyEvent.KEYCODE_O), OpenProjectAction.ID, ShortcutContext.MAIN),
			defaultBinding(ctrlShift(KeyEvent.KEYCODE_O), CloneRepositoryAction.ID, ShortcutContext.MAIN),
		)
}
