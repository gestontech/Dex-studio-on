package org.appdevforall.dexstudio.lsp.kotlin.completion

import org.appdevforall.dexstudio.indexing.jvm.JvmSymbol
import org.appdevforall.dexstudio.lsp.kotlin.utils.AnalysisContext
import org.appdevforall.dexstudio.lsp.kotlin.utils.insertImport
import org.appdevforall.dexstudio.lsp.models.ClassCompletionData
import org.appdevforall.dexstudio.lsp.models.CompletionItem
import org.appdevforall.dexstudio.lsp.models.TextEdit
import org.jetbrains.kotlin.psi.KtFile

internal class KotlinAutoImportEditHandler(
	analysisContext: AnalysisContext,
	private val symbolToImport: JvmSymbol? = null,
) : AdvancedKotlinEditHandler(analysisContext) {
	context(ctx: AnalysisContext)
	override fun computeEdits(
		ktFile: KtFile,
		item: CompletionItem,
	): List<TextEdit> {
		val fqnToImport =
			symbolToImport?.fqName
				?: (item.data as? ClassCompletionData)?.className
				?: return emptyList()

		return insertImport(ktFile, fqnToImport)
	}
}
