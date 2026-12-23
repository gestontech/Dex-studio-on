/*
 *  This file is part of AndroidIDE.
 *
 *  AndroidIDE is free software: you can redistribute it and/or modify
 *  it under the terms of the GNU General Public License as published by
 *  the Free Software Foundation, either version 3 of the License, or
 *  (at your option) any later version.
 *
 *  AndroidIDE is distributed in the hope that it will be useful,
 *  but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *  GNU General Public License for more details.
 *
 *  You should have received a copy of the GNU General Public License
 *   along with AndroidIDE.  If not, see <https://www.gnu.org/licenses/>.
 */

package org.appdevforall.dexstudio.actions.etc

import android.content.Context
import androidx.core.content.ContextCompat
import org.appdevforall.dexstudio.R
import org.appdevforall.dexstudio.actions.ActionData
import org.appdevforall.dexstudio.actions.EditorActivityAction
import org.appdevforall.dexstudio.actions.markInvisible
import org.appdevforall.dexstudio.idetooltips.TooltipTag
import org.appdevforall.dexstudio.services.log.lookupLogService

/**
 * An action to disconnect all connected LogSenders at once.
 *
 * @author Akash Yadav
 */
class DisconnectLogSendersAction(
	context: Context,
	override val order: Int,
) : EditorActivityAction() {
	override val id: String = "ide.editor.service.logreceiver.disconnectSenders"

	override fun retrieveTooltipTag(isReadOnlyContext: Boolean): String = TooltipTag.EDITOR_TOOLBAR_LOG_SENDER

	init {
		label = context.getString(R.string.title_disconnect_log_senders)
		icon = ContextCompat.getDrawable(context, R.drawable.ic_logs_disconnect)
	}

	override fun prepare(data: ActionData) {
		super.prepare(data)
		data.getActivity() ?: run {
			markInvisible()
			return
		}

		val receiverService = lookupLogService()
		if (receiverService == null) {
			markInvisible()
			return
		}
	}

	override suspend fun execAction(data: ActionData): Any {
		val receiverService = lookupLogService()
		receiverService?.disconnectAll()

		markInvisible()
		data.getActivity()?.invalidateOptionsMenu()
		return true
	}
}
