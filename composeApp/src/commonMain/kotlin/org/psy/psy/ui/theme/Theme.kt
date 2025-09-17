package org.psy.psy.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Color Palette
val BackgroundColor = Color(0xFFFBF9F1)
val PrimaryColor = Color(0xFF92C7CF)


val SecondaryColor = Color(0xFF508C96)
val WhiteColor = Color(0xFFFFFFFF)
val BlackColor = Color(0xFF000000)

// Material 3 Color Scheme
private val LightColorScheme =
    lightColorScheme(
        primary = PrimaryColor,
        secondary = SecondaryColor,
        background = BackgroundColor,
        surface = WhiteColor,
        onPrimary = WhiteColor,
        onSecondary = BlackColor,
        onBackground = BlackColor,
        onSurface = BlackColor,
    )

@Composable
fun PsyCMpTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = PsyCMpTypography,
        content = content,
    )
}
