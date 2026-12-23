package org.appdevforall.dexstudio.di

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.runBlocking
import org.appdevforall.dexstudio.actions.FileActionManager
import org.appdevforall.dexstudio.analytics.AnalyticsManager
import org.appdevforall.dexstudio.analytics.IAnalyticsManager
import org.appdevforall.dexstudio.commands.CommandRegistry
import org.appdevforall.dexstudio.deeplink.PendingDeepLinkOpen
import org.appdevforall.dexstudio.editor.language.outline.OutlineProvider
import org.appdevforall.dexstudio.editor.language.outline.TreeSitterOutlineProvider
import org.appdevforall.dexstudio.git.core.GitCredentialsManager
import org.appdevforall.dexstudio.plugins.manager.services.DebuggerEndpointSource
import org.appdevforall.dexstudio.repositories.DebuggerEndpointRepository
import org.appdevforall.dexstudio.repositories.RecentProjectRepository
import org.appdevforall.dexstudio.repositories.RecentProjectRepositoryImpl
import org.appdevforall.dexstudio.roomData.recentproject.RecentProjectRoomDatabase
import org.appdevforall.dexstudio.shortcuts.DefaultKeymap
import org.appdevforall.dexstudio.shortcuts.KeymapFileParser
import org.appdevforall.dexstudio.shortcuts.KeymapStore
import org.appdevforall.dexstudio.sqlitedebugger.DebuggerEndpointAnnounce
import org.appdevforall.dexstudio.utils.Environment
import org.appdevforall.dexstudio.viewmodel.CloneRepositoryViewModel
import org.appdevforall.dexstudio.viewmodel.GitBottomSheetViewModel
import org.appdevforall.dexstudio.viewmodel.MainViewModel
import org.appdevforall.dexstudio.viewmodel.OutlineViewModel
import org.koin.android.ext.koin.androidApplication
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module
import java.io.File

/** Qualifier for the process-lifetime [CoroutineScope]; see the binding for why it is named. */
const val APPLICATION_SCOPE = "applicationScope"

val coreModule =
	module {
		single { FileActionManager() }

		// Analytics
		single<IAnalyticsManager> { AnalyticsManager() }

		viewModel {
			GitBottomSheetViewModel(get())
		}
		viewModel { MainViewModel() }
		viewModel { CloneRepositoryViewModel(get(), get()) }
		single<OutlineProvider> { TreeSitterOutlineProvider(androidContext()) }
		viewModel { OutlineViewModel(get()) }

		// Named, because an unqualified single<CoroutineScope> is claimed by type alone: this one
		// instance was serving both the Room database below and EditorHandlerActivity's saveAllAsync,
		// and a second unqualified CoroutineScope added anywhere would silently retarget the save with
		// no compile error and no failing test. Consumers now ask for it by name.
		single<CoroutineScope>(named(APPLICATION_SCOPE)) {
			CoroutineScope(SupervisorJob() + Dispatchers.IO)
		}

		single {
			RecentProjectRoomDatabase.getDatabase(androidApplication(), get(named(APPLICATION_SCOPE)))
		}

		single {
			get<RecentProjectRoomDatabase>().recentProjectDao()
		}

		single {
			get<RecentProjectRoomDatabase>().debuggerEndpointDao()
		}

		single {
			val context = androidContext()
			val packageManager = context.packageManager
			DebuggerEndpointRepository(
				get(),
				get(named(APPLICATION_SCOPE)),
				isInstalled = { DebuggerEndpointRepository.isPackageInstalled(packageManager, it) },
				announce = { DebuggerEndpointAnnounce.send(context, it) },
			)
		}

		// What DebuggerEndpointService reads. Plugins call it off the main thread, so blocking on Room is fine.
		single<DebuggerEndpointSource> {
			val repository = get<DebuggerEndpointRepository>()
			DebuggerEndpointSource { location -> runBlocking { repository.reportedEndpoints(File(location)) } }
		}

		single<RecentProjectRepository> {
			RecentProjectRepositoryImpl(get())
		}

		single { GitCredentialsManager(get()) }

		single { PendingDeepLinkOpen() }

		single {
			KeymapStore(
				{ Environment.ANDROIDIDE_HOME?.let { File(it, "keybindings.json") } },
				DefaultKeymap.layer(),
				KeymapFileParser(CommandRegistry.instance::find),
			)
		}
	}
