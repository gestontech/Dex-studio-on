package org.appdevforall.dexstudio.actions.debug

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import org.appdevforall.dexstudio.R
import org.appdevforall.dexstudio.actions.ActionData
import org.appdevforall.dexstudio.actions.requireContext
import org.appdevforall.dexstudio.idetooltips.TooltipTag
import org.appdevforall.dexstudio.lsp.IDEDebugClientImpl
import org.appdevforall.dexstudio.utils.IntentUtils
import kotlin.time.Duration.Companion.seconds

/**
 * @author Akash Yadav
 */
class RestartVmAction(
	context: Context,
) : AbstractDebuggerAction(R.drawable.ic_restart) {
	override val id = "ide.debug.restart-vm"
	override var label = context.getString(R.string.debugger_restart)
	override val order = 5
	override var tooltipTag = TooltipTag.DEBUGGER_ACTION_RESTART

	companion object {
		val RESTART_DELAY = 1.seconds
	}

	override suspend fun execAction(data: ActionData) {
		val context = data.requireContext()

		val client = IDEDebugClientImpl.getInstance() ?: return

		// kill the current VM
		client.killVm()

		// wait for some time
		delay(RESTART_DELAY)

		// then launch the debugee again
		IDEDebugClientImpl.getInstance()?.let { safeClient ->
			withContext(Dispatchers.Main.immediate) {
				IntentUtils.launchApp(
					context = context,
					packageName = safeClient.debugeePackage,
					debug = true,
				)
			}
		}
	}
}
