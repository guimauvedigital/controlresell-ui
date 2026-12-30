package com.controlresell.ui

import androidx.compose.ui.unit.dp

/**
 * Spacing scale for paddings, margins and gaps: a 4 dp grid with half steps below 12 dp (2, 6 and 10).
 *
 * Spacing never changes with the theme, so it is a constant rather than a theme value.
 * Sizes (an icon, a switch track, an indicator) are not spacings and stay plain `dp` values.
 */
object Spacing {
    val s2 = 2.dp
    val s4 = 4.dp
    val s6 = 6.dp
    val s8 = 8.dp
    val s10 = 10.dp
    val s12 = 12.dp
    val s16 = 16.dp
    val s20 = 20.dp
    val s24 = 24.dp
    val s32 = 32.dp
}
