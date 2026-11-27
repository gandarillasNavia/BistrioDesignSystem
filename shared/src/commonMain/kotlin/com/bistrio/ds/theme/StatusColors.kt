package com.bistrio.ds.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class StatusColor(val container: Color, val content: Color)

/** Fixed colors for order and ticket states; never change them per screen. */
@Immutable
data class StatusColors(
    val pending: StatusColor,
    val inPreparation: StatusColor,
    val ready: StatusColor,
    val paid: StatusColor,
    val voided: StatusColor
)

val DefaultStatusColors = StatusColors(
    pending = StatusColor(Color(0xFFFFE9B5), Color(0xFF6B4A00)),
    inPreparation = StatusColor(Color(0xFFD6E4FF), Color(0xFF1B3F7A)),
    ready = StatusColor(Color(0xFFCDEFD3), Color(0xFF1B5E2E)),
    paid = StatusColor(Color(0xFFD3F0F0), Color(0xFF0F4D4D)),
    voided = StatusColor(Color(0xFFF9D8D6), Color(0xFF7A1712))
)
