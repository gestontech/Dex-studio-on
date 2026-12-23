package org.appdevforall.dexstudio.lsp.kotlin

import org.appdevforall.dexstudio.actions.ActionItem
import org.appdevforall.dexstudio.idetooltips.TooltipTag
import org.appdevforall.dexstudio.lsp.actions.CommentLineAction
import org.appdevforall.dexstudio.lsp.actions.IActionsMenuProvider
import org.appdevforall.dexstudio.lsp.actions.SurroundWithTryCatchAction
import org.appdevforall.dexstudio.lsp.actions.UncommentLineAction
import org.appdevforall.dexstudio.lsp.kotlin.actions.AddImportAction
import org.appdevforall.dexstudio.lsp.kotlin.actions.ExtractMethodAction
import org.appdevforall.dexstudio.lsp.kotlin.actions.ExtractVariableAction
import org.appdevforall.dexstudio.lsp.kotlin.actions.FindReferencesAction
import org.appdevforall.dexstudio.lsp.kotlin.actions.GoToDefinitionAction
import org.appdevforall.dexstudio.lsp.kotlin.actions.ImplementMembersAction
import org.appdevforall.dexstudio.lsp.kotlin.actions.InlineVariableAction
import org.appdevforall.dexstudio.lsp.kotlin.actions.NullSafetyAction
import org.appdevforall.dexstudio.lsp.kotlin.actions.OrganizeImportsAction

object KotlinCodeActionsMenu : IActionsMenuProvider {
	internal const val KT_LANG = "kt"
	private val KT_EXTS = listOf("kt", "kts")
	private const val KT_LINE_COMMENT_TOKEN = "//"
	private const val KT_CATCH_CLAUSE = "catch (e: Exception)"
	private const val KT_CATCH_BODY = "e.printStackTrace()"

	override val actions: List<ActionItem> =
		listOf(
			CommentLineAction(
				KT_LANG,
				KT_EXTS,
				KT_LINE_COMMENT_TOKEN,
				TooltipTag.EDITOR_CODE_ACTIONS_KT_COMMENT,
			),
			UncommentLineAction(
				KT_LANG,
				KT_EXTS,
				KT_LINE_COMMENT_TOKEN,
				TooltipTag.EDITOR_CODE_ACTIONS_KT_UNCOMMENT,
			),
			GoToDefinitionAction(),
			FindReferencesAction(),
			AddImportAction(),
			OrganizeImportsAction(),
			SurroundWithTryCatchAction(
				KT_LANG,
				KT_EXTS,
				KotlinLanguageServer.SERVER_ID,
				KT_CATCH_CLAUSE,
				KT_CATCH_BODY,
				TooltipTag.EDITOR_CODE_ACTIONS_KT_SURROUND_TRY_CATCH,
			),
			NullSafetyAction(),
			ImplementMembersAction(),
			ExtractVariableAction(),
			ExtractMethodAction(),
			InlineVariableAction(),
		)
}
