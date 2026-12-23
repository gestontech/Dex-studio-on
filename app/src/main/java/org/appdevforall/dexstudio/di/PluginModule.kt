package org.appdevforall.dexstudio.di

import org.appdevforall.dexstudio.app.IDEApplication
import org.appdevforall.dexstudio.preferences.internal.BuildPreferences
import org.appdevforall.dexstudio.repositories.DownloadFilesRepository
import org.appdevforall.dexstudio.repositories.DownloadFilesRepositoryImpl
import org.appdevforall.dexstudio.repositories.PluginRepository
import org.appdevforall.dexstudio.repositories.PluginRepositoryImpl
import org.appdevforall.dexstudio.repositories.TemplateCollectionRepository
import org.appdevforall.dexstudio.repositories.TemplateCollectionRepositoryImpl
import org.appdevforall.dexstudio.utils.AndroidConnectivityObserver
import org.appdevforall.dexstudio.utils.ConnectivityObserver
import org.appdevforall.dexstudio.utils.Environment
import org.appdevforall.dexstudio.viewmodels.DownloadPickerViewModel
import org.appdevforall.dexstudio.viewmodels.ExternalFileInstallViewModel
import org.appdevforall.dexstudio.viewmodels.PluginManagerViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import java.io.File

/**
 * Koin module for plugin-related dependencies
 */
val pluginModule =
	module {

		// Repository
		single<PluginRepository> {
			PluginRepositoryImpl(
				pluginManagerProvider = { IDEApplication.getPluginManager() },
				pluginsDir = File(IDEApplication.cachedFilesDir, "plugins"),
			)
		}

		single<TemplateCollectionRepository> {
			TemplateCollectionRepositoryImpl()
		}

		single<ConnectivityObserver> {
			AndroidConnectivityObserver(androidContext())
		}

		single<DownloadFilesRepository> {
			DownloadFilesRepositoryImpl(downloadDir = Environment.DOWNLOAD_DIR)
		}

		// ViewModel
		viewModel {
			PluginManagerViewModel(
				pluginRepository = get(),
				contentResolver = androidContext().contentResolver,
				filesDir = IDEApplication.cachedFilesDir,
				connectivityObserver = get(),
				isOfflineModeEnabled = { BuildPreferences.isOfflineEnabled },
			)
		}

		viewModel {
			DownloadPickerViewModel(downloadFilesRepository = get())
		}

		viewModel {
			ExternalFileInstallViewModel(
				pluginRepository = get(),
				templateCollectionRepository = get(),
				contentResolver = androidContext().contentResolver,
				filesDir = IDEApplication.cachedFilesDir,
			)
		}
	}
