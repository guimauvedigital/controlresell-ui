package com.controlresell.ui

import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import org.jetbrains.compose.resources.stringResource
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

@Composable
fun Button(
    text: String? = null,
    modifier: Modifier = Modifier,
    style: ButtonStyle = LocalButtonStyle.current,
    enabled: Boolean = true,
    loading: Boolean = false,
    overridingContent: (@Composable (() -> Unit))? = null,
    onClick: () -> Unit,
) {

    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    val bgColor by animateColorAsState(
        targetValue = if (pressed) style.underlayColor else style.backgroundColor,
        animationSpec = tween(durationMillis = ControlResellTheme.motion.sm)
    )

    val loadingDescription = stringResource(Res.string.activity_indicator_loading)

    val opacity by animateFloatAsState(
        targetValue = if (!enabled || loading) 0.5f else 1f,
        animationSpec = tween(durationMillis = ControlResellTheme.motion.md)
    )

    Box(
        modifier = modifier
            .alpha(opacity)
            .clip(CircleShape)
            .background(bgColor)
            .clickable(
                enabled = enabled && !loading,
                onClick = onClick,
                role = Role.Button,
                interactionSource = interactionSource,
                indication = null, // we use opacity animation instead
            )
            .semantics { if (loading) stateDescription = loadingDescription }
            .padding(horizontal = Spacing.s24, vertical = Spacing.s12),
        contentAlignment = Alignment.Center
    ) {
        overridingContent?.invoke() ?: Text(
            text ?: "",
            color = style.textColor,
            style = LocalTypography.current.p
        )

        // The button keeps its text as name and says that it loads: the spinner adds nothing to it.
        if (loading) ActivityIndicator(size = 20.dp, modifier = Modifier.clearAndSetSemantics {})
    }

}
