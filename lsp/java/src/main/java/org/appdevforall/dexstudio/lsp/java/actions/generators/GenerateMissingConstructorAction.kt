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
package org.appdevforall.dexstudio.lsp.java.actions.generators

import org.appdevforall.dexstudio.actions.ActionData
import org.appdevforall.dexstudio.actions.hasRequiredData
import org.appdevforall.dexstudio.actions.markInvisible
import org.appdevforall.dexstudio.actions.requireFile
import org.appdevforall.dexstudio.actions.requirePath
import org.appdevforall.dexstudio.idetooltips.TooltipTag
import org.appdevforall.dexstudio.lsp.java.JavaCompilerProvider
import org.appdevforall.dexstudio.lsp.java.actions.BaseJavaCodeAction
import org.appdevforall.dexstudio.lsp.java.models.DiagnosticCode
import org.appdevforall.dexstudio.lsp.java.rewrite.GenerateRecordConstructor
import org.appdevforall.dexstudio.lsp.java.utils.CodeActionUtils
import org.appdevforall.dexstudio.projects.IProjectManager
import org.appdevforall.dexstudio.resources.R
import org.slf4j.LoggerFactory

/** @author Akash Yadav */
class GenerateMissingConstructorAction : BaseJavaCodeAction() {
	override val id = "ide.editor.lsp.java.generator.missingConstructor"
	override var label: String = ""
	private val diagnosticCode = DiagnosticCode.MISSING_CONSTRUCTOR.id
	override val titleTextRes: Int = R.string.action_generate_missing_constructor
	override var tooltipTag: String = TooltipTag.EDITOR_CODE_ACTIONS_GEN_CONSTRUCTOR

	companion object {
		private val log = LoggerFactory.getLogger(GenerateMissingConstructorAction::class.java)
	}

	override fun prepare(data: ActionData) {
		super.prepare(data)

		if (
			!visible ||
			!data.hasRequiredData(org.appdevforall.dexstudio.lsp.models.DiagnosticItem::class.java)
		) {
			markInvisible()
			return
		}

		val diagnostic = data[org.appdevforall.dexstudio.lsp.models.DiagnosticItem::class.java]!!
		if (diagnosticCode != diagnostic.code) {
			markInvisible()
			return
		}
	}

	override suspend fun execAction(data: ActionData): Any {
		val diagnostic = data[org.appdevforall.dexstudio.lsp.models.DiagnosticItem::class.java]!!
		val compiler =
			JavaCompilerProvider.forFile(data.requireFile()) ?: return Any()
		val file = data.requirePath()
		return compiler.compile(file).get { task ->
			val needsConstructor =
				CodeActionUtils.findClassNeedingConstructor(task, diagnostic.range) ?: return@get false
			return@get GenerateRecordConstructor(needsConstructor)
		}
	}

	override fun postExec(
		data: ActionData,
		result: Any,
	) {
		if (result !is GenerateRecordConstructor) {
			log.warn("Unable to generate constructor")
			return
		}

		performCodeAction(data, result)
	}
}
