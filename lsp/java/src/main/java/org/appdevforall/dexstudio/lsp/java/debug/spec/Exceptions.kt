package org.appdevforall.dexstudio.lsp.java.debug.spec

internal class AmbiguousMethodException(
	message: String? = null,
) : Exception(message)

internal class LineNotFoundException(
	message: String? = null,
) : Exception(message)
