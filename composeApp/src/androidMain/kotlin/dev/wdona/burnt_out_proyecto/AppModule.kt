package dev.wdona.burnt_out_proyecto

import dev.wdona.burnt_out_proyecto.cache.AndroidDatabaseDriverFactory
import dev.wdona.burnt_out_proyecto.network.SpaceXApi
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single<SpaceXApi> { SpaceXApi() }
    single<SpaceXSDK> {
        SpaceXSDK(
            databaseDriverFactory = AndroidDatabaseDriverFactory(
                androidContext()
            ), api = get()
        )
    }

    // Poner el ViewModel en Koin
    viewModel { RocketLaunchViewModel(sdk = get()) }
}