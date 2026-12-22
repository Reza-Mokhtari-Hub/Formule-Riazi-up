package com.r.m.f.r.feature.learning.tools

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.components.AnalogClockDiagram
import com.r.m.f.r.feature.learning.components.CoinBagDiagram
import com.r.m.f.r.feature.learning.components.ShapeSymmetryDiagram

@Composable
internal fun Phase6ToolCard(
    title: String,
    subtitle: String,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            content()
        }
    }
}

@Composable
fun PrimaryP4ClockTools() {
    val ns = LocalNumberStyle.current
    var hour by remember { mutableIntStateOf(3) }
    var minute by remember { mutableIntStateOf(15) }
    var addMin by remember { mutableIntStateOf(45) }

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: ساعت عقربه‌ای تعاملی", "ساعت و دقیقه را تغییر بده و زمان ۲۴ساعته را هم ببین.") {
            AnalogClockDiagram(VisualSpec.AnalogClockSpec(hour, minute))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { hour = if (hour <= 1) 12 else hour - 1 }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("− ۱ ساعت") }
                Button(onClick = { hour = if (hour >= 12) 1 else hour + 1 }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("+ ۱ ساعت") }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = {
                    val m = minute - 15
                    if (m < 0) { minute = 45; hour = if (hour <= 1) 12 else hour - 1 } else minute = m
                }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("− ۱۵ دقیقه") }
                Button(onClick = {
                    val m = minute + 15
                    if (m >= 60) { minute = m - 60; hour = if (hour >= 12) 1 else hour + 1 } else minute = m
                }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("+ ۱۵ دقیقه") }
            }
            val pmH = if (hour == 12) 12 else hour + 12
            Text(
                NumberFormatter.formatDigits("بعدازظهر: $pmH:${minute.toString().padStart(2, '0')}", ns),
                fontWeight = FontWeight.Bold
            )
        }
        Phase6ToolCard("ابزار ۲: محاسبه زمان گذشته", "به ساعت فعلی دقیقه اضافه کن و ساعت جدید را ببین.") {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(15, 30, 45, 90).forEach { d ->
                    if (addMin == d) Button(onClick = { addMin = d }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text(NumberFormatter.formatInt(d, ns)) }
                    else OutlinedButton(onClick = { addMin = d }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text(NumberFormatter.formatInt(d, ns)) }
                }
            }
            val tot = (hour % 12) * 60 + minute + addMin
            val endH = ((tot / 60) % 12).let { if (it == 0) 12 else it }
            val endM = tot % 60
            Text(
                NumberFormatter.formatDigits("$addMin دقیقه بعد: $endH:${endM.toString().padStart(2, '0')}", ns),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun PrimaryP5MoneyTools() {
    val ns = LocalNumberStyle.current
    val bag = remember { mutableStateListOf(50, 20) }
    var target by remember { mutableIntStateOf(100) }
    val total = bag.sum()

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: کیف پول تعاملی", "سکه و اسکناس اضافه کن تا دقیقاً به مبلغ هدف برسی.") {
            CoinBagDiagram(VisualSpec.CoinBagSpec(bag.toList(), "هدف: $target تومان | موجودی: $total تومان"))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(5, 10, 20, 50).forEach { v ->
                    Button(onClick = { if (bag.size < 12) bag.add(v) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) {
                        Text("+${NumberFormatter.formatInt(v, ns)}")
                    }
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { bag.clear() }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("خالی کردن") }
                FilledTonalButton(onClick = { target = listOf(65, 85, 100, 120, 145).random() }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("هدف جدید") }
            }
            val msg = when {
                total == target -> "آفرین! دقیقاً برابر مبلغ هدف شد."
                total < target -> "هنوز ${target - total} تومان کم است — دوباره تلاش کن."
                else -> "باقیماندهٔ پول = ${total - target} تومان."
            }
            Text(NumberFormatter.formatDigits(msg, ns), fontWeight = FontWeight.Bold)
        }
        Phase6ToolCard("ابزار ۲: ماشین‌حساب خرید و بقیه پول", "قیمت را تغییر بده و بقیه پول از ۲۰۰ تومان را ببین.") {
            var price by remember { mutableIntStateOf(75) }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilledTonalButton(onClick = { price = (price - 15).coerceAtLeast(15) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("−۱۵") }
                Button(onClick = { price = (price + 15).coerceAtMost(195) }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text("+۱۵") }
            }
            Text(
                NumberFormatter.formatDigits("پرداخت: ۲۰۰ | قیمت: $price | بقیه: ${200 - price} تومان", ns),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
        }
    }
}

@Composable
fun PrimaryP6ShapesTools() {
    val ns = LocalNumberStyle.current
    var kind by remember { mutableStateOf("square") }
    val (label, lines, sides) = when (kind) {
        "triangle" -> Triple("مثلث متساوی‌الساقین", 1, 3)
        "rectangle" -> Triple("مستطیل", 2, 4)
        "circle" -> Triple("دایره", 4, 0)
        else -> Triple("مربع", 4, 4)
    }

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Phase6ToolCard("ابزار ۱: کشف محور تقارن", "یک شکل انتخاب کن تا محورهای تقارنش رسم شوند.") {
            ShapeSymmetryDiagram(VisualSpec.ShapeSymmetrySpec(kind, lines, label))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("square" to "مربع", "rectangle" to "مستطیل").forEach { (k, t) ->
                    if (kind == k) Button(onClick = { kind = k }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text(t) }
                    else OutlinedButton(onClick = { kind = k }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text(t) }
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("triangle" to "مثلث", "circle" to "دایره").forEach { (k, t) ->
                    if (kind == k) Button(onClick = { kind = k }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text(t) }
                    else OutlinedButton(onClick = { kind = k }, modifier = Modifier.weight(1f).heightIn(min = 56.dp)) { Text(t) }
                }
            }
            Text(NumberFormatter.formatDigits("تعداد ضلع‌ها: $sides", ns), fontWeight = FontWeight.Bold)
        }
    }
}
