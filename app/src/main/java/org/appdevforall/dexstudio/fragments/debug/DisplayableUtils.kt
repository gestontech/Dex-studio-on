package org.appdevforall.dexstudio.fragments.debug

import org.appdevforall.dexstudio.lsp.debug.model.StackFrameDescriptor
import org.appdevforall.dexstudio.lsp.debug.model.ThreadDescriptor

fun ThreadDescriptor.displayText(): String = toString()

fun StackFrameDescriptor.displayText(): String = method
