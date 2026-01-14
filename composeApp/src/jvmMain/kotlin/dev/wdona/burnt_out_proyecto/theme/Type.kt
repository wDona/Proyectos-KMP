@file:JvmName("TypeJvm")

package dev.wdona.burnt_out_proyecto.theme

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.platform.Font

// Implement the 'actual' font families by loading them from resources
actual val bodyFontFamily: FontFamily = FontFamily(
    Font(
        resource = "font/roboto_regular.ttf", // Replace with your font file name
        weight = FontWeight.Normal
    )
)

actual val displayFontFamily: FontFamily = FontFamily(
    Font(
        resource = "font/poppins_regular.ttf", // Replace with your font file name
        weight = FontWeight.Normal
    )
)
