package com.bistrio.ds.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import kotlin.test.Test
import kotlin.test.assertTrue

private const val WCAG_TEXT = 4.5
private const val WCAG_NON_TEXT = 3.0

class ContrastTest {
    private fun ratio(a: Color, b: Color): Double {
        val first = a.luminance().toDouble()
        val second = b.luminance().toDouble()
        return (maxOf(first, second) + 0.05) / (minOf(first, second) + 0.05)
    }

    private fun assertText(name: String, text: Color, background: Color) {
        val value = ratio(text, background)
        assertTrue(value >= WCAG_TEXT, "$name has contrast $value (< $WCAG_TEXT)")
    }

    @Test
    fun colorSchemePairsMeetWcagForText() {
        val s = BistrioLightColorScheme
        assertText("onPrimary/primary", s.onPrimary, s.primary)
        assertText("onPrimaryContainer/primaryContainer", s.onPrimaryContainer, s.primaryContainer)
        assertText("onSecondary/secondary", s.onSecondary, s.secondary)
        assertText("onSecondaryContainer/secondaryContainer", s.onSecondaryContainer, s.secondaryContainer)
        assertText("onBackground/background", s.onBackground, s.background)
        assertText("onSurface/surface", s.onSurface, s.surface)
        assertText("onSurfaceVariant/surfaceVariant (helper text)", s.onSurfaceVariant, s.surfaceVariant)
        assertText("primary on surface (links, icons)", s.primary, s.surface)
        assertText("onError/error", s.onError, s.error)
        assertText("error/surface", s.error, s.surface)
    }

    @Test
    fun touchableBordersMeetNonTextContrast() {
        val s = BistrioLightColorScheme
        assertTrue(ratio(s.outline, s.surface) >= WCAG_NON_TEXT)
        assertTrue(ratio(s.outline, s.surfaceVariant) >= WCAG_NON_TEXT)
    }

    @Test
    fun statusColorsMeetWcagForText() {
        val c = DefaultStatusColors
        listOf(
            "pending" to c.pending, "inPreparation" to c.inPreparation, "ready" to c.ready,
            "paid" to c.paid, "voided" to c.voided
        ).forEach { (name, status) -> assertText(name, status.content, status.container) }
    }
}
