package org.appdevforall.dexstudio.actions.debug

import androidx.annotation.DrawableRes
import org.appdevforall.dexstudio.actions.ActionData
import org.appdevforall.dexstudio.viewmodel.DebuggerConnectionState

abstract class AbstractStepAction(
	@DrawableRes iconRes: Int,
) : AbstractDebuggerAction(iconRes) {
	override fun checkEnabled(data: ActionData): Boolean {
		val client = debugClient ?: return false
		return client.connectionState >= DebuggerConnectionState.AWAITING_BREAKPOINT
	}
}
