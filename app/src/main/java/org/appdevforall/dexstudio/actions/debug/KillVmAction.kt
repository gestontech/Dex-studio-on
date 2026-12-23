package org.appdevforall.dexstudio.actions.debug

import android.content.Context
import org.appdevforall.dexstudio.R
import org.appdevforall.dexstudio.actions.ActionData
import org.appdevforall.dexstudio.idetooltips.TooltipTag

/**
 * @author Akash Yadav
 */
class KillVmAction(
	context: Context,
) : AbstractDebuggerAction(R.drawable.ic_stop) {
	override val id = "ide.debug.stop-vm"
	override var label = context.getString(R.string.debugger_kill)
	override val order = 4
	override var tooltipTag = TooltipTag.DEBUGGER_ACTION_KILL

	override suspend fun execAction(data: ActionData) {
		debugClient?.killVm()
	}
}
