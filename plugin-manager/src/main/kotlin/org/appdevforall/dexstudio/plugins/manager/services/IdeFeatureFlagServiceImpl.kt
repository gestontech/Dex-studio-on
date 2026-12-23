package org.appdevforall.dexstudio.plugins.manager.services

import org.appdevforall.dexstudio.plugins.services.IdeFeatureFlagService
import org.appdevforall.dexstudio.utils.Experiments

class IdeFeatureFlagServiceImpl : IdeFeatureFlagService {
	override fun isExperimentsEnabled(): Boolean = Experiments.enabled
}
