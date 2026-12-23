package org.appdevforall.dexstudio.models

data class StorageInfo(
	val isLowStorage: Boolean,
	val availableBytes: Long,
	val additionalBytesNeeded: Long,
)
