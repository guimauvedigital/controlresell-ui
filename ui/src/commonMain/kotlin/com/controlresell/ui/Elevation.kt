package com.controlresell.ui

import androidx.compose.foundation.background
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

/**
 * One depth level: the surface color it draws, and an optional shadow under it.
 *
 * In the dark theme, depth comes from the surface tone and only floating content (level 3) has a shadow.
 * In the light theme, surfaces are white over a light gray background, with a soft shadow.
 */
@Immutable
data class ElevationLevel(
    val surface: Color,
    val shadow: Shadow? = null,
)

/**
 * Depth levels, from the screen background (level 0) to floating content such as menus and popovers (level 3).
 */
@Immutable
data class ControlResellElevation(
    /** Screen background. */
    val level0: ElevationLevel,
    /** Inset area, field. */
    val level1: ElevationLevel,
    /** Card. */
    val level2: ElevationLevel,
    /** Menu, popover. */
    val level3: ElevationLevel,
)

val DarkElevation = ControlResellElevation(
    level0 = ElevationLevel(surface = DarkColorScheme.background),
    level1 = ElevationLevel(surface = DarkColorScheme.surfaceLow),
    level2 = ElevationLevel(surface = DarkColorScheme.surface),
    level3 = ElevationLevel(
        surface = DarkColorScheme.surfaceHigh,
        shadow = Shadow(
            radius = 10.dp,
            color = Black.copy(alpha = 0.5f),
            offset = DpOffset(0.dp, 4.dp),
        ),
    ),
)

/**
 * The light theme marks depth with white surfaces and a soft gray shadow, the one of the web app.
 */
private val LightShadow = Shadow(
    radius = 10.dp,
    color = Color(0xFF808080).copy(alpha = 0.05f),
    spread = (-3).dp,
    offset = DpOffset(0.dp, 4.dp),
)

val LightElevation = ControlResellElevation(
    level0 = ElevationLevel(surface = LightColorScheme.background),
    level1 = ElevationLevel(surface = LightColorScheme.surface, shadow = LightShadow),
    level2 = ElevationLevel(surface = LightColorScheme.surface, shadow = LightShadow),
    level3 = ElevationLevel(surface = LightColorScheme.surface, shadow = LightShadow),
)

/**
 * Draws [level]: its shadow (if any) then its surface, both in [shape].
 *
 * Pass the container's shape: with the default [RectangleShape], a rounded container gets a square shadow and surface.
 * Nothing is clipped, so clip the content separately if it must follow the shape.
 */
fun Modifier.elevated(level: ElevationLevel, shape: Shape = RectangleShape): Modifier =
    this
        .then(if (level.shadow != null) Modifier.dropShadow(shape, level.shadow) else Modifier)
        .background(level.surface, shape)
