package org.appdevforall.dexstudio.shortcuts

import org.appdevforall.dexstudio.shortcuts.groups.FileManagementGroup
import org.appdevforall.dexstudio.shortcuts.groups.ProjectsAndSolutionsGroup
import org.appdevforall.dexstudio.shortcuts.groups.SearchAndReplaceGroup
import org.appdevforall.dexstudio.shortcuts.groups.ShortcutGroup
import org.appdevforall.dexstudio.shortcuts.groups.WindowsAndDisplayGroup

/**
 * Provides the set of available shortcut groups for the IDE.
 */
class ShortcutGroupProvider {
	/** Returns every built-in group, in the order their bindings enter the default keymap. */
	fun all(): List<ShortcutGroup> =
		listOf(
			ProjectsAndSolutionsGroup(),
			WindowsAndDisplayGroup(),
			FileManagementGroup(),
			SearchAndReplaceGroup(),
		)
}
