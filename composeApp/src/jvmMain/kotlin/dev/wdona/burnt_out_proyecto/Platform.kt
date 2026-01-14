package dev.wdona.burnt_out_proyecto

import dev.wdona.burnt_out_proyecto.cache.DatabaseDriverFactory
import dev.wdona.burnt_out_proyecto.cache.JvmDatabaseDriverFactory
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single<DatabaseDriverFactory> {
        JvmDatabaseDriverFactory()
    }
}