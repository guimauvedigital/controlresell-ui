package com.controlresell.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Width classes, at the thresholds of androidx.window (600 and 840 dp), so that adaptive layouts built on it
 * agree with these classes.
 */
enum class WindowWidthClass {
    /** Below 600 dp: a phone in portrait. */
    Compact,

    /** 600 to 839 dp: a tablet in portrait, a narrow desktop window. */
    Medium,

    /** 840 dp and more: a tablet in landscape, desktop, web. */
    Expanded,
}

/**
 * Height classes, at the thresholds of androidx.window (480 and 900 dp).
 */
enum class WindowHeightClass {
    /** Below 480 dp: a phone in landscape. */
    Compact,

    /** 480 to 899 dp. */
    Medium,

    /** 900 dp and more. */
    Expanded,
}

/**
 * The size of the Compose view the theme is drawn in, and its classes.
 *
 * [ControlResellTheme] measures it at its root, so it is the size of the Compose view itself, also when the view is
 * embedded in a host (React Native, a web page), not the size of the host's window.
 *
 * Its shape is closed: it keeps these two fields, and anything new comes as a property, so that its constructor,
 * `copy()` and destructuring stay compatible.
 */
@Immutable
data class WindowSize(val width: Dp, val height: Dp) {

    val widthClass: WindowWidthClass
        get() = when {
            width < 600.dp -> WindowWidthClass.Compact
            width < 840.dp -> WindowWidthClass.Medium
            else -> WindowWidthClass.Expanded
        }

    /**
     * Follows the view live: on a phone whose window shrinks for the keyboard, it can turn Compact while the user types.
     */
    val heightClass: WindowHeightClass
        get() = when {
            height < 480.dp -> WindowHeightClass.Compact
            height < 900.dp -> WindowHeightClass.Medium
            else -> WindowHeightClass.Expanded
        }

}

/**
 * The current [WindowSize], provided by [ControlResellTheme].
 *
 * Outside the theme it is 0 × 0 dp, so Compact: a screen drawn without the theme gets the phone layout. A host that
 * measures its Compose view at 0 × 0 before its first layout (an embedded view) gets Compact for that first frame.
 *
 * Override it inside the theme, with `CompositionLocalProvider(LocalWindowSize provides WindowSize(…))`, in tests
 * and stories: the outermost theme replaces a value provided outside it.
 */
val LocalWindowSize = compositionLocalOf { WindowSize(0.dp, 0.dp) }

/**
 * True below the outermost [ControlResellTheme], which measured the size: a nested theme neither measures it again nor
 * replaces an override.
 */
internal val LocalWindowSizeMeasured = staticCompositionLocalOf { false }

/**
 * Picks a value for the current width class: a padding, a number of columns, a screen variant...
 *
 * `windowSizeValue(compact = 1, expanded = 3)` gives 1 column on a phone and on a tablet in portrait, 3 above.
 */
@Composable
@ReadOnlyComposable
fun <T> windowSizeValue(compact: T, medium: T = compact, expanded: T = medium): T =
    LocalWindowSize.current.widthClass.select(compact, medium, expanded)

/**
 * The size the theme provides: the space it measured, or, in an unbounded direction (a scrolling parent, where the
 * maximum is infinite), the size known from outside, so that a phone never reads as Expanded.
 */
internal fun measuredWindowSize(width: Dp?, height: Dp?, outside: WindowSize) =
    WindowSize(width ?: outside.width, height ?: outside.height)

internal fun <T> WindowWidthClass.select(compact: T, medium: T, expanded: T): T = when (this) {
    WindowWidthClass.Compact -> compact
    WindowWidthClass.Medium -> medium
    WindowWidthClass.Expanded -> expanded
}
