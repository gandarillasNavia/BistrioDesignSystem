package com.bistrio.ds.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.dp

private val LocalSpacing = staticCompositionLocalOf { BistrioSpacing() }
private val LocalStatusColors = staticCompositionLocalOf { DefaultStatusColors }

// Provisional radii: to be checked against Figma.
private val BistrioShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp)
)

@Composable
fun BistrioTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalSpacing provides BistrioSpacing(),
        LocalStatusColors provides DefaultStatusColors
    ) {
        MaterialTheme(
            colorScheme = BistrioLightColorScheme,
            typography = bistrioTypography(),
            shapes = BistrioShapes,
            content = content
        )
    }
}

/** Access to the tokens: `BistrioTheme.spacing.large`, `BistrioTheme.statusColors.ready`. */
object BistrioTheme {
    val colors: ColorScheme @Composable get() = MaterialTheme.colorScheme
    val typography: Typography @Composable get() = MaterialTheme.typography
    val spacing: BistrioSpacing @Composable get() = LocalSpacing.current
    val statusColors: StatusColors @Composable get() = LocalStatusColors.current
}
