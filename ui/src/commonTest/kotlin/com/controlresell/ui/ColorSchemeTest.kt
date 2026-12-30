package com.controlresell.ui

import androidx.compose.ui.graphics.Color
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ColorSchemeTest {

    @Test
    fun darkScheme() = with(DarkColorScheme) {
        assertTrue(isDark)
        assertEquals(Color(0xFFBFEE61), primary)
        assertEquals(Color(0xFF111111), onPrimary)
        assertEquals(Color(0xFFA5D641), primaryPressed)
        assertEquals(Color(0x1FBFEE61), primaryContainer)
        assertEquals(Color(0xFFBFEE61), primaryContent)
        assertEquals(Color(0xFFA04DF4), secondary)
        assertEquals(Color(0xFFFFFFFF), onSecondary)
        assertEquals(Color(0xFF111111), background)
        assertEquals(Color(0xFFFFFFFF), onBackground)
        assertEquals(Color(0xFFB7B7B7), onBackgroundVariant)
        assertEquals(Color(0xFF29292C), surface)
        assertEquals(Color(0xFF1C1C1E), surfaceLow)
        assertEquals(Color(0xFF343434), surfaceHigh)
        assertEquals(Color(0xFFFFFFFF), onSurface)
        assertEquals(Color(0xFFB7B7B7), onSurfaceVariant)
        assertEquals(Color(0xFF343434), outline)
        assertEquals(Color.White.copy(alpha = 0.2f), outlineVariant)
        assertEquals(Color.Black.copy(alpha = 0.6f), scrim)
        assertEquals(Color(0xFF5BB974), success)
        assertEquals(Color(0xFFFD7F20), warning)
        assertEquals(Color(0xFFEE675C), error)
        assertEquals(Color(0xFF2C64E3), info)
    }

    @Test
    fun lightScheme() = with(LightColorScheme) {
        assertFalse(isDark)
        assertEquals(Color(0xFFBFEE61), primary)
        assertEquals(Color(0xFF111111), onPrimary)
        assertEquals(Color(0xFF557A0D), primaryContent)
        assertEquals(Color(0xFFF7F7F7), background)
        assertEquals(Color(0xFF121212), onBackground)
        assertEquals(Color(0xFF606060), onBackgroundVariant)
        assertEquals(Color(0xFFFFFFFF), surface)
        assertEquals(Color(0xFFF0F0F0), surfaceLow)
        assertEquals(Color(0xFFE6E6E6), surfaceHigh)
        assertEquals(Color(0xFF121212), onSurface)
        assertEquals(Color(0xFF606060), onSurfaceVariant)
        assertEquals(Color(0xFFE0E0E0), outline)
        assertEquals(Color(0xFF121212).copy(alpha = 0.12f), outlineVariant)
        assertEquals(Color.Black.copy(alpha = 0.4f), scrim)
        assertEquals(Color(0xFF306F40), success)
        assertEquals(Color(0xFFA24702), warning)
        assertEquals(Color(0xFFBA2013), error)
        assertEquals(Color(0xFF1D56D9), info)
    }

    @Test
    fun containerIsTheColorAt16Percent() {
        assertEquals(Color(0xFF5BB974).copy(alpha = 0.16f), Color(0xFF5BB974).container())
    }

    @Test
    fun elevationFollowsTheScheme() {
        assertEquals(DarkColorScheme.background, DarkElevation.level0.surface)
        assertEquals(DarkColorScheme.surface, DarkElevation.level2.surface)
        assertEquals(LightColorScheme.background, LightElevation.level0.surface)
        assertEquals(Color.White, LightElevation.level2.surface)
    }

}
