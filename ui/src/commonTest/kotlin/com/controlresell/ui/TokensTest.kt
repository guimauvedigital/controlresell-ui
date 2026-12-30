package com.controlresell.ui

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import kotlin.math.abs
import kotlin.math.sqrt
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class TokensTest {

    @Test
    fun spacingScale() {
        assertEquals(
            listOf(2, 4, 6, 8, 10, 12, 16, 20, 24, 32).map { it.dp },
            with(Spacing) { listOf(s2, s4, s6, s8, s10, s12, s16, s20, s24, s32) },
        )
    }

    @Test
    fun radiusScale() {
        assertEquals(
            listOf(4, 6, 8, 12, 16).map { it.dp },
            with(Radius) { listOf(xs, sm, md, lg, xl) },
        )
    }

    @Test
    @Suppress("DEPRECATION")
    fun roundedRadiusKeepsItsValue() {
        assertEquals(8.dp, RoundedRadius)
        assertEquals(RoundedCorners(8.dp, 8.dp, 8.dp, 8.dp), FullRoundedCorners)
    }

    @Test
    fun motionDurations() {
        val motion = ControlResellMotion()
        assertEquals(
            listOf(100, 150, 200, 300, 400, 600),
            with(motion) { listOf(xs, sm, md, lg, xl, xxl) },
        )
    }

    @Test
    fun motionEasings() {
        val motion = ControlResellMotion()
        assertEquals(FastOutSlowInEasing, motion.standard)
        assertEquals(CubicBezierEasing(0.33f, 1f, 0.68f, 1f), motion.decelerate)
        assertEquals(CubicBezierEasing(0.16f, 1f, 0.3f, 1f), motion.emphasized)
    }

    /**
     * The springs are React Native's `Animated.spring` with its default tension (40) and a friction of 8 (standard)
     * or 6 (bouncy), converted with its Origami formulas:
     * stiffness = (tension - 30) * 3.62 + 194, damping = (friction - 8) * 3 + 25, ratio = damping / (2 * sqrt(stiffness)).
     */
    @Test
    fun motionSpringsMatchReactNativeFriction() {
        val motion = ControlResellMotion()
        val stiffness = (40 - 30) * 3.62f + 194f
        fun ratio(friction: Int) = ((friction - 8) * 3 + 25) / (2 * sqrt(stiffness))

        assertEquals(230f, motion.springStiffness)
        assertTrue(abs(stiffness - motion.springStiffness) < 0.5f)
        assertTrue(abs(ratio(8) - motion.springDampingRatio) < 0.01f)
        assertTrue(abs(ratio(6) - motion.springBouncyDampingRatio) < 0.01f)
        assertEquals(0.82f, motion.spring<Float>().dampingRatio)
        assertEquals(230f, motion.spring<Float>().stiffness)
        assertEquals(0.63f, motion.springBouncy<Float>().dampingRatio)
    }

    @Test
    fun darkElevationUsesTheSurfacesOfToday() {
        assertEquals(Color(0xFF111111), DarkElevation.level0.surface)
        assertEquals(Color(0xFF1C1C1E), DarkElevation.level1.surface)
        assertEquals(Color(0xFF29292C), DarkElevation.level2.surface)
        assertEquals(Color(0xFF343434), DarkElevation.level3.surface)
        assertNull(DarkElevation.level0.shadow)
        assertNull(DarkElevation.level1.shadow)
        assertNull(DarkElevation.level2.shadow)
    }

    @Test
    fun darkElevationShadowsOnlyFloatingContent() {
        val shadow = assertNotNull(DarkElevation.level3.shadow)
        assertEquals(10.dp, shadow.radius)
        assertEquals(DpOffset(0.dp, 4.dp), shadow.offset)
        assertEquals(Color.Black.copy(alpha = 0.5f), shadow.color)
    }

}
