package com.r.m.f.r.feature.learning.tools

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.components.MathTypeset
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.components.CircleArcAngleDiagram
import com.r.m.f.r.feature.learning.components.SolidShapeDiagram
import com.r.m.f.r.feature.learning.components.VectorArrowDiagram
import kotlin.math.sqrt

@Composable
fun MiddleM1VectorsTools() {
    val ns = LocalNumberStyle.current
    var dx by remember { mutableIntStateOf(3) }
    var dy by remember { mutableIntStateOf(4) }
    val lenSq = dx * dx + dy * dy
    val len = sqrt(lenSq.toDouble())
    val lenStr = if (len == len.toInt().toDouble()) len.toInt().toString() else String.format("%.2f", len)

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: کاوشگر بردار و طول", "مؤلفه‌های بردار را تغییر بده و جهت و طول آن را روی محور ببین.") {
            VectorArrowDiagram(VisualSpec.VectorArrowSpec(dx, dy, 0, 0, "بردار [$dx ; $dy]"))
            Text(NumberFormatter.formatDigits("مؤلفه افقی: $dx", ns), style = MaterialTheme.typography.bodyMedium)
            Slider(value = dx.toFloat(), onValueChange = { dx = it.toInt() }, valueRange = -5f..5f, steps = 9)
            Text(NumberFormatter.formatDigits("مؤلفه عمودی: $dy", ns), style = MaterialTheme.typography.bodyMedium)
            Slider(value = dy.toFloat(), onValueChange = { dy = it.toInt() }, valueRange = -5f..5f, steps = 9)
            MathTypeset(expression = "{sqrt:$lenSq} ≈ $lenStr", color = MaterialTheme.colorScheme.primary)
            Text(
                text = NumberFormatter.formatDigits("قرینه بردار: [${-dx} ; ${-dy}]", ns),
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
            )
        }
    }
}

@Composable
fun MiddleM2CongruenceTools() {
    val ns = LocalNumberStyle.current
    var k by remember { mutableIntStateOf(2) }
    var baseArea by remember { mutableIntStateOf(6) }
    var basePerim by remember { mutableIntStateOf(12) }

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: آزمایشگاه نسبت تشابه", "نسبت تشابه را تغییر بده تا فرق رشد محیط و مساحت را ببینی.") {
            Text(NumberFormatter.formatDigits("نسبت تشابه (k) = $k", ns), style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
            Slider(value = k.toFloat(), onValueChange = { k = it.toInt() }, valueRange = 1f..5f, steps = 3)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { basePerim = (basePerim - 2).coerceAtLeast(6) }, modifier = Modifier.weight(1f)) { Text("− محیط پایه") }
                Button(onClick = { basePerim = (basePerim + 2).coerceAtMost(30) }, modifier = Modifier.weight(1f)) { Text("+ محیط پایه") }
            }
            Text(NumberFormatter.formatDigits("محیط کوچک: $basePerim  ←  محیط بزرگ: ${basePerim * k} (×$k)", ns), style = MaterialTheme.typography.bodyMedium)
            Text(NumberFormatter.formatDigits("مساحت کوچک: $baseArea  ←  مساحت بزرگ: ${baseArea * k * k} (×${k * k})", ns), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun MiddleM3PolygonsTools() {
    val ns = LocalNumberStyle.current
    var sides by remember { mutableIntStateOf(6) }
    val sumInterior = (sides - 2) * 180
    val exterior = 360.0 / sides
    val interior = 180.0 - exterior
    val diagonals = sides * (sides - 3) / 2

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: محاسبه‌گر چندضلعی منتظم", "تعداد اضلاع را انتخاب کن تا زوایا و قطرها نمایش داده شوند.") {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { sides = (sides - 1).coerceAtLeast(3) }, modifier = Modifier.weight(1f)) { Text("− ۱ ضلع") }
                Button(onClick = { sides = (sides + 1).coerceAtMost(12) }, modifier = Modifier.weight(1f)) { Text("+ ۱ ضلع") }
            }
            Text(NumberFormatter.formatDigits("تعداد اضلاع: $sides ضلعی منتظم", ns), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.primary)
            Text(NumberFormatter.formatDigits("مجموع زوایای داخلی: $sumInterior درجه", ns))
            Text(NumberFormatter.formatDigits("هر زاویه داخلی: ${String.format("%.1f", interior)} درجه", ns))
            Text(NumberFormatter.formatDigits("هر زاویه خارجی: ${String.format("%.1f", exterior)} درجه", ns))
            Text(NumberFormatter.formatDigits("تعداد کل قطرها: $diagonals", ns))
        }
    }
}

