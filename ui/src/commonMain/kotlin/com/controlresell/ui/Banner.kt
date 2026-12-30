package com.controlresell.ui

import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun Banner(
    style: BannerStyle,
    description: String,
    title: String? = null,
    modifier: Modifier = Modifier,
) {

    val backgroundColor = style.color.copy(alpha = 0.125f)

    Row(
        modifier = modifier
            // Read by screen readers when it appears or changes, without interrupting what they are saying.
            .semantics(mergeDescendants = true) { liveRegion = LiveRegionMode.Polite }
            .background(backgroundColor, RoundedCornerShape(Radius.lg))
            .padding(horizontal = Spacing.s16, vertical = Spacing.s12),
        verticalAlignment = Alignment.Top
    ) {
        style.icon?.let {
            Icon(
                imageVector = it,
                contentDescription = null,
                tint = style.color,
                modifier = Modifier.size(style.iconSize)
            )
        }

        Spacer(modifier = Modifier.width(Spacing.s12))

        Column(modifier = Modifier.weight(1f)) {
            if (title != null) {
                Text(
                    text = title,
                    style = LocalTypography.current.h6Semibold
                )
                Spacer(Modifier.height(Spacing.s4))
            }
            Text(
                text = description,
                style = LocalTypography.current.label,
            )
        }
    }
}
