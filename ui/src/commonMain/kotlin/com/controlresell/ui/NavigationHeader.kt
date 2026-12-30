package com.controlresell.ui

import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow

@Composable
fun NavigationHeader(
    title: String? = null,
    modifier: Modifier = Modifier,
    style: NavigationHeaderStyle = LocalNavigationHeaderStyle.current,
    startElement: (@Composable () -> Unit)? = null,
    endElement: (@Composable () -> Unit)? = null,
    content: @Composable (() -> Unit)? = null,
) {
    Box(
        modifier = modifier
            .background(style.backgroundColor)
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.safeContent.only(WindowInsetsSides.Top))
                .padding(vertical = Spacing.s8, horizontal = Spacing.s16),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                startElement?.invoke()
            }

            // If children are provided → use them, otherwise show title
            Box(modifier = Modifier.weight(3f), contentAlignment = Alignment.Center) {
                if (content != null) {
                    content()
                } else if (title != null) {
                    Text(
                        text = title,
                        style = style.titleStyle,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.semantics { heading() }
                    )
                }
            }

            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterEnd) {
                endElement?.invoke()
            }
        }
    }
}
