package com.controlresell.ui

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * The color roles. Components read roles, so that they follow the light and dark themes. The exceptions are the
 * dark tints of the status chips, kept from 0.4.0, and white on saturated fills (glowing chips, counter badge,
 * switch knob).
 *
 * A text or icon color is named after the background it sits on: [onPrimary] on [primary], [onSurfaceVariant] on
 * [surface]... [primaryContent] is the brand green as a text or icon color on [background] or [surface]: it is the
 * brand green in the dark theme, and a darker green in the light theme, where the brand green is unreadable as text.
 *
 * In the light theme, every text color reaches 4.5:1 on each background it is drawn on, tinted containers included
 * (a banner, a status chip, a selected option): the state colors and the secondary grey are darkened until they do.
 */
@Immutable
data class ControlResellColorScheme(
    val isDark: Boolean,
    /** Background of the main action. */
    val primary: Color,
    /** Text and icons on [primary]. */
    val onPrimary: Color,
    /** [primary] while pressed. */
    val primaryPressed: Color,
    /** Tinted background: a selected option, a transparent button. */
    val primaryContainer: Color,
    /** Brand green text or icon on [background] or [surface]. */
    val primaryContent: Color,
    /** Purple accent, for large text and icons. */
    val secondary: Color,
    /** Text and icons on [secondary]. */
    val onSecondary: Color,
    /** Screen background. */
    val background: Color,
    /** Text and icons on [background]. */
    val onBackground: Color,
    /** Secondary text and icons on [background]. */
    val onBackgroundVariant: Color,
    /** Card. */
    val surface: Color,
    /** Inset area, field. */
    val surfaceLow: Color,
    /** Switch track, chip. */
    val surfaceHigh: Color,
    /** Text and icons on [surface]. */
    val onSurface: Color,
    /** Secondary text and icons on [surface]. */
    val onSurfaceVariant: Color,
    /** Border. */
    val outline: Color,
    /** Discreet border, such as an unchecked checkbox. */
    val outlineVariant: Color,
    /** Veil under a sheet or a dialog. */
    val scrim: Color,
    /** State colors, as text or icons on [background], [surface] and their own [container]. */
    val success: Color,
    val warning: Color,
    val error: Color,
    val info: Color,
)

/**
 * The tinted background of a state color: a success chip, a status...
 */
fun Color.container(): Color = copy(alpha = 0.16f)

val DarkColorScheme = ControlResellColorScheme(
    isDark = true,
    primary = Inchworm,
    onPrimary = ChineseBlack,
    primaryPressed = AndroidGreen,
    primaryContainer = InchwormOpacity12,
    primaryContent = Inchworm,
    secondary = LavenderIndigo,
    onSecondary = White,
    background = ChineseBlack,
    onBackground = White,
    onBackgroundVariant = Gray,
    surface = CharlestonGreen,
    surfaceLow = EerieBlack,
    surfaceHigh = Jet,
    onSurface = White,
    onSurfaceVariant = Gray,
    outline = Jet,
    outlineVariant = White.copy(alpha = 0.2f),
    scrim = Black.copy(alpha = 0.6f),
    success = Success,
    warning = PrincetonOrange,
    error = Error,
    info = RoyalBlue,
)

val LightColorScheme = ControlResellColorScheme(
    isDark = false,
    primary = Inchworm,
    onPrimary = ChineseBlack,
    primaryPressed = AndroidGreen,
    primaryContainer = InchwormOpacity12,
    primaryContent = Color(0xFF557A0D),
    secondary = LavenderIndigo,
    onSecondary = White,
    background = Color(0xFFF7F7F7),
    onBackground = DarkShade50,
    onBackgroundVariant = Color(0xFF606060),
    surface = White,
    surfaceLow = Color(0xFFF0F0F0),
    surfaceHigh = Color(0xFFE6E6E6),
    onSurface = DarkShade50,
    onSurfaceVariant = Color(0xFF606060),
    outline = Color(0xFFE0E0E0),
    outlineVariant = DarkShade50.copy(alpha = 0.12f),
    scrim = Black.copy(alpha = 0.4f),
    success = Color(0xFF306F40),
    warning = Color(0xFFA24702),
    error = Color(0xFFBA2013),
    info = Color(0xFF1D56D9),
)
