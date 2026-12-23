package org.appdevforall.dexstudio.eventbus.events.plugin

import org.appdevforall.dexstudio.eventbus.events.Event

class PluginCrashedEvent(
	val pluginId: String,
	val pluginName: String,
	val crashCount: Int,
	val wasDisabled: Boolean,
	val stackTrace: String,
) : Event()
