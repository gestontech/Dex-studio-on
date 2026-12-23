
package org.appdevforall.dexstudio.editor.floating

import android.view.View
import org.appdevforall.dexstudio.floating.model.ChromeControl
import org.appdevforall.dexstudio.idetooltips.TooltipCategory
import org.appdevforall.dexstudio.idetooltips.TooltipManager
import org.appdevforall.dexstudio.idetooltips.TooltipTag

object ChromeControlTooltips {
	val handler: (ChromeControl, View) -> Unit = { control, anchor ->
		tagFor(control)?.let { tag ->
			TooltipManager.showTooltip(anchor.context, anchor, TooltipCategory.CATEGORY_IDE, tag)
		}
	}

	private fun tagFor(control: ChromeControl): String? =
		when (control) {
			ChromeControl.MINIMIZE -> TooltipTag.WINDOW_MINIMIZE
			ChromeControl.MAXIMIZE -> TooltipTag.WINDOW_MAXIMIZE
			ChromeControl.DOCK -> TooltipTag.WINDOW_DOCK
			ChromeControl.CLOSE -> TooltipTag.WINDOW_CLOSE
		}
}
