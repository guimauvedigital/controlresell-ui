package com.controlresell.ui

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.test.Test
import kotlin.test.assertEquals

class WindowSizeTest {

    private fun width(dp: Dp) = WindowSize(dp, 800.dp).widthClass
    private fun height(dp: Dp) = WindowSize(400.dp, dp).heightClass

    @Test
    fun widthThresholdsAreThoseOfAndroidxWindow() {
        assertEquals(WindowWidthClass.Compact, width(0.dp))
        assertEquals(WindowWidthClass.Compact, width(599.9.dp))
        assertEquals(WindowWidthClass.Medium, width(600.dp))
        assertEquals(WindowWidthClass.Medium, width(839.9.dp))
        assertEquals(WindowWidthClass.Expanded, width(840.dp))
        assertEquals(WindowWidthClass.Expanded, width(Dp.Infinity))
    }

    @Test
    fun heightThresholdsAreThoseOfAndroidxWindow() {
        assertEquals(WindowHeightClass.Compact, height(0.dp))
        assertEquals(WindowHeightClass.Compact, height(479.9.dp))
        assertEquals(WindowHeightClass.Medium, height(480.dp))
        assertEquals(WindowHeightClass.Medium, height(899.9.dp))
        assertEquals(WindowHeightClass.Expanded, height(900.dp))
        assertEquals(WindowHeightClass.Expanded, height(Dp.Infinity))
    }

    @Test
    fun usualDevices() {
        // A phone in portrait, a tablet in portrait, a tablet in landscape (iPad 10th generation, in dp).
        assertEquals(WindowWidthClass.Compact, WindowSize(393.dp, 852.dp).widthClass)
        assertEquals(WindowWidthClass.Medium, WindowSize(820.dp, 1180.dp).widthClass)
        assertEquals(WindowWidthClass.Expanded, WindowSize(1180.dp, 820.dp).widthClass)
        // A phone in landscape has a compact height.
        assertEquals(WindowHeightClass.Compact, WindowSize(852.dp, 393.dp).heightClass)
    }

    @Test
    fun selectPicksTheValueOfEachClass() {
        // windowSizeValue(compact, medium = compact, expanded = medium) relies on select.
        assertEquals(listOf("c", "m", "e"), WindowWidthClass.entries.map { it.select("c", "m", "e") })
        assertEquals(listOf(1, 1, 3), WindowWidthClass.entries.map { it.select(1, 1, 3) })
    }

}
