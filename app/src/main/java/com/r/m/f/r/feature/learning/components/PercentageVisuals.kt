package com.r.m.f.r.feature.learning.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.design.Spacing
import kotlin.math.roundToInt

@Composable
fun PercentageGridDiagram(
    percent: Float,
    label: String? = null,
    modifier: Modifier = Modifier
) {
    val clamped = percent.coerceIn(0f, 100f)
    val filledCells = clamped.roundToInt().coerceIn(0, 100)
    val filledColor = MaterialTheme.colorScheme.primary
    val emptyColor = MaterialTheme.colorScheme.surfaceContainerHigh

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = label ?: "شبکه ۱۰۰ تایی درصد",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                MathExpressionText(
                    expression = "${clamped.roundToInt()}%",
                    color = filledColor,
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                )
            }

            // Progress bar companion
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(emptyColor)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth((clamped / 100f).coerceIn(0f, 1f))
                        .height(10.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(filledColor)
                )
            }

            // 10×10 shaded square grid
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Canvas(
                    modifier = Modifier
                        .widthIn(max = 220.dp)
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .padding(top = 4.dp)
                ) {
                    val count = 10
                    val gap = 2.5.dp.toPx()
                    val cellW = (size.width - gap * (count - 1)) / count
                    val cellH = (size.height - gap * (count - 1)) / count
                    val radius = CornerRadius(3.dp.toPx(), 3.dp.toPx())
                    for (idx in 0 until 100) {
                        val row = idx / count
                        val col = idx % count
                        val x = col * (cellW + gap)
                        val y = row * (cellH + gap)
                        drawRoundRect(
                            color = if (idx < filledCells) filledColor else emptyColor,
                            topLeft = Offset(x, y),
                            size = Size(cellW, cellH),
                            cornerRadius = radius
                        )
                    }
                }
            }
        }
    }
}
