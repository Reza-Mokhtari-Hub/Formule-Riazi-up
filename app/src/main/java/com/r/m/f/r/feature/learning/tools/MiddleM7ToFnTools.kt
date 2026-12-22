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
import androidx.compose.runtime.mutableStateOf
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
import com.r.m.f.r.feature.learning.components.DualLineSystemDiagram
import com.r.m.f.r.feature.learning.components.IntervalLineDiagram
import com.r.m.f.r.feature.learning.components.RenderVisualSpec
import kotlin.math.floor
import kotlin.math.sqrt

@Composable
fun MiddleM7AlgebraicFractionsTools() {
    val ns = LocalNumberStyle.current
    var x by remember { mutableIntStateOf(4) }
    var forbidden by remember { mutableIntStateOf(3) }

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: کاوشگر دامنه کسر جبری", "x را تغییر بده تا ببینی در چه عددی مخرج صفر و کسر تعریف‌نشده می‌شود.") {
            MathTypeset(expression = "{frac:{pow:x|2} − ${forbidden * forbidden}|x − $forbidden}")
            Text(NumberFormatter.formatDigits("مقدار x = $x", ns))
            Slider(value = x.toFloat(), onValueChange = { x = it.toInt() }, valueRange = -2f..7f, steps = 8)
            val result = if (x == forbidden) "تعریف‌نشده! (مخرج صفر شد)" else "مقدار کسر = ${x + forbidden}"
            Text(
                NumberFormatter.formatDigits(result, ns),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = if (x == forbidden) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
            )
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { forbidden = (forbidden - 1).coerceAtLeast(1) }, modifier = Modifier.weight(1f)) { Text("کاهش ریشه مخرج") }
                Button(onClick = { forbidden = (forbidden + 1).coerceAtMost(6) }, modifier = Modifier.weight(1f)) { Text("افزایش ریشه مخرج") }
            }
        }
    }
}

@Composable
fun MiddleM8InequalitiesTools() {
    val ns = LocalNumberStyle.current
    var minB by remember { mutableIntStateOf(-2) }
    var maxB by remember { mutableIntStateOf(4) }
    var incMin by remember { mutableStateOf(true) }
    var incMax by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: سازنده بازه روی محور", "دو سر بازه را جابه‌جا کن و باز یا بسته بودن را عوض کن.") {
            val lBr = if (incMin) "[" else "("
            val rBr = if (incMax) "]" else ")"
            IntervalLineDiagram(VisualSpec.IntervalLineSpec(minB, maxB, incMin, incMax, "$lBr$minB , $maxB$rBr"))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { incMin = !incMin }, modifier = Modifier.weight(1f)) { Text(if (incMin) "چپ: بسته" else "چپ: باز") }
                FilledTonalButton(onClick = { incMax = !incMax }, modifier = Modifier.weight(1f)) { Text(if (incMax) "راست: بسته" else "راست: باز") }
            }
            Slider(value = minB.toFloat(), onValueChange = { minB = it.toInt().coerceAtMost(maxB - 1) }, valueRange = -5f..3f, steps = 7)
            Slider(value = maxB.toFloat(), onValueChange = { maxB = it.toInt().coerceAtLeast(minB + 1) }, valueRange = -3f..6f, steps = 8)
            val startI = if (incMin) minB else minB + 1
            val endI = if (incMax) maxB else maxB - 1
            val count = (endI - startI + 1).coerceAtLeast(0)
            Text(NumberFormatter.formatDigits("تعداد اعداد صحیح داخل بازه: $count", ns), style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun MiddleM9SystemsTools() {
    val ns = LocalNumberStyle.current
    var sum by remember { mutableIntStateOf(6) }
    var diff by remember { mutableIntStateOf(2) }
    val xVal = (sum + diff) / 2
    val yVal = (sum - diff) / 2

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: تقاطع دستگاه دوخطی", "مجموع و تفاضل را عوض کن تا محل برخورد دو خط جابه‌جا شود.") {
            MathTypeset(expression = "{sys:x + y = $sum|x − y = $diff}")
            DualLineSystemDiagram(VisualSpec.DualLineSystemSpec(1, 1, sum, 1, -1, diff, xVal, yVal, "برخورد در ($xVal , $yVal)"))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { sum = (sum - 2).coerceAtLeast(2) }, modifier = Modifier.weight(1f)) { Text("جمع − ۲") }
                Button(onClick = { sum = (sum + 2).coerceAtMost(10) }, modifier = Modifier.weight(1f)) { Text("جمع + ۲") }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { diff = (diff - 2).coerceAtLeast(-4) }, modifier = Modifier.weight(1f)) { Text("تفاضل − ۲") }
                Button(onClick = { diff = (diff + 2).coerceAtMost(6) }, modifier = Modifier.weight(1f)) { Text("تفاضل + ۲") }
            }
            Text(NumberFormatter.formatDigits("جواب دستگاه: x = $xVal و y = $yVal", ns), color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
fun MiddleM10RootsTools() {
    val ns = LocalNumberStyle.current
    var n by remember { mutableIntStateOf(24) }
    val low = floor(sqrt(n.toDouble())).toLong()
    val high = if (low * low == n.toLong()) low else low + 1

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: حصر و تقریب رادیکال", "عدد زیر رادیکال را تغییر بده تا جای آن بین دو مربع کامل مشخص شود.") {
            RenderVisualSpec(VisualSpec.SquareRootBracketSpec(n.toLong(), low, high))
            Slider(value = n.toFloat(), onValueChange = { n = it.toInt() }, valueRange = 2f..99f)
            MathTypeset(expression = "{sqrt:$n} ≈ ${String.format("%.2f", sqrt(n.toDouble()))}", color = MaterialTheme.colorScheme.primary)
            Text(NumberFormatter.formatDigits("مربع پایین: ${low * low}  |  مربع بالا: ${high * high}", ns))
        }
    }
}

