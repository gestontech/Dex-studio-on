package org.appdevforall.dexstudio.lsp.kotlin.completion

import org.appdevforall.dexstudio.lsp.edits.IEditHandler
import org.appdevforall.dexstudio.lsp.models.Command
import org.appdevforall.dexstudio.lsp.models.CompletionItem
import org.appdevforall.dexstudio.lsp.models.CompletionItemKind
import org.appdevforall.dexstudio.lsp.models.ICompletionData
import org.appdevforall.dexstudio.lsp.models.InsertTextFormat
import org.appdevforall.dexstudio.lsp.models.MatchLevel
import org.appdevforall.dexstudio.lsp.models.TextEdit

class KotlinCompletionItem(
	ideLabel: String,
	detail: String,
	insertText: String?,
	insertTextFormat: InsertTextFormat?,
	sortText: String?,
	command: Command?,
	completionKind: CompletionItemKind,
	matchLevel: MatchLevel,
	additionalTextEdits: List<TextEdit>?,
	data: ICompletionData?,
	editHandler: IEditHandler = BaseKotlinEditHandler(),
) : CompletionItem(
		ideLabel,
		detail,
		insertText,
		insertTextFormat,
		sortText,
		command,
		completionKind,
		matchLevel,
		additionalTextEdits,
		data,
		editHandler,
	) {
	constructor() : this(
		"", // label
		"", // detail
		null, // insertText
		null, // insertTextFormat
		null, // sortText
		null, // command
		CompletionItemKind.NONE, // kind
		MatchLevel.NO_MATCH, // match level
		ArrayList(), // additionalEdits
		null, // data
	)
}
