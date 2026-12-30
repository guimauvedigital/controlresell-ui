package com.controlresell.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.adamglin.PhosphorIcons
import com.adamglin.phosphoricons.Bold
import com.adamglin.phosphoricons.bold.Check

@Immutable
data class OptionButtonStyle(
    val backgroundColor: Color = Color.Unspecified,
    val textColor: Color = Color.Unspecified,
    val borderColor: Color = Color.Unspecified,
    val textStyle: TextStyle = TextStyle.Default,
    val iconSize: Dp = 20.dp,
    val horizontalPadding: Dp = Spacing.s10,
    val verticalPadding: Dp = Spacing.s10,
    val defaultIcon: ImageVector? = null,
)

val DefaultOptionButtonStyle
    @Composable get() = OptionButtonStyle(
        backgroundColor = LocalColorScheme.current.onSurface.copy(alpha = OptionBackgroundAlpha),
        textColor = LocalColorScheme.current.onSurface,
        borderColor = Color.Transparent,
        textStyle = LocalTypography.current.p.copy(fontWeight = FontWeight.Bold),
        iconSize = 20.dp,
        horizontalPadding = Spacing.s10,
        verticalPadding = Spacing.s10,
    )

val SelectedOptionButtonStyle
    @Composable get() = OptionButtonStyle(
        backgroundColor = LocalColorScheme.current.primaryContainer,
        textColor = LocalColorScheme.current.primaryContent,
        borderColor = LocalColorScheme.current.primaryContent,
        textStyle = LocalTypography.current.p.copy(fontWeight = FontWeight.Bold),
        defaultIcon = PhosphorIcons.Bold.Check,
        iconSize = 20.dp,
        horizontalPadding = Spacing.s10,
        verticalPadding = Spacing.s10,
    )

val StatusOptionButtonStyle
    @Composable get() = OptionButtonStyle(
        backgroundColor = LocalColorScheme.current.onSurface.copy(alpha = OptionBackgroundAlpha),
        textColor = LocalColorScheme.current.onSurface,
        borderColor = Color.Transparent,
        textStyle = LocalTypography.current.p.copy(fontWeight = FontWeight.SemiBold),
        iconSize = 16.dp,
        horizontalPadding = Spacing.s10,
        verticalPadding = Spacing.s2,
    )

/**
 * Status chips. A glowing chip is the state color with white text. Otherwise, the dark theme keeps its own dark
 * tints, and the light theme uses the state color's container with the state color as text.
 */
@Composable
private fun statusStyle(glowing: Boolean, color: Color, darkBackground: Color, darkText: Color): OptionButtonStyle {
    val colors = LocalColorScheme.current
    return StatusOptionButtonStyle.copy(
        backgroundColor = when {
            glowing -> color
            colors.isDark -> darkBackground
            else -> color.container()
        },
        textColor = when {
            glowing -> Color.White
            colors.isDark -> darkText
            else -> color
        },
    )
}

val DraftStatusOptionButtonStyle
    @Composable get() = StatusOptionButtonStyle.copy(
        backgroundColor = if (LocalColorScheme.current.isDark) CssGray else LocalColorScheme.current.surfaceHigh,
        textColor = if (LocalColorScheme.current.isDark) Black else LocalColorScheme.current.onSurface,
    )

@Composable
fun PendingStatusOptionButtonStyle(glowing: Boolean = false): OptionButtonStyle =
    if (LocalColorScheme.current.isDark) StatusOptionButtonStyle.copy(
        backgroundColor = if (glowing) PendingBlue else Link.L900,
        textColor = if (glowing) Color.White else PictonBlue,
    ) else statusStyle(glowing, LocalColorScheme.current.info, Link.L900, PictonBlue)

@Composable
fun ProgressStatusOptionButtonStyle(glowing: Boolean = false): OptionButtonStyle =
    statusStyle(glowing, LocalColorScheme.current.warning, Warning.W900, LocalColorScheme.current.warning)

@Composable
fun DoneStatusOptionButtonStyle(glowing: Boolean = false): OptionButtonStyle =
    statusStyle(glowing, LocalColorScheme.current.success, RifleGreen, LocalColorScheme.current.primaryContent)

@Composable
fun ErrorStatusOptionButtonStyle(glowing: Boolean = false): OptionButtonStyle =
    statusStyle(glowing, LocalColorScheme.current.error, BrownCoffee, LocalColorScheme.current.error)

/** The default option background: the content color at 23 %. */
private const val OptionBackgroundAlpha = 0x3A / 255f
