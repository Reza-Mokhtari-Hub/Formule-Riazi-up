package com.r.m.f.r.feature.games

import kotlin.math.abs
import kotlin.random.Random

enum class GameDifficulty(val labelFa: String) {
    EASY("آسان"),
    MEDIUM("متوسط"),
    HARD("سخت")
}

// -----------------------------------------------------------------------------
// 1) Fast Times-Table Game
// -----------------------------------------------------------------------------
data class TimesQuestion(val a: Int, val b: Int, val choices: List<Int>) {
    val answer: Int get() = a * b
}

object TimesTableGameEngine {
    fun nextQuestion(
        tables: Set<Int>,
        difficulty: GameDifficulty,
        random: Random = Random.Default
    ): TimesQuestion {
        val pool = tables.ifEmpty { (2..9).toSet() }.toList()
        val a = pool[random.nextInt(pool.size)]
        val maxB = when (difficulty) {
            GameDifficulty.EASY -> 6
            GameDifficulty.MEDIUM -> 10
            GameDifficulty.HARD -> 12
        }
        val b = random.nextInt(2, maxB + 1)
        val ans = a * b
        val opts = linkedSetOf(ans)
        val candidates = listOf(ans + a, ans - a, ans + b, ans - b, ans + 2, ans - 2, ans + 1, ans + 3)
            .filter { it > 0 && it != ans }
            .shuffled(random)
        for (c in candidates) {
            if (opts.size >= 4) break
            opts.add(c)
        }
        while (opts.size < 4) opts.add(ans + opts.size * 2)
        return TimesQuestion(a, b, opts.toList().shuffled(random))
    }

    fun pointsDelta(isCorrect: Boolean, difficulty: GameDifficulty, relaxed: Boolean): Int {
        if (isCorrect) return when (difficulty) {
            GameDifficulty.EASY -> 5
            GameDifficulty.MEDIUM -> 8
            GameDifficulty.HARD -> 12
        }
        // Child safety: NO negative scoring in easy or relaxed mode.
        return if (relaxed || difficulty == GameDifficulty.EASY) 0 else -1
    }
}

// -----------------------------------------------------------------------------
// 2) Fraction - Decimal - Percent Memory Match
// -----------------------------------------------------------------------------
data class MemoryCard(
    val id: Int,
    val pairId: Int,
    val label: String,
    val isFormula: Boolean = false
)

object MemoryMatchEngine {
    private val bank = listOf(
        Triple("{frac:1|2}", "0٫5", "50٪"),
        Triple("{frac:1|4}", "0٫25", "25٪"),
        Triple("{frac:3|4}", "0٫75", "75٪"),
        Triple("{frac:1|5}", "0٫2", "20٪"),
        Triple("{frac:2|5}", "0٫4", "40٪"),
        Triple("{frac:3|5}", "0٫6", "60٪"),
        Triple("{frac:4|5}", "0٫8", "80٪"),
        Triple("{frac:1|10}", "0٫1", "10٪"),
        Triple("{frac:3|10}", "0٫3", "30٪"),
        Triple("{frac:7|10}", "0٫7", "70٪")
    )

    fun createDeck(difficulty: GameDifficulty, random: Random = Random.Default): List<MemoryCard> {
        val pairsCount = when (difficulty) {
            GameDifficulty.EASY -> 4
            GameDifficulty.MEDIUM -> 6
            GameDifficulty.HARD -> 8
        }
        val chosen = bank.shuffled(random).take(pairsCount)
        val cards = mutableListOf<MemoryCard>()
        chosen.forEachIndexed { idx, (frac, dec, pct) ->
            val usePct = (idx % 2 == 1)
            cards.add(MemoryCard(id = idx * 2, pairId = idx, label = frac, isFormula = true))
            cards.add(MemoryCard(id = idx * 2 + 1, pairId = idx, label = if (usePct) pct else dec, isFormula = false))
        }
        return cards.shuffled(random)
    }
}

// -----------------------------------------------------------------------------
// 3) Number Puzzle (build target using digits and +, -, ×)
// -----------------------------------------------------------------------------
data class NumberPuzzle(
    val target: Int,
    val numbers: List<Int>,
    val hint: String
)

