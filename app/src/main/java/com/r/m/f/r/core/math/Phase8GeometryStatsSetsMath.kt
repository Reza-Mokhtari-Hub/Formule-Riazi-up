package com.r.m.f.r.core.math

import java.math.BigInteger
import kotlin.math.abs

// -----------------------------------------------------------------------------
// LEVEL_25: Lines, Angles & Triangles
// -----------------------------------------------------------------------------
enum class AngleKind(val labelFa: String) {
    ACUTE("تند (حاده)"),
    RIGHT("راست (قائمه)"),
    OBTUSE("باز (منفرجه)"),
    STRAIGHT("نیم‌صفحه"),
    REFLEX("بازتابی")
}

data class TriangleClassification(
    val angleA: Int,
    val angleB: Int,
    val angleC: Int,
    val isValid: Boolean,
    val byAnglesFa: String,
    val exteriorAtC: Int
)

// -----------------------------------------------------------------------------
// LEVEL_26: Coordinate Plane & Graphs
// -----------------------------------------------------------------------------
enum class QuadrantKind(val labelFa: String) {
    FIRST("ناحیه اول (+ , +)"),
    SECOND("ناحیه دوم (− , +)"),
    THIRD("ناحیه سوم (− , −)"),
    FOURTH("ناحیه چهارم (+ , −)"),
    ORIGIN("مبدأ مختصات (0 , 0)"),
    X_AXIS("روی محور افقی (x)"),
    Y_AXIS("روی محور عمودی (y)")
}

// -----------------------------------------------------------------------------
// LEVEL_27: Statistics & Probability
// -----------------------------------------------------------------------------
data class StatisticsSummary(
    val sortedValues: List<Int>,
    val count: Int,
    val sum: BigInteger,
    val mean: Rational,
    val median: Rational,
    val modes: List<Int>,
    val range: Int,
    val frequencyTable: List<Pair<Int, Int>>
)

// -----------------------------------------------------------------------------
// LEVEL_28: Sets & Number Systems
// -----------------------------------------------------------------------------
enum class NumberSystem(val symbol: String, val labelFa: String, val descriptionFa: String) {
    NATURAL("N", "اعداد طبیعی", "{1, 2, 3, …} — طبق قرارداد کتاب‌های درسی ایران، صفر عضو N نیست."),
    WHOLE("W", "اعداد حسابی", "{0, 1, 2, 3, …} — شامل صفر و اعداد طبیعی."),
    INTEGERS("Z", "اعداد صحیح", "{…, -2, -1, 0, 1, 2, …} — شامل اعداد مثبت، منفی و صفر."),
    RATIONALS("Q", "اعداد گویا", "اعدادی که به‌صورت نسبت دو عدد صحیح (m/n با n ≠ 0) نوشته می‌شوند."),
    IRRATIONALS("I", "اعداد گنگ (اصم)", "اعدادی مانند √2 و π که به‌صورت کسر دو عدد صحیح نوشته نمی‌شوند."),
    REALS("R", "اعداد حقیقی", "اجتماع اعداد گویا و اعداد گنگ (Q ∪ I).")
}

object Phase8GeometryStatsSetsMath {

    fun classifyAngle(degrees: Int): AngleKind = when {
        degrees in 1..89 -> AngleKind.ACUTE
        degrees == 90 -> AngleKind.RIGHT
        degrees in 91..179 -> AngleKind.OBTUSE
        degrees == 180 -> AngleKind.STRAIGHT
        else -> AngleKind.REFLEX
    }

    fun complementOf(degrees: Int): Int? = if (degrees in 1..89) 90 - degrees else null

    fun supplementOf(degrees: Int): Int? = if (degrees in 1..179) 180 - degrees else null

    fun classifyTriangleByAngles(a: Int, b: Int): TriangleClassification {
        val c = 180 - a - b
        if (a <= 0 || b <= 0 || c <= 0) {
            return TriangleClassification(a, b, c, false, "مجموع زوایا نامعتبر است", 0)
        }
        val kind = when {
            a == 90 || b == 90 || c == 90 -> "قائم‌الزاویه"
            a > 90 || b > 90 || c > 90 -> "منفرجه‌الزاویه"
            else -> "حاده‌الزاویه"
        }
        val sideHint = when {
            a == b && b == c -> " (متساوی‌الاضلاع)"
            a == b || b == c || a == c -> " (متساوی‌الساقین)"
            else -> " (مختلف‌الاضلاع)"
        }
        return TriangleClassification(
            angleA = a,
            angleB = b,
            angleC = c,
            isValid = true,
            byAnglesFa = "$kind$sideHint",
            exteriorAtC = a + b
        )
    }

