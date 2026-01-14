package dev.wdona.burnt_out_proyecto

import org.koin.dsl.module

val appModule = module {
    single {
        SpaceXSDK(get(), get())
    }

    single {
        RocketLaunchViewModel(get())
    }
}