@Composable
fun MiddleM11RealsTools() {
    val ns = LocalNumberStyle.current
    val items = listOf(
        Triple("√2", false, "۱٫۴۱۴… بی‌نظم و بی‌پایان ⇒ گنگ"),
        Triple("√9", true, "برابر ۳ ⇒ طبیعی، حسابی، صحیح و گویا"),
        Triple("π", false, "نسبت محیط به قطر ⇒ گنگ"),
        Triple("۲۲/۷", true, "کسر با صورت و مخرج صحیح ⇒ گویا"),
        Triple("۰٫۳۳۳…", true, "اعشاری متناوب ⇒ گویا (۱/۳)"),
        Triple("√15", false, "۱۵ مربع کامل نیست ⇒ گنگ")
    )
    var idx by remember { mutableIntStateOf(0) }
    val cur = items[idx]

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: طبقه‌بندی گویا و گنگ", "روی عددها بزن و ببین چرا گویا یا گنگ هستند.") {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                FilledTonalButton(onClick = { idx = (idx - 1 + items.size) % items.size }, modifier = Modifier.weight(1f)) { Text("قبلی") }
                Button(onClick = { idx = (idx + 1) % items.size }, modifier = Modifier.weight(1f)) { Text("بعدی") }
            }
            Text(NumberFormatter.formatDigits("عدد: ${cur.first}", ns), style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.primary)
            Text(if (cur.second) "دسته: عدد گویا (و حقیقی)" else "دسته: عدد گنگ (و حقیقی)", style = MaterialTheme.typography.titleMedium)
            Text(NumberFormatter.formatDigits(cur.third, ns), style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun MiddleM12ProofTools() {
    val cases = listOf(
        Triple("اگر عدد اول است پس فرد است.", "مثال نقض: ۲", "۲ هم اول است و هم زوج!"),
        Triple("مربع هر عدد از خودش بزرگ‌تر است.", "مثال نقض: ۰٫۵ یا ۱", "مربع ۱ برابر ۱ است، بزرگ‌تر نیست."),
        Triple("چهارضلعی با اضلاع مساوی مربع است.", "مثال نقض: لوزی", "لوزی غیرمربع زاویه ۹۰° ندارد.")
    )
    var idx by remember { mutableIntStateOf(0) }
    var show by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: شکار مثال نقض", "ادعا را بخوان و حدس بزن، سپس مثال نقض را آشکار کن.") {
            Text(cases[idx].first, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
            if (show) {
                Text(cases[idx].second, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.titleSmall)
                Text(cases[idx].third, style = MaterialTheme.typography.bodyMedium)
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { show = true }, modifier = Modifier.weight(1f)) { Text("نمایش مثال نقض") }
                FilledTonalButton(onClick = { idx = (idx + 1) % cases.size; show = false }, modifier = Modifier.weight(1f)) { Text("ادعای بعدی") }
            }
        }
    }
}

@Composable
fun MiddleFnFunctionsTools() {
    val ns = LocalNumberStyle.current
    var m by remember { mutableIntStateOf(2) }
    var b by remember { mutableIntStateOf(-1) }
    var x by remember { mutableIntStateOf(3) }

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: ماشین تابع خطی", "شیب و عرض از مبدأ را تنظیم کن و خروجی را روی نمودار ببین.") {
            RenderVisualSpec(VisualSpec.LinearGraphSpec(m, 1, b, listOf(x to (m * x + b)), "f(x) = ${m}x + ($b)"))
            Text(NumberFormatter.formatDigits("شیب (m) = $m", ns))
            Slider(value = m.toFloat(), onValueChange = { m = it.toInt() }, valueRange = -3f..3f, steps = 5)
            Text(NumberFormatter.formatDigits("عرض از مبدأ (b) = $b", ns))
            Slider(value = b.toFloat(), onValueChange = { b = it.toInt() }, valueRange = -3f..3f, steps = 5)
            Text(NumberFormatter.formatDigits("ورودی x = $x", ns))
            Slider(value = x.toFloat(), onValueChange = { x = it.toInt() }, valueRange = -3f..3f, steps = 5)
            Text(
                NumberFormatter.formatDigits("خروجی: f($x) = ${m * x + b}", ns),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
