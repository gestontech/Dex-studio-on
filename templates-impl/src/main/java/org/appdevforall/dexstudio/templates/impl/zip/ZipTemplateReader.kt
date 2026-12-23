package org.appdevforall.dexstudio.templates.impl.zip

import com.google.gson.Gson
import org.appdevforall.dexstudio.templates.CheckBoxWidget
import org.appdevforall.dexstudio.templates.ModuleTemplateData
import org.appdevforall.dexstudio.templates.Parameter
import org.appdevforall.dexstudio.templates.ProjectTemplate
import org.appdevforall.dexstudio.templates.ProjectTemplateData
import org.appdevforall.dexstudio.templates.ProjectTemplateRecipeResult
import org.appdevforall.dexstudio.templates.R
import org.appdevforall.dexstudio.templates.TemplateRecipe
import org.appdevforall.dexstudio.templates.TextFieldWidget
import org.appdevforall.dexstudio.templates.Widget
import org.appdevforall.dexstudio.templates.base.baseZipProject
import org.appdevforall.dexstudio.templates.booleanParameter
import org.appdevforall.dexstudio.templates.impl.TemplateWarning
import org.appdevforall.dexstudio.templates.projectNameParameter
import org.appdevforall.dexstudio.templates.stringParameter
import org.appdevforall.dexstudio.utils.Experiments
import org.slf4j.LoggerFactory
import java.io.File
import java.util.zip.ZipFile

object ZipTemplateReader {
	private val log = LoggerFactory.getLogger(ZipTemplateReader::class.java)

	private val gson = Gson()

	fun read(
		zipFile: File,
		warnings: MutableList<TemplateWarning>,
		recipeFactory: (
			TemplateJson,
			MutableMap<String, Parameter<*>>,
			String,
			ProjectTemplateData,
			ModuleTemplateData,
		) -> TemplateRecipe<ProjectTemplateRecipeResult>,
	): List<ProjectTemplate> {
		val templates = mutableListOf<ProjectTemplate>()

		try {
			ZipFile(zipFile).use { zip ->

				val indexEntry =
					requireNotNull(zip.getEntry(ARCHIVE_JSON)) {
						warnings.add(
							TemplateWarning(
								R.string.template_read_error_archive_json,
								listOf(zip.name, ARCHIVE_JSON),
							),
						)
						ARCHIVE_JSON
					}

				val indexJson =
					zip.getInputStream(indexEntry).bufferedReader().use {
						gson.fromJson(it, TemplatesIndex::class.java)
					}

				for (templateRef in indexJson.templates) {
					try {
						val basePath = templateRef.path
						log.debug("basePath: $basePath")

						if (templateRef.experimental && !Experiments.enabled) {
							log.debug("Skipping experimental template: $basePath")
							continue
						}

						val metaEntry = zip.getEntry("$basePath/$META_FOLDER/$META_JSON") ?: continue

						val metaJsonString =
							zip.getInputStream(metaEntry).bufferedReader().use { reader ->
								reader.readText()
							}

						val metaJson = gson.fromJson(metaJsonString, TemplateJson::class.java)

						val thumbEntry = zip.getEntry("$basePath/$META_FOLDER/$META_THUMBNAIL")
						val thumbData = thumbEntry?.let { zip.getInputStream(it).use { s -> s.readBytes() } }

						val userWidgets = mutableListOf<Widget<*>>()
						val params = mutableMapOf<String, Parameter<*>>()

						// Gson ignores Kotlin nullability, so a parameter without a label leaves `label` null.
						metaJson.parameters?.user?.text?.forEach { textParam ->
							val param =
								stringParameter {
									name = 0
									nameStr = textParam.label.orEmpty()
									default = textParam.default ?: ""
								}
							userWidgets.add(TextFieldWidget(param))
							params[textParam.identifier] = param
						}

						metaJson.parameters?.user?.checkbox?.forEach { checkboxParam ->
							val param =
								booleanParameter {
									name = 0
									nameStr = checkboxParam.label.orEmpty()
									default = checkboxParam.default ?: false
								}
							userWidgets.add(CheckBoxWidget(param))
							params[checkboxParam.identifier] = param
						}

						val project =
							baseZipProject(
								projectName =
									projectNameParameter {
										metaJson.defaultAppName?.let { default = it }
									},
								showLanguage = (metaJson.parameters?.optional?.language != null),
								showMinSdk = (metaJson.parameters?.optional?.minsdk != null),
								showPackageName = (metaJson.parameters?.required?.packageName != null),
								defaultSaveLocation = metaJson.defaultSaveLocation,
							) {
								this.templateNameStr = metaJson.name
								this.tooltipTag = metaJson.tooltipTag
								this.thumbData = thumbData

								this.templateName = 0
								this.thumb = R.drawable.template_no_activity

								for (widget in userWidgets) {
									widgets(widget)
								}

								this.recipe =
									TemplateRecipe { executor ->
										val innerRecipe = recipeFactory(metaJson, params, basePath, data, defModule)
										innerRecipe.execute(executor)
									}
							}

						templates.add(project)
					} catch (e: Exception) {
						warnings.add(
							TemplateWarning(
								R.string.template_read_error_template_load,
								listOf(templateRef.path, e.message),
							),
						)
						log.error("Failed to load template at ${templateRef.path}", e)
					}
				}
			}
		} catch (e: Exception) {
			warnings.add(
				TemplateWarning(
					R.string.template_read_error_archive_load,
					listOf(zipFile, e.message),
				),
			)
			log.error("Failed to read zip file $zipFile", e)
		}

		return templates
	}
}
