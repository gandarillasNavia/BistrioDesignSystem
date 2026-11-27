package com.bistrio.ds.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/** Brand palette. Each color has one job so every text/background pair keeps WCAG contrast (>= 4.5:1). */
object BistrioPalette {
    val TurquoiseLight = Color(0xFF97D6D6)  // backgrounds and bars only, always with brown text on top
    val TurquoiseDark = Color(0xFF1F6F6F)   // text, icons and borders that can be touched
    val Brown = Color(0xFF644536)           // main text, secondary color
    val Beige = Color(0xFFF2E6E0)           // field background
    val HintBrown = Color(0xFF75625A)       // helper text (replaces the gray #AAA9A9, 2.3:1)
    val Error = Color(0xFFB3261E)
    val White = Color(0xFFFFFFFF)
}

internal val BistrioLightColorScheme: ColorScheme = lightColorScheme(
    primary = BistrioPalette.TurquoiseDark,
    onPrimary = BistrioPalette.White,
    primaryContainer = BistrioPalette.TurquoiseLight,
    onPrimaryContainer = BistrioPalette.Brown,
    secondary = BistrioPalette.Brown,
    onSecondary = BistrioPalette.White,
    secondaryContainer = BistrioPalette.Beige,
    onSecondaryContainer = BistrioPalette.Brown,
    background = BistrioPalette.White,
    onBackground = BistrioPalette.Brown,
    surface = BistrioPalette.White,
    onSurface = BistrioPalette.Brown,
    surfaceVariant = BistrioPalette.Beige,
    onSurfaceVariant = BistrioPalette.HintBrown,
    outline = BistrioPalette.TurquoiseDark,
    error = BistrioPalette.Error,
    onError = BistrioPalette.White
)
