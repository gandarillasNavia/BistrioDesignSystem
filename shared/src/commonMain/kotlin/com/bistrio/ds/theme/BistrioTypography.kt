package com.bistrio.ds.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.bistrio.ds.resources.Res
import com.bistrio.ds.resources.nunito_bold
import com.bistrio.ds.resources.nunito_medium
import com.bistrio.ds.resources.nunito_regular
import com.bistrio.ds.resources.nunito_semibold
import org.jetbrains.compose.resources.Font

private const val LINE_HEIGHT_FACTOR = 1.4f

/**
 * Scale in sp (follows the system font size, HU-17). Nothing below 12 sp.
 * Screen title 22 SemiBold · section/card title 18 SemiBold · body and prices 16 · secondary 14 · labels 12 Medium.
 */
@Composable
fun bistrioTypography(): Typography {
    val nunito = FontFamily(
        Font(Res.font.nunito_regular, FontWeight.Normal),
        Font(Res.font.nunito_medium, FontWeight.Medium),
        Font(Res.font.nunito_semibold, FontWeight.SemiBold),
        Font(Res.font.nunito_bold, FontWeight.Bold)
    )
    return remember(nunito) {
        fun style(size: Int, weight: FontWeight) = TextStyle(
            fontFamily = nunito,
            fontSize = size.sp,
            fontWeight = weight,
            lineHeight = (size * LINE_HEIGHT_FACTOR).sp
        )
        Typography(
            displayLarge = style(22, FontWeight.SemiBold),
            displayMedium = style(22, FontWeight.SemiBold),
            displaySmall = style(22, FontWeight.SemiBold),
            headlineLarge = style(22, FontWeight.SemiBold),
            headlineMedium = style(22, FontWeight.SemiBold),
            headlineSmall = style(22, FontWeight.SemiBold),
            titleLarge = style(22, FontWeight.SemiBold),
            titleMedium = style(18, FontWeight.SemiBold),
            titleSmall = style(16, FontWeight.SemiBold),
            bodyLarge = style(16, FontWeight.Normal),
            bodyMedium = style(14, FontWeight.Normal),
            bodySmall = style(14, FontWeight.Normal),
            labelLarge = style(16, FontWeight.Medium),   // buttons
            labelMedium = style(12, FontWeight.Medium),  // labels and tabs
            labelSmall = style(12, FontWeight.Medium)
        )
    }
}

/** Prices: main text size in bold. */
val Typography.price: TextStyle get() = bodyLarge.copy(fontWeight = FontWeight.Bold)
