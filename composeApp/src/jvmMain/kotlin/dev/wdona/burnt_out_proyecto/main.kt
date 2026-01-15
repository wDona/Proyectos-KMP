package dev.wdona.burnt_out_proyecto

import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import dev.wdona.burnt_out_proyecto.network.networkModule
import org.koin.compose.KoinApplication
import org.koin.core.context.startKoin

fun initKoin() {
    startKoin {
        modules(appModule, platformModule(), networkModule)
    }
}

fun main() = application {
    initKoin()

    val state = rememberWindowState(
        size = DpSize(400.dp, 250.dp),
        position = WindowPosition(Alignment.Center)
    )

    Window(
        onCloseRequest = ::exitApplication,
        title = "Burnt-out",
        state = state,
        alwaysOnTop = true
    ) {
        KoinApplication(application = {
            // your Koin configuration here
        }) {
            App()
        }
    }
}