object NumberPuzzleEngine {
    fun generate(difficulty: GameDifficulty, random: Random = Random.Default): NumberPuzzle {
        val a = random.nextInt(2, if (difficulty == GameDifficulty.EASY) 6 else 10)
        val b = random.nextInt(2, if (difficulty == GameDifficulty.EASY) 6 else 10)
        val c = random.nextInt(1, if (difficulty == GameDifficulty.HARD) 9 else 6)
        return when (difficulty) {
            GameDifficulty.EASY -> {
                val target = a + b + c
                NumberPuzzle(target, listOf(a, b, c).shuffled(random), "هر سه عدد را با هم جمع کن.")
            }
            GameDifficulty.MEDIUM -> {
                val target = a * b + c
                NumberPuzzle(target, listOf(a, b, c).shuffled(random), "اول ضرب ($a×$b) و سپس جمع با $c.")
            }
            GameDifficulty.HARD -> {
                val d = random.nextInt(1, 5)
                val target = a * b + c - d
                NumberPuzzle(target, listOf(a, b, c, d).shuffled(random), "از ضرب و جمع و تفریق استفاده کن.")
            }
        }
    }

    fun evaluatePair(left: Int, op: String, right: Int): Int? = when (op) {
        "+" -> left + right
        "−", "-" -> left - right
        "×", "*" -> left * right
        else -> null
    }
}

// -----------------------------------------------------------------------------
// 4) Coordinate Shooter (hit target point (x, y) on grid)
// -----------------------------------------------------------------------------
data class CoordTarget(val x: Int, val y: Int)

object CoordinateShooterEngine {
    fun nextTarget(difficulty: GameDifficulty, random: Random = Random.Default): CoordTarget =
        when (difficulty) {
            GameDifficulty.EASY -> CoordTarget(random.nextInt(0, 5), random.nextInt(0, 5))
            GameDifficulty.MEDIUM -> CoordTarget(random.nextInt(-3, 4), random.nextInt(-3, 4))
            GameDifficulty.HARD -> CoordTarget(random.nextInt(-4, 5), random.nextInt(-4, 5))
        }

    fun isHit(target: CoordTarget, shotX: Int, shotY: Int): Boolean =
        target.x == shotX && target.y == shotY

    fun distance(target: CoordTarget, shotX: Int, shotY: Int): Int =
        abs(target.x - shotX) + abs(target.y - shotY)
}

// -----------------------------------------------------------------------------
// 5) Pattern Riddle
// -----------------------------------------------------------------------------
data class PatternRiddle(
    val terms: List<Int>,
    val answer: Int,
    val choices: List<Int>,
    val explanation: String
)

object PatternRiddleEngine {
    fun nextRiddle(difficulty: GameDifficulty, random: Random = Random.Default): PatternRiddle {
        val kind = when (difficulty) {
            GameDifficulty.EASY -> 0
            GameDifficulty.MEDIUM -> random.nextInt(0, 2)
            GameDifficulty.HARD -> random.nextInt(0, 3)
        }
        val (terms, ans, expl) = when (kind) {
            0 -> {
                val start = random.nextInt(1, 15)
                val step = random.nextInt(2, if (difficulty == GameDifficulty.EASY) 6 else 11)
                Triple(listOf(start, start + step, start + 2 * step, start + 3 * step), start + 4 * step, "هر جمله $step واحد بیشتر از قبلی است.")
            }
            1 -> {
                val start = random.nextInt(1, 5)
                val ratio = listOf(2, 3).random(random)
                val t = listOf(start, start * ratio, start * ratio * ratio, start * ratio * ratio * ratio)
                Triple(t, start * ratio * ratio * ratio * ratio, "هر جمله در $ratio ضرب می‌شود.")
            }
            else -> {
                val offset = random.nextInt(1, 5)
                val t = (1..4).map { it * it + offset }
                Triple(t, 25 + offset, "الگوی مربع اعداد طبیعی به اضافهٔ $offset.")
            }
        }
        val opts = linkedSetOf(ans)
        for (delta in listOf(1, -1, 2, -2, 3, 4, -3, 5).shuffled(random)) {
            if (opts.size >= 4) break
            val v = ans + delta
            if (v > 0) opts.add(v)
        }
        while (opts.size < 4) opts.add(ans + opts.size * 2)
        return PatternRiddle(terms, ans, opts.toList().shuffled(random), expl)
    }
}
