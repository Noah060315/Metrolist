package com.metrolist.shared.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Shapes
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val LocalOneUiDesign = compositionLocalOf { false }

object OneUiTokens {
    val LightCanvas = Color(0xFFF6F6F8)
    val LightCard = Color(0xFFFCFCFC)
    val LightElevated = Color(0xFFEFEFF2)
    val LightPressed = Color(0xFFE4E4E7)
    val LightDivider = Color(0xFFE6E6E6)
    val LightTextPrimary = Color(0xFF010102)
    val LightTextSecondary = Color(0xFF636366)
    val AccentLight = Color(0xFF387AFF)

    val DarkCanvas = Color(0xFF010102)
    val DarkCard = Color(0xFF17171A)
    val DarkElevated = Color(0xFF222226)
    val DarkPressed = Color(0xFF2D2D31)
    val DarkDivider = Color(0xFF2E2E32)
    val DarkTextPrimary = Color(0xFFFAFAFA)
    val DarkTextSecondary = Color(0xFF99999D)
    val AccentDark = Color(0xFF3E91FF)

    val PureBlackCanvas = Color(0xFF000000)
    val PureBlackCard = Color(0xFF121215)

    val CardCornerRadius = 26.dp
    val SheetCornerRadius = 26.dp
    val DialogCornerRadius = 26.dp
    val DividerThickness = 0.5.dp
    val DividerHorizontalInset = 20.dp
    val ExpandedTopBarHeight = 200.dp
    val CollapsedTopBarHeight = 56.dp
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
val OneUiShapes =
    Shapes(
        extraSmall = RoundedCornerShape(14.dp),
        small = RoundedCornerShape(18.dp),
        medium = RoundedCornerShape(22.dp),
        large = RoundedCornerShape(26.dp),
        extraLarge = RoundedCornerShape(26.dp),
    ).run {
        copy(
            extraSmall = extraSmall.morphSafe(),
            small = small.morphSafe(),
            medium = medium.morphSafe(),
            large = large.morphSafe(),
            extraLarge = extraLarge.morphSafe(),
            largeIncreased = largeIncreased.morphSafe(),
            extraLargeIncreased = extraLargeIncreased.morphSafe(),
            extraExtraLarge = extraExtraLarge.morphSafe(),
        )
    }

fun ColorScheme.toOneUiColorScheme(
    darkTheme: Boolean,
    pureBlack: Boolean,
): ColorScheme {
    val canvas =
        when {
            darkTheme && pureBlack -> OneUiTokens.PureBlackCanvas
            darkTheme -> OneUiTokens.DarkCanvas
            else -> OneUiTokens.LightCanvas
        }
    val card =
        when {
            darkTheme && pureBlack -> OneUiTokens.PureBlackCard
            darkTheme -> OneUiTokens.DarkCard
            else -> OneUiTokens.LightCard
        }
    val elevated = if (darkTheme) OneUiTokens.DarkElevated else OneUiTokens.LightElevated
    val pressed = if (darkTheme) OneUiTokens.DarkPressed else OneUiTokens.LightPressed
    val divider = if (darkTheme) OneUiTokens.DarkDivider else OneUiTokens.LightDivider
    val textPrimary = if (darkTheme) OneUiTokens.DarkTextPrimary else OneUiTokens.LightTextPrimary
    val textSecondary = if (darkTheme) OneUiTokens.DarkTextSecondary else OneUiTokens.LightTextSecondary
    return copy(
        background = canvas,
        surface = canvas,
        surfaceDim = elevated,
        surfaceBright = card,
        surfaceContainerLowest = card,
        surfaceContainerLow = card,
        surfaceContainer = card,
        surfaceContainerHigh = elevated,
        surfaceContainerHighest = pressed,
        surfaceVariant = elevated,
        onSurface = textPrimary,
        onBackground = textPrimary,
        onSurfaceVariant = textSecondary,
        outline = divider,
        outlineVariant = divider,
    )
}
