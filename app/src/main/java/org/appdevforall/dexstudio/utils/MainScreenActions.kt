package org.appdevforall.dexstudio.utils

import android.content.Context
import org.appdevforall.dexstudio.actions.ActionItem
import org.appdevforall.dexstudio.actions.ActionsRegistry
import org.appdevforall.dexstudio.actions.main.CloneRepositoryAction
import org.appdevforall.dexstudio.actions.main.CreateProjectAction
import org.appdevforall.dexstudio.actions.main.DeleteProjectAction
import org.appdevforall.dexstudio.actions.main.DocsAction
import org.appdevforall.dexstudio.actions.main.DonateAction
import org.appdevforall.dexstudio.actions.main.OpenProjectAction
import org.appdevforall.dexstudio.actions.main.OpenTerminalAction
import org.appdevforall.dexstudio.actions.main.PreferencesAction

/**
 * Takes care of registering actions to the actions registry for the main screen.
 */
object MainScreenActions {
	@JvmStatic
	fun register(context: Context) {
		clear()
		val registry = ActionsRegistry.getInstance()
		registry.registerAction(CreateProjectAction(context))
		registry.registerAction(OpenProjectAction(context))
		registry.registerAction(CloneRepositoryAction(context))
		registry.registerAction(DeleteProjectAction(context))
		registry.registerAction(OpenTerminalAction(context))
		registry.registerAction(PreferencesAction(context))
		registry.registerAction(DonateAction(context))
		registry.registerAction(DocsAction(context))
	}

	@JvmStatic
	fun clear() {
		ActionsRegistry.getInstance().clearActions(ActionItem.Location.MAIN_SCREEN)
	}
}
