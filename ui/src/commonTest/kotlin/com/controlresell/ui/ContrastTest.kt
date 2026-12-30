package com.controlresell.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.luminance
import kotlin.math.max
import kotlin.math.min
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.fail

/**
 * WCAG 2 contrast of every text and icon color on each background the components draw it on, in both themes:
 * 4.5:1 for body text, 3:1 for large text and icons. Tinted backgrounds are composited over the screen background,
 * as on screen.
 */
class ContrastTest {

    private data class ContrastPair(val name: String, val text: Color, val background: Color, val minimum: Float)

    private fun contrast(a: Color, b: Color): Float {
        val la = a.luminance()
        val lb = b.luminance()
        return (max(la, lb) + 0.05f) / (min(la, lb) + 0.05f)
    }

    private fun text(name: String, text: Color, background: Color) = ContrastPair(name, text, background, 4.5f)
    private fun icon(name: String, icon: Color, background: Color) = ContrastPair(name, icon, background, 3f)

    private fun commonPairs(c: ControlResellColorScheme): List<ContrastPair> {
        val elevation = if (c.isDark) DarkElevation else LightElevation
        val bannerColors = listOf("warning" to c.warning, "error" to c.error, "success" to c.primaryContent, "info" to c.info)
        return listOf(
            text("onPrimary on primary", c.onPrimary, c.primary),
            text("onBackground on background", c.onBackground, c.background),
            text("onBackgroundVariant on background", c.onBackgroundVariant, c.background),
            text("onSurface on surface", c.onSurface, c.surface),
            text("onSurfaceVariant on surface", c.onSurfaceVariant, c.surface),
            text("primaryContent on background", c.primaryContent, c.background),
            text("primaryContent on surface", c.primaryContent, c.surface),
            text("success on background", c.success, c.background),
            text("warning on background", c.warning, c.background),
            text("error on background", c.error, c.background),
            text("success on surface", c.success, c.surface),
            text("warning on surface", c.warning, c.surface),
            text("error on surface", c.error, c.surface),
            text("secondary button", c.background, c.onBackground),
            text("selected option, transparent button", c.primaryContent, c.primaryContainer.compositeOver(c.background)),
            text("disabled option", c.background, c.onSurfaceVariant),
            icon("checkbox check on primary", c.onPrimary, c.primary),
            text("item in a menu", c.onSurface, elevation.level3.surface),
            text("blocked item in a menu", c.onSurfaceVariant, elevation.level3.surface),
            text("excluded item in a menu", c.error, elevation.level3.surface),
            text("popular chip in a menu", c.success, c.success.container().compositeOver(elevation.level3.surface)),
            // White on the purple accent is 4.32:1: the accent is for large text and icons only.
            icon("onSecondary on secondary", c.onSecondary, c.secondary),
            icon("info on background", c.info, c.background),
        ) + bannerColors.flatMap { (name, color) ->
            // Banner draws its color at 12.5 % behind the text.
            val tint = color.copy(alpha = 0.125f).compositeOver(c.background)
            listOf(
                text("$name banner title", c.onBackground, tint),
                text("$name banner description", c.onBackgroundVariant, tint),
                icon("$name banner icon", color, tint),
            )
        }
    }

    // Status chips of OptionButtonStyle: the light theme uses the state color's container.
    private fun lightChipPairs(c: ControlResellColorScheme) =
        listOf("pending" to c.info, "progress" to c.warning, "done" to c.success, "error" to c.error).flatMap { (name, color) ->
            listOf(
                text("$name chip", color, color.container().compositeOver(c.background)),
                text("glowing $name chip", Color.White, color),
            )
        }

    // The dark theme keeps the tints of 0.4.0, so that the dark screens do not change.
    private fun darkChipPairs(c: ControlResellColorScheme) = listOf(
        text("pending chip", PictonBlue, Link.L900),
        text("progress chip", c.warning, Warning.W900),
        text("done chip", c.primaryContent, RifleGreen),
        text("error chip", c.error, BrownCoffee),
        text("glowing pending chip", Color.White, PendingBlue),
        text("glowing progress chip", Color.White, c.warning),
        text("glowing done chip", Color.White, c.success),
        text("glowing error chip", Color.White, c.error),
    )

    private fun failures(pairs: List<ContrastPair>) =
        pairs.filter { contrast(it.text, it.background) < it.minimum }.map { it.name }.toSet()

    private fun report(pairs: List<ContrastPair>, names: Set<String>) =
        pairs.filter { it.name in names }.joinToString("\n") { "${it.name}: ${contrast(it.text, it.background)}" }

    @Test
    fun lightThemeMeetsAaEverywhere() {
        val pairs = commonPairs(LightColorScheme) + lightChipPairs(LightColorScheme)
        val failing = failures(pairs)
        if (failing.isNotEmpty()) fail("Contrast below the WCAG AA threshold:\n" + report(pairs, failing))
    }

    @Test
    fun darkThemeMeetsAaOutsideItsKnownLimits() {
        val pairs = commonPairs(DarkColorScheme) + darkChipPairs(DarkColorScheme)
        val failing = failures(pairs) - knownDarkLimits
        if (failing.isNotEmpty()) fail("Contrast below the WCAG AA threshold:\n" + report(pairs, failing))
    }

    @Test
    fun darkKnownLimitsAreStillBelowAa() {
        // When one of them is fixed, remove it from knownDarkLimits.
        assertEquals(knownDarkLimits, failures(commonPairs(DarkColorScheme) + darkChipPairs(DarkColorScheme)))
    }

    /**
     * Below 4.5:1 in the dark theme, unchanged from 0.4.0 so that the dark screens stay identical.
     */
    private val knownDarkLimits = setOf(
        "progress chip",
        "error chip",
        "glowing pending chip",
        "glowing progress chip",
        "glowing done chip",
        "glowing error chip",
        "popular chip in a menu",
        // Was 6.7:1 on the black list of 0.4.0; the list now draws the level 3 surface.
        "excluded item in a menu",
    )

    @Test
    fun brandGreenIsUnreadableAsTextInLight() {
        // Why primaryContent exists: the brand green itself is far below 4.5:1 on the light background.
        assertTrue(contrast(LightColorScheme.primary, LightColorScheme.background) < 1.5f)
    }

}
