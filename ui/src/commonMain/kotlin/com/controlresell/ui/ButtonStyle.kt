package com.controlresell.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp

@Immutable
data class ButtonStyle(
    val backgroundColor: Color = Color.Unspecified,
    val underlayColor: Color = Color.Unspecified,
    val textColor: Color = Color.Unspecified,
)

val PrimaryButtonStyle
    @Composable get() = ButtonStyle(
        backgroundColor = LocalColorScheme.current.primary,
        underlayColor = LocalColorScheme.current.primaryPressed,
        textColor = LocalColorScheme.current.onPrimary,
    )

val PrimaryTransparentButtonStyle
    @Composable get() = ButtonStyle(
        backgroundColor = LocalColorScheme.current.primaryContainer,
        underlayColor = LocalColorScheme.current.primaryPressed.copy(alpha = 0.1f),
        textColor = LocalColorScheme.current.primaryContent,
    )

/**
 * The inverse of the screen: white on a dark background, near black on a light one.
 */
val SecondaryButtonStyle
    @Composable get() = ButtonStyle(
        backgroundColor = LocalColorScheme.current.onBackground,
        underlayColor = lerp(LocalColorScheme.current.onBackground, LocalColorScheme.current.background, 0.2f),
        textColor = LocalColorScheme.current.background,
    )
