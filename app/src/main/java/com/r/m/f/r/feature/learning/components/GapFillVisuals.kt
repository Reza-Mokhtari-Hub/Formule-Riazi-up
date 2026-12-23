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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

@Composable
fun PizzaFractionDiagram(
    spec: VisualSpec.PizzaFractionSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val safeSlices = spec.slices.coerceIn(2, 12)
    val safeShaded = spec.shaded.coerceIn(0, safeSlices)
    val primaryColor = MaterialTheme.colorScheme.primary
    val crustColor = MaterialTheme.colorScheme.tertiary
    val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
    val outlineColor = MaterialTheme.colorScheme.outline
    val labelText = spec.label.ifBlank { "$safeShaded از $safeSlices بخش مساوی" }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .semantics {
                contentDescription = NumberFormatter.formatDigits(
                    "تصویر کسر: $safeShaded قسمت از $safeSlices قسمت مساوی",
                    numberStyle
                )
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        if (spec.isBar) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .padding(horizontal = 8.dp)
            ) {
                val barW = size.width
                val barH = size.height * 0.72f
                val top = (size.height - barH) / 2f
                val cellW = barW / safeSlices
                for (i in 0 until safeSlices) {
                    val x = i * cellW
                    val fill = if (i < safeShaded) primaryColor else surfaceVariant
                    drawRect(color = fill, topLeft = Offset(x, top), size = Size(cellW, barH))
                    drawRect(
                        color = outlineColor,
                        topLeft = Offset(x, top),
                        size = Size(cellW, barH),
                        style = Stroke(width = 2.5f)
                    )
                }
            }
        } else {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(148.dp)
            ) {
                val radius = min(size.width, size.height) * 0.41f
                val center = Offset(size.width / 2f, size.height / 2f)
                val sweep = 360f / safeSlices
                // Outer crust ring
                drawCircle(
                    color = crustColor.copy(alpha = 0.35f),
                    radius = radius + 6f,
                    center = center
                )
                for (i in 0 until safeSlices) {
                    val startAngle = -90f + i * sweep
                    val fill = if (i < safeShaded) primaryColor else surfaceVariant
                    drawArc(
                        color = fill,
                        startAngle = startAngle,
                        sweepAngle = sweep,
                        useCenter = true,
                        topLeft = Offset(center.x - radius, center.y - radius),
                        size = Size(radius * 2f, radius * 2f)
                    )
                    drawArc(
                        color = outlineColor,
                        startAngle = startAngle,
                        sweepAngle = sweep,
                        useCenter = true,
                        topLeft = Offset(center.x - radius, center.y - radius),
                        size = Size(radius * 2f, radius * 2f),
                        style = Stroke(width = 2.5f)
                    )
                    if (i < safeShaded) {
                        val midRad = ((startAngle + sweep / 2f) * PI / 180.0)
                        val dotPos = Offset(
                            center.x + (radius * 0.56f) * cos(midRad).toFloat(),
                            center.y + (radius * 0.56f) * sin(midRad).toFloat()
                        )
                        drawCircle(
                            color = Color.White.copy(alpha = 0.65f),
                            radius = (radius * 0.08f).coerceIn(3f, 8f),
                            center = dotPos
                        )
                    }
                }
            }
        }
        Text(
            text = NumberFormatter.formatDigits(labelText, numberStyle),
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun UnitCubeCuboidDiagram(
    spec: VisualSpec.UnitCubeCuboidSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val l = spec.length.coerceIn(1, 6)
    val w = spec.width.coerceIn(1, 5)
    val h = spec.height.coerceIn(1, 5)
    val vol = l * w * h
    val topFace = MaterialTheme.colorScheme.primaryContainer
    val frontFace = MaterialTheme.colorScheme.primary
    val sideFace = MaterialTheme.colorScheme.secondary
    val strokeColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
    val labelText = spec.label.ifBlank { "طول $l × عرض $w × ارتفاع $h = $vol مکعب واحد" }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .semantics {
                contentDescription = NumberFormatter.formatDigits(
                    "مکعب‌مستطیل ساخته‌شده از مکعب‌های واحد: طول $l، عرض $w، ارتفاع $h و حجم $vol واحد مکعبی",
                    numberStyle
                )
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(172.dp)
        ) {
            val isoX = 0.86f
            val isoY = 0.45f
            val rawW = (l + w) * isoX
            val rawH = (l + w) * isoY + h
            val unit = min((size.width * 0.82f) / rawW, (size.height * 0.82f) / rawH)
            val totalW = (l + w) * isoX * unit
            val totalH = ((l + w) * isoY + h) * unit
            val originX = (size.width - totalW) / 2f + w * isoX * unit
            val originY = (size.height - totalH) / 2f + h * unit + l * isoY * unit

            fun project(x: Int, y: Int, z: Int): Offset = Offset(
                x = originX + (x - y) * isoX * unit,
                y = originY - (x + y) * isoY * unit - z * unit
            )

            // Draw back-to-front so nearer cubes properly overlap farther ones.
            for (y in (w - 1) downTo 0) {
                for (x in (l - 1) downTo 0) {
                    for (z in 0 until h) {
                        val p000 = project(x, y, z)
                        val p100 = project(x + 1, y, z)
                        val p010 = project(x, y + 1, z)
                        val p001 = project(x, y, z + 1)
                        val p101 = project(x + 1, y, z + 1)
                        val p011 = project(x, y + 1, z + 1)
                        val p111 = project(x + 1, y + 1, z + 1)

                        // Top face
                        val topPath = Path().apply {
                            moveTo(p001.x, p001.y)
                            lineTo(p101.x, p101.y)
                            lineTo(p111.x, p111.y)
                            lineTo(p011.x, p011.y)
                            close()
                        }
                        drawPath(topPath, color = topFace)
                        drawPath(topPath, color = strokeColor, style = Stroke(width = 1.6f))

                        // Right/front face (x direction)
                        val rightPath = Path().apply {
                            moveTo(p000.x, p000.y)
                            lineTo(p100.x, p100.y)
                            lineTo(p101.x, p101.y)
                            lineTo(p001.x, p001.y)
                            close()
                        }
                        drawPath(rightPath, color = frontFace)
                        drawPath(rightPath, color = strokeColor, style = Stroke(width = 1.6f))

                        // Left/side face (y direction)
                        val leftPath = Path().apply {
                            moveTo(p000.x, p000.y)
                            lineTo(p010.x, p010.y)
                            lineTo(p011.x, p011.y)
                            lineTo(p001.x, p001.y)
                            close()
                        }
                        drawPath(leftPath, color = sideFace)
                        drawPath(leftPath, color = strokeColor, style = Stroke(width = 1.6f))
                    }
                }
            }
            // Ground shadow hint
            drawRoundRect(
                color = Color.Black.copy(alpha = 0.06f),
                topLeft = Offset(size.width * 0.25f, size.height - 8f),
                size = Size(size.width * 0.5f, 5f),
                cornerRadius = CornerRadius(3f, 3f)
            )
        }
        Text(
            text = NumberFormatter.formatDigits(labelText, numberStyle),
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
