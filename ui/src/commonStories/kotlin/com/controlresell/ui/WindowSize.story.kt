package com.controlresell.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import org.jetbrains.compose.storytale.story

/**
 * Resize the window: the classes and the number of columns follow the width of the story.
 */
val WindowSizeClasses by story {
    val dark by parameter(true)

    ControlResellTheme(darkTheme = dark) {
        val windowSize = ControlResellTheme.windowSize
        val columns = windowSizeValue(compact = 1, medium = 2, expanded = 3)
        val typography = ControlResellTheme.typography

        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.s16),
            modifier = Modifier.padding(windowSizeValue(compact = Spacing.s16, expanded = Spacing.s32))
        ) {
            Text("${windowSize.width.value.toInt()} × ${windowSize.height.value.toInt()} dp", style = typography.h4)
            Text("Width: ${windowSize.widthClass}", style = typography.p)
            Text("Height: ${windowSize.heightClass}", style = typography.p)
            Text(
                "windowSizeValue(compact = 1, medium = 2, expanded = 3) = $columns",
                style = typography.label,
            )
            (1..6).chunked(columns).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(Spacing.s12), modifier = Modifier.fillMaxWidth()) {
                    row.forEach { index ->
                        Card(modifier = Modifier.weight(1f)) {
                            Text("Card $index", modifier = Modifier.padding(Spacing.s16))
                        }
                    }
                    repeat(columns - row.size) { Column(Modifier.weight(1f)) {} }
                }
            }
        }
    }
}
