@file:JvmName("TypeAndroid")

package dev.wdona.burnt_out_proyecto.theme

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import dev.wdona.burnt_out_proyecto.R

val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

actual val displayFontFamily = FontFamily(
    Font(
        googleFont = GoogleFont("Bangers"),
        fontProvider = provider
    )
)

actual val bodyFontFamily = FontFamily(
    Font(
        googleFont = GoogleFont("Arbutus"),
        fontProvider = provider
    )
)
