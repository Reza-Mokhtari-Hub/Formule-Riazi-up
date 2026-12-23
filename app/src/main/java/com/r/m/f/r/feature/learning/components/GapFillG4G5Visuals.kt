package com.r.m.f.r.feature.learning.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.math.min

@Composable
fun TransformPlaneDiagram(
    spec: VisualSpec.TransformPlaneSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val gridColor = MaterialTheme.colorScheme.outlineVariant
    val axisColor = MaterialTheme.colorScheme.onSurfaceVariant
    val origColor = MaterialTheme.colorScheme.primary
    val imgColor = MaterialTheme.colorScheme.tertiary
    val labelText = spec.label.ifBlank { "(${spec.px}, ${spec.py}) ← (${spec.qx}, ${spec.qy})" }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .semantics {
                contentDescription = NumberFormatter.formatDigits(
                    "صفحه مختصات تبدیل هندسی از نقطه (${spec.px}, ${spec.py}) به (${spec.qx}, ${spec.qy})",
                    numberStyle
                )
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
        ) {
            val range = 6
            val step = min(size.width, size.height) / (range * 2f + 1.5f)
            val cx = size.width / 2f
            val cy = size.height / 2f
            for (i in -range..range) {
                val x = cx + i * step
                val y = cy - i * step
                drawLine(gridColor, Offset(x, cy - range * step), Offset(x, cy + range * step), strokeWidth = 1f)
                drawLine(gridColor, Offset(cx - range * step, y), Offset(cx + range * step, y), strokeWidth = 1f)
            }
            drawLine(axisColor, Offset(cx - range * step, cy), Offset(cx + range * step, cy), strokeWidth = 2.5f)
            drawLine(axisColor, Offset(cx, cy - range * step), Offset(cx, cy + range * step), strokeWidth = 2.5f)

            fun pt(x: Int, y: Int): Offset = Offset(
                cx + x.coerceIn(-range, range) * step,
                cy - y.coerceIn(-range, range) * step
            )
            val p = pt(spec.px, spec.py)
            val q = pt(spec.qx, spec.qy)
            drawLine(imgColor.copy(alpha = 0.65f), p, q, strokeWidth = 3f)
            drawCircle(origColor, radius = 9f, center = p)
            drawCircle(imgColor, radius = 9f, center = q)
            drawCircle(Color.White, radius = 4f, center = q)
        }
        Text(
            text = NumberFormatter.formatDigits(labelText, numberStyle),
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun TreeDiagramView(
    spec: VisualSpec.TreeDiagramSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val a = spec.branchA.coerceIn(1, 5)
    val b = spec.branchB.coerceIn(1, 4)
    val lineColor = MaterialTheme.colorScheme.outline
    val nodeA = MaterialTheme.colorScheme.primary
    val nodeB = MaterialTheme.colorScheme.secondary
    val total = a * b
    val caption = spec.caption.ifBlank { "${spec.labelA}: $a شاخه × ${spec.labelB}: $b شاخه = $total حالت" }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .semantics {
                contentDescription = NumberFormatter.formatDigits(
                    "نمودار درختی با $a شاخه اول و $b شاخه دوم، مجموعاً $total حالت",
                    numberStyle
                )
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(148.dp)
                .padding(horizontal = 8.dp)
        ) {
            val root = Offset(24f, size.height / 2f)
            val midX = size.width * 0.42f
            val endX = size.width - 24f
            var leafIdx = 0
            for (i in 0 until a) {
                val midY = (i + 0.5f) * (size.height / a)
                val mid = Offset(midX, midY)
                drawLine(lineColor, root, mid, strokeWidth = 2.5f)
                drawCircle(nodeA, radius = 8f, center = mid)
                for (j in 0 until b) {
                    val leafY = (leafIdx + 0.5f) * (size.height / total)
                    val leaf = Offset(endX, leafY)
                    drawLine(lineColor, mid, leaf, strokeWidth = 2f)
                    drawCircle(nodeB, radius = 6f, center = leaf)
                    leafIdx++
                }
            }
            drawCircle(nodeA, radius = 10f, center = root)
        }
        Text(
            text = NumberFormatter.formatDigits(caption, numberStyle),
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
