package org.appdevforall.dexstudio.tooling.events.transform

import org.appdevforall.dexstudio.tooling.events.OperationDescriptor
import org.appdevforall.dexstudio.tooling.events.ProgressEvent

/** Library transforms finished so far in the running sync or build, counted from Gradle's transform caches (ADFA-7442). */
class TransformCountEvent(
	val count: Int,
	override val displayName: String,
	override val eventTime: Long,
	override val descriptor: OperationDescriptor,
) : ProgressEvent()