@Composable
fun MiddleM4CircleTools() {
    val ns = LocalNumberStyle.current
    var central by remember { mutableIntStateOf(100) }
    var radius by remember { mutableIntStateOf(6) }
    val inscribed = central / 2.0
    val arcLen = (central / 360.0) * 2.0 * 3.0 * radius
    val sectorArea = (central / 360.0) * 3.0 * radius * radius

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: زاویه مرکزی، محاطی و قطاع", "زاویه مرکزی و شعاع را تغییر بده (تقریب π ≈ ۳).") {
            CircleArcAngleDiagram(VisualSpec.CircleArcAngleSpec(central, true, "مرکزی $central° | محاطی ${String.format("%.1f", inscribed)}°"))
            Slider(value = central.toFloat(), onValueChange = { central = it.toInt() }, valueRange = 30f..240f)
            Text(NumberFormatter.formatDigits("شعاع: $radius", ns))
            Slider(value = radius.toFloat(), onValueChange = { radius = it.toInt() }, valueRange = 2f..10f, steps = 7)
            Text(NumberFormatter.formatDigits("طول کمان ≈ ${String.format("%.1f", arcLen)}", ns))
            Text(NumberFormatter.formatDigits("مساحت قطاع ≈ ${String.format("%.1f", sectorArea)}", ns), color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun MiddleM5SolidTools() {
    val ns = LocalNumberStyle.current
    var shapeIdx by remember { mutableIntStateOf(0) }
    var r by remember { mutableIntStateOf(3) }
    var h by remember { mutableIntStateOf(6) }
    val names = listOf("استوانه", "مخروط", "کره", "منشور مربع")
    val kinds = listOf("cylinder", "cone", "sphere", "prism")
    val volumeText = when (shapeIdx) {
        0 -> "حجم ≈ ${3 * r * r * h} (π≈۳)"
        1 -> "حجم ≈ ${r * r * h} (یک‌سوم استوانه، π≈۳)"
        2 -> "حجم ≈ ${4 * r * r * r} (π≈۳)"
        else -> "حجم = ${r * r * h}"
    }

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: کاوشگر حجم شکل‌های فضایی", "شکل فضایی را عوض کن و با ابعاد مختلف حجم را ببین.") {
            SolidShapeDiagram(VisualSpec.SolidShapeSpec(kinds[shapeIdx], r, h, r, names[shapeIdx]))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                names.forEachIndexed { i, nm ->
                    if (i == shapeIdx) Button(onClick = { shapeIdx = i }, modifier = Modifier.weight(1f)) { Text(nm, maxLines = 1) }
                    else FilledTonalButton(onClick = { shapeIdx = i }, modifier = Modifier.weight(1f)) { Text(nm, maxLines = 1) }
                }
            }
            Text(NumberFormatter.formatDigits("شعاع/ضلع: $r", ns))
            Slider(value = r.toFloat(), onValueChange = { r = it.toInt() }, valueRange = 1f..8f, steps = 6)
            if (shapeIdx != 2) {
                Text(NumberFormatter.formatDigits("ارتفاع: $h", ns))
                Slider(value = h.toFloat(), onValueChange = { h = it.toInt() }, valueRange = 1f..10f, steps = 8)
            }
            Text(NumberFormatter.formatDigits(volumeText, ns), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun MiddleM6IdentitiesTools() {
    val ns = LocalNumberStyle.current
    var a by remember { mutableIntStateOf(4) }
    var b by remember { mutableIntStateOf(2) }
    val sqSum = (a + b) * (a + b)
    val a2 = a * a
    val b2 = b * b
    val mid = 2 * a * b

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: آزمایشگاه عددی اتحادها", "برای a و b عدد بگذار و ببین چرا جمله وسط ۲ab حیاتی است.") {
            Text(NumberFormatter.formatDigits("a = $a  |  b = $b", ns), style = MaterialTheme.typography.titleMedium)
            Slider(value = a.toFloat(), onValueChange = { a = it.toInt() }, valueRange = 1f..9f, steps = 7)
            Slider(value = b.toFloat(), onValueChange = { b = it.toInt() }, valueRange = 1f..9f, steps = 7)
            MathTypeset(expression = "{pow:($a+$b)|2} = $sqSum")
            MathTypeset(expression = "{pow:$a|2} + 2×$a×$b + {pow:$b|2} = $a2 + $mid + $b2 = $sqSum", color = MaterialTheme.colorScheme.primary)
            MathTypeset(expression = "($a−$b)($a+$b) = $a2 − $b2 = ${a2 - b2}")
        }
    }
}
