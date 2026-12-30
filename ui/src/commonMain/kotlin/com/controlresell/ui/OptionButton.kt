package com.controlresell.ui

import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import org.jetbrains.compose.resources.stringResource
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun OptionButton(
    text: String? = null,
    label: String? = null,
    icon: ImageVector? = null,
    onClick: (() -> Unit)? = null,
    style: OptionButtonStyle = LocalOptionButtonStyle.current,
    modifier: Modifier = Modifier,
    bubbleModifier: Modifier = Modifier,
    beforeText: (@Composable (Color) -> Unit)? = null,
    afterText: (@Composable (Color) -> Unit)? = null,
    enabled: Boolean = true,
    loading: Boolean = false,
    badgeCount: Int? = null,
    iconLabel: (@Composable (Modifier) -> Unit)? = null,
    selected: Boolean? = null,
) {

    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    val underlayAlpha by animateFloatAsState(
        targetValue = if (pressed) 0.1f else 0f,
        animationSpec = tween(durationMillis = if (pressed) ControlResellTheme.motion.xs else ControlResellTheme.motion.md),
        label = "underlayAnim"
    )

    val baseColor = if (enabled) style.backgroundColor else LocalColorScheme.current.onSurfaceVariant
    // Disabled: the screen color on the secondary grey, so that the text stays readable in both themes.
    val baseTextColor = if (enabled) style.textColor else LocalColorScheme.current.background

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val loadingDescription = stringResource(Res.string.activity_indicator_loading)
        // A state description replaces the selected state in what screen readers say: while loading, it says both.
        val selectionDescription = when (selected) {
            true -> stringResource(Res.string.option_button_selected)
            false -> stringResource(Res.string.option_button_not_selected)
            null -> null
        }
        // Without action nor selection, the bubble is a status label: no role, and touches go to the parent.
        val action = if (selected != null) Modifier.selectable(
            selected = selected,
            enabled = enabled && !loading,
            role = Role.Button,
            indication = null,
            interactionSource = interactionSource,
            onClick = { onClick?.invoke() }
        ) else if (onClick != null) Modifier.clickable(
            enabled = enabled && !loading,
            role = Role.Button,
            indication = null,
            interactionSource = interactionSource,
            onClick = onClick
        ) else Modifier
        // An icon-only bubble takes its name from the label below it, which is then not read a second time.
        val nameFromLabel = text == null && label != null
        Box(
            modifier = bubbleModifier
                .clip(CircleShape)
                .background(baseColor)
                .border(2.dp, style.borderColor, CircleShape)
                .then(action)
                .semantics {
                    if (nameFromLabel) contentDescription = label!!
                    if (loading) {
                        stateDescription = listOfNotNull(selectionDescription, loadingDescription).joinToString(", ")
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Spacing.s8),
                modifier = Modifier.padding(
                    horizontal = style.horizontalPadding + (if (text != null) Spacing.s4 else 0.dp),
                    vertical = style.verticalPadding,
                )
            ) {
                if (loading) {
                    ActivityIndicator(size = style.iconSize, modifier = Modifier.clearAndSetSemantics {})
                } else {
                    (icon ?: style.defaultIcon)?.let {
                        Icon(
                            it,
                            contentDescription = null,
                            tint = baseTextColor,
                            modifier = Modifier.height(style.iconSize)
                        )
                    }
                }

                beforeText?.invoke(baseTextColor)

                if (text != null) Text(
                    text = text,
                    color = baseTextColor,
                    style = style.textStyle,
                    modifier = Modifier.padding(vertical = Spacing.s2),
                )

                afterText?.invoke(baseTextColor)
            }

            // Underlay overlay
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(LocalColorScheme.current.onSurface.copy(alpha = underlayAlpha))
            )
        }

        if (label != null) Text(
            text = label,
            modifier = Modifier
                .padding(top = Spacing.s6)
                .then(if (nameFromLabel) Modifier.clearAndSetSemantics {} else Modifier),
            style = style.textStyle,
            textAlign = TextAlign.Center
        )

        if (iconLabel != null) iconLabel(Modifier.padding(top = Spacing.s6))

        if (badgeCount != null && badgeCount > 0) Box(
            modifier = Modifier
                .offset(x = 12.dp, y = (-12).dp)
                .size(20.dp)
                .clip(CircleShape)
                .background(LocalColorScheme.current.error),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = badgeCount.toString(),
                style = style.textStyle,
                color = Color.White
            )
        }
    }

}
