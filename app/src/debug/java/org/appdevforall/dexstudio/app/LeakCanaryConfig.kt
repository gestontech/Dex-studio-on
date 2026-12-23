package org.appdevforall.dexstudio.app

import leakcanary.LeakCanary
import org.appdevforall.dexstudio.utils.FeatureFlags

internal object LeakCanaryConfig {
	fun applyFromFeatureFlags() {
		if (FeatureFlags.isLeakCanaryDumpInhibited) {
			LeakCanary.config = LeakCanary.config.copy(dumpHeap = false)
		}
	}
}