    fun classifyTriangleBySides(a: Int, b: Int, c: Int): String? {
        if (a <= 0 || b <= 0 || c <= 0) return null
        if (a + b <= c || a + c <= b || b + c <= a) return null
        return when {
            a == b && b == c -> "متساوی‌الاضلاع"
            a == b || b == c || a == c -> "متساوی‌الساقین"
            else -> "مختلف‌الاضلاع"
        }
    }

    fun quadrantOf(x: Int, y: Int): QuadrantKind = when {
        x == 0 && y == 0 -> QuadrantKind.ORIGIN
        y == 0 -> QuadrantKind.X_AXIS
        x == 0 -> QuadrantKind.Y_AXIS
        x > 0 && y > 0 -> QuadrantKind.FIRST
        x < 0 && y > 0 -> QuadrantKind.SECOND
        x < 0 && y < 0 -> QuadrantKind.THIRD
        else -> QuadrantKind.FOURTH
    }

    /**
     * Exact rational slope between (x1, y1) and (x2, y2). Returns null for vertical lines (undefined slope).
     */
    fun slopeBetween(x1: Int, y1: Int, x2: Int, y2: Int): Rational? {
        val dx = x2 - x1
        if (dx == 0) return null
        return Rational.of(y2 - y1, dx)
    }

    fun summarizeData(values: List<Int>): StatisticsSummary? {
        if (values.isEmpty()) return null
        val sorted = values.sorted()
        val count = sorted.size
        val sum = sorted.fold(BigInteger.ZERO) { acc, v -> acc + BigInteger.valueOf(v.toLong()) }
        val mean = Rational.of(sum, BigInteger.valueOf(count.toLong()))
        val median = if (count % 2 == 1) {
            Rational.of(sorted[count / 2])
        } else {
            Rational.of(sorted[count / 2 - 1] + sorted[count / 2], 2)
        }
        val freqMap = sorted.groupingBy { it }.eachCount()
        val maxFreq = freqMap.values.maxOrNull() ?: 0
        val modes = if (maxFreq <= 1 && freqMap.size > 1) {
            emptyList()
        } else {
            freqMap.filter { it.value == maxFreq }.keys.sorted()
        }
        val range = sorted.last() - sorted.first()
        val table = freqMap.entries.sortedBy { it.key }.map { it.key to it.value }
        return StatisticsSummary(sorted, count, sum, mean, median, modes, range, table)
    }

    fun parseIntList(raw: String): List<Int>? {
        val normalized = NumberTheoryEngine.normalizeNumericInput(raw)
            .replace('،', ',')
            .replace(';', ',')
        if (normalized.isBlank()) return emptyList()
        val parts = normalized.split(',', ' ').map { it.trim() }.filter { it.isNotEmpty() }
        if (parts.isEmpty() || parts.size > 40) return null
        val parsed = ArrayList<Int>(parts.size)
        for (p in parts) {
            val v = p.toIntOrNull() ?: return null
            if (abs(v) > 10_000) return null
            parsed.add(v)
        }
        return parsed
    }

    fun probability(favorable: Int, total: Int): Rational? {
        if (total <= 0 || favorable < 0 || favorable > total) return null
        return Rational.of(favorable, total)
    }

    fun <T> union(a: Set<T>, b: Set<T>): Set<T> = a + b
    fun <T> intersection(a: Set<T>, b: Set<T>): Set<T> = a.intersect(b)
    fun <T> difference(a: Set<T>, b: Set<T>): Set<T> = a - b
    fun <T> isSubset(sub: Set<T>, sup: Set<T>): Boolean = sup.containsAll(sub)

    /**
     * Classifies a decimal/rational/irrational label into the smallest standard set under Iran's textbook convention:
     * N = {1, 2, 3, ...} (excludes 0), W = {0, 1, 2, ...}.
     */
    fun smallestSetForInteger(value: Int): NumberSystem = when {
        value > 0 -> NumberSystem.NATURAL
        value == 0 -> NumberSystem.WHOLE
        else -> NumberSystem.INTEGERS
    }
}
