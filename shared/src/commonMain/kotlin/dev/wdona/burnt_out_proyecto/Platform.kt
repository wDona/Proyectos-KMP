package dev.wdona.burnt_out_proyecto

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform