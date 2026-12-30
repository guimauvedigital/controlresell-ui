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
    level0 = ElevationLevel(surface = ChineseBlack),
    level1 = ElevationLevel(surface = EerieBlack),
    level2 = ElevationLevel(surface = CharlestonGreen),
    level3 = ElevationLevel(
        surface = Jet,
        shadow = Shadow(
            radius = 10.dp,
            color = Black.copy(alpha = 0.5f),
            offset = DpOffset(0.dp, 4.dp),
        ),
    ),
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
