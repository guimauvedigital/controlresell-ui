package com.controlresell.ui

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.spring as springSpec
import androidx.compose.runtime.Immutable

/**
 * Animation durations (in milliseconds), easings and springs.
 *
 * Durations: [xs] for a press, [sm] for a release, [md] for most transitions, then [lg], [xl] and [xxl].
 * A looping animation (such as the activity indicator's rotation) keeps its own cycle duration.
 */
@Immutable
data class ControlResellMotion(
    val xs: Int = 100,
    val sm: Int = 150,
    val md: Int = 200,
    val lg: Int = 300,
    val xl: Int = 400,
    val xxl: Int = 600,
    /** Default curve of a transition. */
    val standard: Easing = FastOutSlowInEasing,
    /** Content entering the screen: fast start, slow end (cubic out). */
    val decelerate: Easing = CubicBezierEasing(0.33f, 1f, 0.68f, 1f),
    /** A more pronounced deceleration, for content that should draw attention. */
    val emphasized: Easing = CubicBezierEasing(0.16f, 1f, 0.3f, 1f),
    val springDampingRatio: Float = 0.82f,
    val springBouncyDampingRatio: Float = 0.63f,
    val springStiffness: Float = 230f,
) {

    /** The default spring, with little overshoot. */
    fun <T> spring(visibilityThreshold: T? = null): SpringSpec<T> =
        springSpec(springDampingRatio, springStiffness, visibilityThreshold)

    /** A spring that visibly bounces. */
    fun <T> springBouncy(visibilityThreshold: T? = null): SpringSpec<T> =
        springSpec(springBouncyDampingRatio, springStiffness, visibilityThreshold)

}
