package dev.wdona.burnt_out_proyecto.network

import org.koin.dsl.module

val networkModule = module {
    single {
        SpaceXApi()
    }
}