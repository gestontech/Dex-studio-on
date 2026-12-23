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

package org.appdevforall.dexstudio.uidesigner.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import org.appdevforall.dexstudio.inflater.IView.SingleAttributeChangeListener
import org.appdevforall.dexstudio.uidesigner.R
import org.appdevforall.dexstudio.uidesigner.adapters.ViewAttrListAdapter.VH
import org.appdevforall.dexstudio.uidesigner.databinding.LayoutViewattrItemBinding
import org.appdevforall.dexstudio.uidesigner.models.UiAttribute
import org.appdevforall.dexstudio.uidesigner.viewmodel.WorkspaceViewModel
import org.appdevforall.dexstudio.utils.DialogUtils

/**
 * A [RecyclerView.Adapter] which shows the list of attributes of the selected view in the UI
 * designer.
 *
 * @author Akash Yadav
 */
internal class ViewAttrListAdapter(
	attributes: List<org.appdevforall.dexstudio.inflater.IAttribute>,
	private val viewModel: WorkspaceViewModel?,
	private val onDeleteAttr: (org.appdevforall.dexstudio.inflater.IAttribute) -> Boolean,
	private val onClick: (org.appdevforall.dexstudio.inflater.IAttribute) -> Unit,
) : RecyclerView.Adapter<VH>() {
	private val attributes = attributes.sortedBy { it.name }.toMutableList()

	class VH(
		val binding: LayoutViewattrItemBinding,
	) : RecyclerView.ViewHolder(binding.root)

	override fun onCreateViewHolder(
		parent: ViewGroup,
		viewType: Int,
	): VH = VH(LayoutViewattrItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))

	override fun getItemCount(): Int = attributes.size

	@SuppressLint("SetTextI18n")
	override fun onBindViewHolder(
		holder: VH,
		position: Int,
	) {
		val binding = holder.binding
		val attr = this.attributes[position] as UiAttribute

		val ns = attr.namespace?.prefix?.let { "$it:" } ?: ""
		binding.attrName.text = "${ns}${attr.name}"
		binding.attrValue.text = attr.value

		if (!attr.isRequired) {
			binding.deleteAttr.visibility = View.VISIBLE
			binding.deleteAttr.setOnClickListener {
				confirmDeleteAttr(binding.deleteAttr.context, attr, position)
			}
		} else {
			binding.deleteAttr.visibility = View.INVISIBLE
		}

		binding.root.setOnClickListener {
			onClick(attr)
			val viewModel = this.viewModel ?: return@setOnClickListener
			val attrUpdateListener =
				object : SingleAttributeChangeListener() {
					override fun onAttributeUpdated(
						view: org.appdevforall.dexstudio.inflater.IView,
						attribute: org.appdevforall.dexstudio.inflater.IAttribute,
						oldValue: String,
					) {
						binding.attrValue.text = attribute.value
					}
				}
			viewModel.view?.registerAttributeChangeListener(attrUpdateListener)
		}
	}

	private fun confirmDeleteAttr(
		context: Context,
		attribute: UiAttribute,
		position: Int,
	) {
		DialogUtils
			.showConfirmationDialog(
				context = context,
				title = context.getString(R.string.title_confirm_delete),
				message = context.getString(R.string.msg_confirm_delete, attribute.qualifiedName),
				positiveClickListener = { dialog, _ ->
					dialog.dismiss()
					if (onDeleteAttr(attribute)) {
						this.attributes.removeAt(position)
						notifyItemRemoved(position)
					}
				},
			).show()
	}
}
