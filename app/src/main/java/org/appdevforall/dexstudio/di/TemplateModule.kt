package org.appdevforall.dexstudio.di

import org.appdevforall.dexstudio.repositories.TemplateCollectionRepository
import org.appdevforall.dexstudio.repositories.TemplateRepository
import org.appdevforall.dexstudio.repositories.TemplateRepositoryImpl
import org.appdevforall.dexstudio.utils.Environment
import org.appdevforall.dexstudio.viewmodels.TemplateManagerViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/**
 * Koin module for template-related dependencies
 */
val templateModule =
	module {

		// Repository
		single<TemplateRepository> {
			TemplateRepositoryImpl(
				templatesDir = Environment.TEMPLATES_DIR,
				downloadDir = Environment.DOWNLOAD_DIR,
			)
		}

		// ViewModel
		viewModel {
			TemplateManagerViewModel(
				templateRepository = get(),
				collectionInstalls = get<TemplateCollectionRepository>().installs,
			)
		}
	}
