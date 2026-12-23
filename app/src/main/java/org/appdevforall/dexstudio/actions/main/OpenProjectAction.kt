package org.appdevforall.dexstudio.actions.main

import android.content.Context
import android.graphics.drawable.Drawable
import androidx.core.content.ContextCompat
import org.appdevforall.dexstudio.R
import org.appdevforall.dexstudio.actions.ActionData
import org.appdevforall.dexstudio.actions.ActionItem
import org.appdevforall.dexstudio.actions.markInvisible
import org.appdevforall.dexstudio.activities.MainActivity
import org.appdevforall.dexstudio.idetooltips.TooltipTag

class OpenProjectAction(
	context: Context,
) : ActionItem {
	override val id: String = ID

	companion object {
		const val ID = "ide.main.openProject"
	}

	override var label: String = context.getString(R.string.msg_open_existing_project)
	override var visible: Boolean = true
	override var enabled: Boolean = true
	override var icon: Drawable? = ContextCompat.getDrawable(context, R.drawable.ic_folder_open)
	override var requiresUIThread: Boolean = true
	override var location: ActionItem.Location = ActionItem.Location.MAIN_SCREEN
	override val order: Int = 1

	override fun retrieveTooltipTag(isReadOnlyContext: Boolean): String = TooltipTag.PROJECT_OPEN

	override fun prepare(data: ActionData) {
		super.prepare(data)
		val context = data.get(Context::class.java)
		if (context !is MainActivity) {
			markInvisible()
		}
	}

	override suspend fun execAction(data: ActionData): Any {
		val context = data.get(Context::class.java) as? MainActivity ?: return false
		return context.showOpenProject()
	}
}
