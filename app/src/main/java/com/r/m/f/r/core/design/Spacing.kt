package com.r.m.f.r.core.design

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

object Spacing {
    val xxs: Dp = 4.dp
    val xs: Dp = 8.dp
    val sm: Dp = 12.dp
    val md: Dp = 16.dp
    val lg: Dp = 20.dp
    val xl: Dp = 24.dp
    val xxl: Dp = 32.dp

    val minTouchTarget: Dp = 48.dp
    val categoryCardMinHeight: Dp = 136.dp
    val maxContentWidth: Dp = 960.dp
}

/**
 * Keeps a clean 2-column grid on standard phones and scales columns cleanly on tablets/landscape.
 */
fun adaptiveGridColumns(availableWidth: Dp): Int = when {
    availableWidth >= 840.dp -> 4
    availableWidth >= 560.dp -> 3
    else -> 2
}
