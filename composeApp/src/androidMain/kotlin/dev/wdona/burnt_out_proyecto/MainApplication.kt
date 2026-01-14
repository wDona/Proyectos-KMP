package dev.wdona.burnt_out_proyecto

import android.app.Application
import dev.wdona.burnt_out_proyecto.network.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MainApplication)
            modules(appModule, platformModule(), networkModule)
        }
    }
}