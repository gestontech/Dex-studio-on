package org.appdevforall.dexstudio.lsp.kotlin.completion

import org.appdevforall.dexstudio.lsp.snippets.ISnippet
import org.appdevforall.dexstudio.lsp.snippets.SnippetLanguage
import org.appdevforall.dexstudio.lsp.snippets.SnippetRegistry

object KotlinSnippetRepository {
	val snippets: Map<KotlinSnippetScope, List<ISnippet>>
		get() =
			KotlinSnippetScope.entries.associateWith { scope ->
				SnippetRegistry.getSnippets(SnippetLanguage.KOTLIN.id, scope.filename)
			}

	fun init() {
		SnippetRegistry.initBuiltIn(SnippetLanguage.KOTLIN.id, KotlinSnippetScope.entries)
	}
}
