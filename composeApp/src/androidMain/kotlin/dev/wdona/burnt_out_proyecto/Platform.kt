package dev.wdona.burnt_out_proyecto

import dev.wdona.burnt_out_proyecto.cache.AndroidDatabaseDriverFactory
import dev.wdona.burnt_out_proyecto.cache.DatabaseDriverFactory
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single<DatabaseDriverFactory> {
        AndroidDatabaseDriverFactory(get())
    }
}