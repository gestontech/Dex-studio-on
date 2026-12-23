package org.appdevforall.dexstudio.lsp.models

class CodeFormatException(
	message: String,
	cause: Throwable,
) : Exception(message, cause)
