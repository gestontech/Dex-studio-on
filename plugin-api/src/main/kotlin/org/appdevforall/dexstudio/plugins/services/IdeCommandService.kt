package org.appdevforall.dexstudio.plugins.services

import kotlinx.coroutines.flow.Flow
import org.appdevforall.dexstudio.plugins.extensions.CommandOutput
import org.appdevforall.dexstudio.plugins.extensions.CommandResult
import org.appdevforall.dexstudio.plugins.extensions.CommandSpec

interface IdeCommandService {
	fun executeCommand(
		spec: CommandSpec,
		timeoutMs: Long = 600_000,
	): CommandExecution

	fun isCommandRunning(executionId: String): Boolean

	fun cancelCommand(executionId: String): Boolean

	fun getRunningCommandCount(): Int
}

interface CommandExecution {
	val executionId: String
	val output: Flow<CommandOutput>

	suspend fun await(): CommandResult

	fun cancel()
}
