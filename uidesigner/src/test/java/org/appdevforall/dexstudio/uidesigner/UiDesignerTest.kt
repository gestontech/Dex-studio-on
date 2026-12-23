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

package org.appdevforall.dexstudio.uidesigner

import android.content.Context
import android.view.View
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import org.appdevforall.dexstudio.inflater.IComponentFactory.Companion.LAYOUT_INFLATER_COMPONENT_FACTORY_KEY
import org.appdevforall.dexstudio.inflater.internal.LayoutFile
import org.appdevforall.dexstudio.inflater.internal.ViewGroupImpl
import org.appdevforall.dexstudio.inflater.internal.ViewImpl
import org.appdevforall.dexstudio.inflater.internal.utils.ViewFactory
import org.appdevforall.dexstudio.inflater.viewGroup
import org.appdevforall.dexstudio.lookup.Lookup
import org.appdevforall.dexstudio.uidesigner.utils.UiInflaterComponentFactory
import org.robolectric.Robolectric
import java.io.File

private val activity by lazy { Robolectric.buildActivity(AppCompatActivity::class.java).get() }

fun requiresActivity(
	initComponentFactory: Boolean = true,
	block: AppCompatActivity.() -> Unit,
) {
	if (initComponentFactory) {
		Lookup.getDefault().apply {
			lookup(LAYOUT_INFLATER_COMPONENT_FACTORY_KEY)
				?: register(LAYOUT_INFLATER_COMPONENT_FACTORY_KEY, UiInflaterComponentFactory())
		}
	}
	activity.block()
}

fun Context.createLayout(parent: org.appdevforall.dexstudio.inflater.IViewGroup? = null): ViewGroupImpl =
	ViewGroupImpl(
		LayoutFile(File(""), ""),
		LinearLayout::class.qualifiedName!!,
		LinearLayout(this),
	).apply { parent?.let { applyLayoutParams(it) } }

fun Context.createView(parent: org.appdevforall.dexstudio.inflater.IViewGroup? = null): ViewImpl =
	ViewImpl(LayoutFile(File(""), ""), View::class.qualifiedName!!, View(this)).apply {
		parent?.let { applyLayoutParams(it) }
	}

fun ViewImpl.applyLayoutParams(parent: org.appdevforall.dexstudio.inflater.IViewGroup) {
	view.layoutParams = ViewFactory.generateLayoutParams(parent.viewGroup)
}
