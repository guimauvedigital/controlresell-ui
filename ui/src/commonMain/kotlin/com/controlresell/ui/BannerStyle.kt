package com.controlresell.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.adamglin.PhosphorIcons
import com.adamglin.phosphoricons.Regular
import com.adamglin.phosphoricons.regular.CheckCircle
import com.adamglin.phosphoricons.regular.Info
import com.adamglin.phosphoricons.regular.Warning
import com.adamglin.phosphoricons.regular.WarningCircle

@Immutable
data class BannerStyle(
    val color: Color = Color.Unspecified,
    val icon: ImageVector? = null,
    val iconSize: Dp = 24.dp,
)

val WarningBannerStyle
    @Composable get() = BannerStyle(
        color = LocalColorScheme.current.warning,
        icon = PhosphorIcons.Regular.WarningCircle,
    )

val ErrorBannerStyle
    @Composable get() = BannerStyle(
        color = LocalColorScheme.current.error,
        icon = PhosphorIcons.Regular.Warning,
    )

/**
 * Success banners use the brand green ([ControlResellColorScheme.primaryContent]), as in 0.4.0, rather than the
 * [ControlResellColorScheme.success] green of status chips.
 */
val SuccessBannerStyle
    @Composable get() = BannerStyle(
        color = LocalColorScheme.current.primaryContent,
        icon = PhosphorIcons.Regular.CheckCircle,
    )

val InfoBannerStyle
    @Composable get() = BannerStyle(
        color = LocalColorScheme.current.info,
        icon = PhosphorIcons.Regular.Info,
    )
