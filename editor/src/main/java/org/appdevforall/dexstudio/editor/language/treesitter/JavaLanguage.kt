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

package org.appdevforall.dexstudio.editor.language.treesitter

import android.content.Context
import com.itsaky.androidide.treesitter.java.TSLanguageJava
import io.github.rosemoe.sora.lang.Language.INTERRUPTION_LEVEL_SLIGHT
import io.github.rosemoe.sora.util.MyCharacter
import io.github.rosemoe.sora.widget.SymbolPairMatch
import org.appdevforall.dexstudio.editor.language.newline.TSBracketsHandler
import org.appdevforall.dexstudio.editor.language.newline.TSCStyleBracketsHandler
import org.appdevforall.dexstudio.editor.language.treesitter.TreeSitterLanguage.Factory
import org.appdevforall.dexstudio.editor.language.utils.CommonSymbolPairs
import org.appdevforall.dexstudio.lsp.api.ILanguageServer
import org.appdevforall.dexstudio.lsp.api.ILanguageServerRegistry
import org.appdevforall.dexstudio.lsp.java.JavaLanguageServer

/**
 * Tree Sitter language specification for Java.
 *
 * @author Akash Yadav
 */
class JavaLanguage(
	context: Context,
) : TreeSitterLanguage(context, TSLanguageJava.getInstance(), TS_TYPE) {
	companion object {
		const val TS_TYPE = "java"

		@JvmField
		val FACTORY = Factory { JavaLanguage(it) }
	}

	override val languageServer: ILanguageServer?
		get() = ILanguageServerRegistry.default.getServer(JavaLanguageServer.SERVER_ID)

	override fun checkIsCompletionChar(c: Char): Boolean = MyCharacter.isJavaIdentifierPart(c) || c == '.'

	override fun getInterruptionLevel(): Int = INTERRUPTION_LEVEL_SLIGHT

	override fun getSymbolPairs(): SymbolPairMatch = JavaSymbolPairs()

	override fun createNewlineHandlers(): Array<TSBracketsHandler> = arrayOf(TSCStyleBracketsHandler(this))

	internal open class JavaSymbolPairs : CommonSymbolPairs() {
		init {
			super.putPair('<', SymbolPair("<", ">"))
		}
	}
}
