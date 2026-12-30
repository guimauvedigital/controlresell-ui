package com.controlresell.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle

val LocalColorScheme = compositionLocalOf { DarkColorScheme }
val LocalTypography = compositionLocalOf { ControlResellTypography() }
val LocalElevation = staticCompositionLocalOf { DarkElevation }
val LocalMotion = staticCompositionLocalOf { ControlResellMotion() }
val LocalDefaultTextStyle = compositionLocalOf { TextStyle.Default }
val LocalButtonStyle = compositionLocalOf { ButtonStyle() }
val LocalOptionButtonStyle = compositionLocalOf { OptionButtonStyle() }
val LocalInputStyle = compositionLocalOf { InputStyle() }
val LocalBadgeStyle = compositionLocalOf { BadgeStyle() }
val LocalCardStyle = staticCompositionLocalOf { CardStyle() }
val LocalMenuItemStyle = staticCompositionLocalOf { MenuItemStyle() }
val LocalActivityIndicatorStyle = staticCompositionLocalOf { ActivityIndicatorStyle() }
val LocalNavigationBarStyle = staticCompositionLocalOf { NavigationBarStyle() }
val LocalNavigationHeaderStyle = staticCompositionLocalOf { NavigationHeaderStyle() }
val LocalTimelineItemStyle = staticCompositionLocalOf { TimelineItemStyle() }

/**
 * The current theme values, read inside [ControlResellTheme]: `ControlResellTheme.colors.primary`,
 * `ControlResellTheme.typography.p`, `ControlResellTheme.motion.md`...
 *
 * Values that change with the theme are here. Values that never change are constants: [Spacing] and [Radius].
 */
object ControlResellTheme {

    val colors: ControlResellColorScheme
        @Composable @ReadOnlyComposable get() = LocalColorScheme.current

    val typography: ControlResellTypography
        @Composable @ReadOnlyComposable get() = LocalTypography.current

    val elevation: ControlResellElevation
        @Composable @ReadOnlyComposable get() = LocalElevation.current

    val motion: ControlResellMotion
        @Composable @ReadOnlyComposable get() = LocalMotion.current

    val windowSize: WindowSize
        @Composable @ReadOnlyComposable get() = LocalWindowSize.current

}

/**
 * Applies the ControlResell theme to [content].
 *
 * The theme follows the system by default. Pass [darkTheme] to force a mode, for example
 * `ControlResellTheme(darkTheme = true) { … }` for a host that is dark only.
 *
 * It fills the space it is given. The outermost theme measures that space to provide [LocalWindowSize]; a theme
 * nested in it keeps the size measured outside. The outermost theme lays out its content with a
 * `BoxWithConstraints`, which throws if a parent asks it for its intrinsic size (`Modifier.height(IntrinsicSize.Min)`
 * around the theme): place the theme outside such a layout.
 */
@Composable
fun ControlResellTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    colors: ControlResellColorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
    content: @Composable () -> Unit,
) {

    CompositionLocalProvider(
        LocalColorScheme provides colors,
    ) {
        CompositionLocalProvider(
            LocalTypography provides Typography,
            LocalElevation provides if (colors.isDark) DarkElevation else LightElevation,
            LocalMotion provides ControlResellMotion(),
        ) {
            CompositionLocalProvider(
                LocalDefaultTextStyle provides LocalTypography.current.p,
                LocalButtonStyle provides PrimaryButtonStyle,
                LocalOptionButtonStyle provides DefaultOptionButtonStyle,
                LocalInputStyle provides DefaultInputStyle,
                LocalBadgeStyle provides DefaultBadgeStyle,
                LocalCardStyle provides DefaultCardStyle,
                LocalMenuItemStyle provides DefaultMenuItemStyle,
                LocalActivityIndicatorStyle provides DefaultActivityIndicatorStyle,
                LocalNavigationBarStyle provides DefaultNavigationBarStyle,
                LocalNavigationHeaderStyle provides DefaultNavigationHeaderStyle,
                LocalTimelineItemStyle provides DefaultTimelineItemStyle,
            ) {
                val modifier = Modifier.fillMaxSize().background(colors.background)
                if (LocalWindowSizeMeasured.current) {
                    Box(modifier) { content() }
                } else {
                    BoxWithConstraints(modifier) {
                        val size = measuredWindowSize(
                            maxWidth.takeIf { constraints.hasBoundedWidth },
                            maxHeight.takeIf { constraints.hasBoundedHeight },
                            LocalWindowSize.current,
                        )
                        CompositionLocalProvider(
                            LocalWindowSize provides size,
                            LocalWindowSizeMeasured provides true,
                        ) {
                            content()
                        }
                    }
                }
            }
        }
    }

}
