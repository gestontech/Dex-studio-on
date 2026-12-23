package org.appdevforall.dexstudio.models

data class StepResult(
	val stepId: Int,
	val wasSuccessful: Boolean,
	val output: String,
	val error: String? = null,
)
