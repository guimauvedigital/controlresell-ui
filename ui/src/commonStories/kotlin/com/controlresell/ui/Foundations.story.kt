package com.controlresell.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.storytale.story

val Foundations by story {
    val dark by parameter(true)

    ControlResellTheme(darkTheme = dark) {
        val sample by parameter("Stock 1 234,50 €")

        val spacings = listOf(
            "s2" to Spacing.s2, "s4" to Spacing.s4, "s6" to Spacing.s6, "s8" to Spacing.s8, "s10" to Spacing.s10,
            "s12" to Spacing.s12, "s16" to Spacing.s16, "s20" to Spacing.s20, "s24" to Spacing.s24, "s32" to Spacing.s32,
        )
        val radii = listOf(
            "xs" to Radius.xs, "sm" to Radius.sm, "md" to Radius.md, "lg" to Radius.lg, "xl" to Radius.xl,
        )
        val elevation = ControlResellTheme.elevation
        val levels = listOf(
            "level0" to elevation.level0, "level1" to elevation.level1,
            "level2" to elevation.level2, "level3" to elevation.level3,
        )
        val typography = ControlResellTheme.typography
        val styles = listOf(
            "h1" to typography.h1, "h2" to typography.h2, "h3" to typography.h3, "h4" to typography.h4,
            "h5" to typography.h5, "h6" to typography.h6, "h6Bold" to typography.h6Bold,
            "h6Semibold" to typography.h6Semibold, "p" to typography.p, "label" to typography.label,
            "labelSmall" to typography.labelSmall, "labelVerySmall" to typography.labelVerySmall,
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.s24),
            modifier = Modifier.padding(Spacing.s16).verticalScroll(rememberScrollState())
        ) {
            Section("Spacing") {
                spacings.forEach { (name, value) -> TokenRow(name, value) { Bar(value) } }
            }
            Section("Radius") {
                Row(horizontalArrangement = Arrangement.spacedBy(Spacing.s12)) {
                    radii.forEach { (name, value) ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                Modifier
                                    .size(48.dp)
                                    .background(ControlResellTheme.colors.surface, RoundedCornerShape(value))
                            )
                            Text(name, style = typography.labelSmall, modifier = Modifier.padding(top = Spacing.s4))
                        }
                    }
                }
            }
            Section("Elevation") {
                Box(Modifier.elevated(elevation.level0).padding(Spacing.s12)) {
                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.s12)) {
                        levels.forEach { (name, level) ->
                            Box(
                                Modifier
                                    .elevated(level, RoundedCornerShape(Radius.md))
                                    .padding(horizontal = Spacing.s16, vertical = Spacing.s12)
                            ) {
                                Text(name, style = typography.label)
                            }
                        }
                    }
                }
            }
            Section("Typography") {
                styles.forEach { (name, style) ->
                    Column {
                        Text(name, style = typography.labelVerySmall)
                        Text(sample, style = style, maxLines = 1)
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(Spacing.s32)) {
                    listOf(
                        "p.tabularNumbers()" to typography.p.tabularNumbers(),
                        "p" to typography.p,
                    ).forEach { (name, style) ->
                        Column {
                            Text(name, style = typography.labelVerySmall)
                            Text("111,11 €", style = style)
                            Text("888,88 €", style = style)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Section(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(Spacing.s8)) {
        Text(title, style = ControlResellTheme.typography.h5)
        content()
    }
}

@Composable
private fun TokenRow(name: String, value: Dp, content: @Composable () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("$name · ${value.value.toInt()} dp", style = ControlResellTheme.typography.label, modifier = Modifier.width(96.dp))
        content()
    }
}

@Composable
private fun Bar(value: Dp) {
    Box(
        Modifier
            .width(value)
            .height(Spacing.s12)
            .background(ControlResellTheme.colors.primary)
    )
}
