package com.bistrio.ds.icons

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

private val DefaultIconSize = 24.dp

@Composable
fun BistrioIcon(
    icon: ImageVector,
    modifier: Modifier = Modifier,
    size: Dp = DefaultIconSize,
    tint: Color = Color.Unspecified,
    contentDescription: String? = null
) {
    if (BistrioIcons.isOriginalColors(icon)) {
        Image(icon, contentDescription, modifier.size(size))
    } else {
        Icon(icon, contentDescription, modifier.size(size), tint = tint)
    }
}
