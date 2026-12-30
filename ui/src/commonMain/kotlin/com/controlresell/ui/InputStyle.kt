package com.controlresell.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle

@Immutable
data class InputStyle(
    val backgroundColor: Color = Color.Unspecified,
    val borderColor: Color = Color.Unspecified,
    val focusBorderColor: Color = Color.Unspecified,
    val textStyle: TextStyle = TextStyle.Default,
    val labelTextStyle: TextStyle = TextStyle.Default,
    val placeholderTextStyle: TextStyle = TextStyle.Default,
)

val DefaultInputStyle
    @Composable get() = InputStyle(
        backgroundColor = LocalColorScheme.current.surface,
        // A white field on a white card needs a border in the light theme; the dark field keeps its own surface as border.
        borderColor = if (LocalColorScheme.current.isDark) LocalColorScheme.current.surface else LocalColorScheme.current.outline,
        focusBorderColor = LocalColorScheme.current.onSurfaceVariant,
        textStyle = LocalTypography.current.p,
        labelTextStyle = LocalTypography.current.label,
        placeholderTextStyle = LocalTypography.current.p.copy(color = LocalColorScheme.current.onSurfaceVariant),
    )
