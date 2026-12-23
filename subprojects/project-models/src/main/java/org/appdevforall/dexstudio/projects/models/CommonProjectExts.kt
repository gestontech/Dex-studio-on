package org.appdevforall.dexstudio.projects.models

import org.appdevforall.dexstudio.project.JavaCompilerSettings

val DEFAULT_COMPILER_SETTINGS =
	JavaCompilerSettings(
		sourceCompatibility = "RELEASE_11",
		targetCompatibility = "RELEASE_11",
	)
