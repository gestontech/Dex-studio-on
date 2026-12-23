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

package org.appdevforall.dexstudio.actions.build

import android.content.Context
import android.graphics.ColorFilter
import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import org.appdevforall.dexstudio.actions.ActionData
import org.appdevforall.dexstudio.actions.getContext
import org.appdevforall.dexstudio.activities.editor.EditorHandlerActivity
import org.appdevforall.dexstudio.idetooltips.TooltipTag
import org.appdevforall.dexstudio.projects.api.AndroidModule
import org.appdevforall.dexstudio.projects.builder.BuildService
import org.appdevforall.dexstudio.resources.R
import org.appdevforall.dexstudio.tooling.api.messages.TaskExecutionMessage
import org.appdevforall.dexstudio.tooling.api.models.BasicAndroidVariantMetadata
import org.appdevforall.dexstudio.utils.resolveAttr

/**
 * The 'Quick Run' and 'Cancel build' action in the editor activity.
 *
 * If a build is in progress, executing this action cancels the build. Otherwise, the selected
 * build variant is built and installed to the device.
 *
 * @author Akash Yadav
 */
class QuickRunAction(
	context: Context,
	override val order: Int,
) : AbstractRunAction(
		context = context,
		labelRes = R.string.quick_run_debug,
		iconRes = R.drawable.ic_run_outline,
	) {
	override val id: String = ID

	companion object {
		const val ID = "ide.editor.build.quickRun"
	}

	override fun retrieveTooltipTag(isReadOnlyContext: Boolean): String = TooltipTag.EDITOR_TOOLBAR_QUICK_RUN

	override fun createColorFilter(data: ActionData): ColorFilter? =
		data.getContext()?.let {
			PorterDuffColorFilter(
				it.resolveAttr(
					if (data.getActivity().isBuildInProgress()) {
						R.attr.colorError
					} else {
						R.attr.colorSuccess
					},
				),
				PorterDuff.Mode.SRC_ATOP,
			)
		}
}
