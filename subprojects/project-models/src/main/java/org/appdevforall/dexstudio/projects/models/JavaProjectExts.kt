package org.appdevforall.dexstudio.projects.models

import org.appdevforall.dexstudio.project.JavaModels
import java.io.File

val JavaModels.JavaSourceDirectoryOrBuilder.directory: File
	get() = File(directoryPath)

val JavaModels.JavaDependencyOrBuilder.jarFile: File
	get() = File(jarFilePath)
