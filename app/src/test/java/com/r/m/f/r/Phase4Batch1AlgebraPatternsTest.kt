package com.r.m.f.r

import com.r.m.f.r.core.components.MathMarkupParser
import com.r.m.f.r.core.components.MathNode
import com.r.m.f.r.core.math.Rational
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.DifficultyMode
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.PracticeJsonCodec
import com.r.m.f.r.core.practice.SavedPracticeSession
import com.r.m.f.r.feature.learning.LearningContentRepository
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.practice.Phase8PracticeTemplates
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigInteger
import kotlin.random.Random

class Phase4Batch1AlgebraPatternsTest {

    private val batch1Modules = listOf(
        LearningModuleId.ALGEBRA_EQUATIONS,
        LearningModuleId.PATTERNS_SEQUENCES
    )

    @Test
    fun algebraAndPatternsMeetBatch1CurriculumAndBalanceRequirements() {
        val tagPattern = Regex("\\{(frac|mixed|pow|sub|sqrt|abs|sys):")
        val multiLatinWord = Regex("[A-Za-z]{2,}")

        batch1Modules.forEach { moduleId ->
            val mod = LearningContentRepository.getModule(moduleId)
            assertTrue("${moduleId.wireId}: expected >= 14 lessons, got ${mod.lessons.size}", mod.lessons.size >= 14)
            assertTrue("${moduleId.wireId}: expected >= 8 worked examples, got ${mod.workedExamples.size}", mod.workedExamples.size >= 8)

            mod.lessons.forEach { lesson ->
                assertNotNull("${lesson.id} missing visual", lesson.visual)
                assertTrue("${lesson.id} missing gradeLabel", !lesson.gradeLabel.isNullOrBlank())
                assertTrue("${lesson.id} missing commonMistake", !lesson.commonMistake.isNullOrBlank())
                assertTrue("${lesson.id} missing realLifeUse", !lesson.realLifeUse.isNullOrBlank())
                assertTrue("${lesson.id} miniChecks count must be 1..3", lesson.miniChecks.size in 1..3)

                lesson.miniChecks.forEach { mc ->
                    assertEquals(4, mc.options.size)
                    assertEquals(4, mc.options.toSet().size)
                    assertTrue(mc.correctOptionIndex in 0..3)
                }

                // Check Persian-only (no multi-letter Latin words) in title, explanation, formula, notes
                listOfNotNull(lesson.title, lesson.explanation, lesson.formula, lesson.commonMistake, lesson.realLifeUse, lesson.keyPoint).forEach { text ->
                    val stripped = tagPattern.replace(text, "{")
                    val bad = multiLatinWord.findAll(stripped).map { it.value }.toList()
                    assertTrue("English word(s) $bad in ${lesson.id}: '$text'", bad.isEmpty())
                }

                lesson.formula?.let { f ->
                    val parsed = MathMarkupParser.parse(f)
                    assertTrue("${lesson.id} formula parsed empty: $f", parsed.isNotEmpty())
                    val hasUnclosed = parsed.any {
                        it is MathNode.Text && Regex("\\{(frac|mixed|pow|sub|sqrt|abs|sys):").containsMatchIn(it.value)
                    }
                    assertFalse("${lesson.id} has malformed markup: $f", hasUnclosed)
                }
            }

            mod.keywords.forEach { kw ->
                assertTrue("English keyword '$kw' in ${moduleId.wireId}", multiLatinWord.find(kw) == null)
            }

            val templates = Phase8PracticeTemplates.templatesFor(moduleId)
            assertEquals("${moduleId.wireId} must have exactly 40 templates", 40, templates.size)
            assertEquals(40, templates.map { it.id }.toSet().size)
            assertEquals("${moduleId.wireId} EASY count", 16, templates.count { it.difficulty == DifficultyLevel.EASY })
            assertEquals("${moduleId.wireId} MEDIUM count", 14, templates.count { it.difficulty == DifficultyLevel.MEDIUM })
            assertEquals("${moduleId.wireId} HARD count", 10, templates.count { it.difficulty == DifficultyLevel.HARD })
        }
    }

    @Test
    fun all80AlgebraAndPatternsTemplatesProduce200ValidUniqueSamplesAndReportSmallPools() {
        val rng = Random(20260403)
        val smallPools = mutableListOf<String>()

        batch1Modules.forEach { moduleId ->
            val templates = Phase8PracticeTemplates.templatesFor(moduleId)
            templates.forEach { tpl ->
                val seenFingerprints = HashSet<String>()
                repeat(200) { sample ->
                    val q = tpl.generator(rng)
                    assertTrue(
                        "Invalid question ${tpl.id}#$sample: prompt='${q.prompt}', opts=${q.options}, idx=${q.correctOptionIndex}",
                        q.isValid()
                    )
                    assertFalse("NaN found in ${tpl.id}#$sample", q.options.any { it.contains("NaN") } || q.prompt.contains("NaN"))
                    assertFalse("Infinity found in ${tpl.id}#$sample", q.options.any { it.contains("Infinity") })
                    assertFalse("Division by zero found in ${tpl.id}#$sample", q.options.any { it.endsWith("/0") || it.contains("÷ 0") })
                    seenFingerprints.add(q.semanticFingerprint)
                }
                if (seenFingerprints.size < 60) {
                    smallPools.add("${tpl.id}:${seenFingerprints.size}/200")
                }
            }
        }
        // Print compact diagnostic of any templates with narrow input spaces
        if (smallPools.isNotEmpty()) {
            println("BATCH1_SMALL_INPUT_SPACES=" + smallPools.joinToString(","))
        }
    }

    @Test
    fun independentMathEngineVerifiesAll20NewBatch1Templates() {
        val rng = Random(9911)
        val ae = Phase8PracticeTemplates.templatesFor(LearningModuleId.ALGEBRA_EQUATIONS).associateBy { it.id }
        val ps = Phase8PracticeTemplates.templatesFor(LearningModuleId.PATTERNS_SEQUENCES).associateBy { it.id }

        // ae_31: coefficient of y in ax + by + c
        repeat(200) {
            val q = ae.getValue("ae_31").generator(rng)
            val m = Regex("(\\d+)x \\+ (\\d+)y \\+ (\\d+)").find(q.mathExpression!!)!!
            assertEquals(m.groupValues[2], q.options[q.correctOptionIndex])
        }

        // ae_32: ax - bx = (a-b)x
        repeat(200) {
            val q = ae.getValue("ae_32").generator(rng)
            val m = Regex("(\\d+)x − (\\d+)x").find(q.mathExpression!!)!!
            val expected = "${m.groupValues[1].toLong() - m.groupValues[2].toLong()}x"
            assertEquals(expected, q.options[q.correctOptionIndex])
        }

        // ae_33: k*x
        repeat(200) {
            val q = ae.getValue("ae_33").generator(rng)
            val x = Regex("x = (\\d+)").find(q.prompt)!!.groupValues[1].toLong()
            val k = Regex("(\\d+)x").find(q.mathExpression!!)!!.groupValues[1].toLong()
            assertEquals("${k * x}", q.options[q.correctOptionIndex])
        }

        // ae_34: ax + by + cx + dy
        repeat(200) {
            val q = ae.getValue("ae_34").generator(rng)
            val m = Regex("(\\d+)x \\+ (\\d+)y \\+ (\\d+)x \\+ (\\d+)y").find(q.mathExpression!!)!!
            val xr = m.groupValues[1].toInt() + m.groupValues[3].toInt()
            val yr = m.groupValues[2].toInt() + m.groupValues[4].toInt()
            assertEquals("${xr}x + ${yr}y", q.options[q.correctOptionIndex])
        }

        // ae_35: k(ax - b)
        repeat(200) {
            val q = ae.getValue("ae_35").generator(rng)
            val m = Regex("(\\d+)\\((\\d+)x − (\\d+)\\)").find(q.mathExpression!!)!!
            val k = m.groupValues[1].toInt()
            val a = m.groupValues[2].toInt()
            val b = m.groupValues[3].toInt()
            assertEquals("${k * a}x − ${k * b}", q.options[q.correctOptionIndex])
        }

        // ae_36: x/d + b = rhs -> x = (rhs - b) * d
        repeat(200) {
            val q = ae.getValue("ae_36").generator(rng)
            val m = Regex("\\{frac:x\\|(\\d+)\\} \\+ (\\d+) = (\\d+)").find(q.mathExpression!!)!!
            val d = m.groupValues[1].toLong()
            val b = m.groupValues[2].toLong()
            val rhs = m.groupValues[3].toLong()
            val ans = Rational.of(rhs - b, 1) * Rational.of(d, 1)
            assertEquals(ans.toDisplayString(), q.options[q.correctOptionIndex])
        }

        // ae_37: ax - k(x - b) = (a-k)x + k*b
        repeat(200) {
            val q = ae.getValue("ae_37").generator(rng)
            val m = Regex("(\\d+)x − (\\d+)\\(x − (\\d+)\\)").find(q.mathExpression!!)!!
            val a = m.groupValues[1].toInt()
            val k = m.groupValues[2].toInt()
            val b = m.groupValues[3].toInt()
            val coeff = a - k
            val constV = k * b
            val expected = "${if (coeff == 1) "" else coeff.toString()}x + $constV"
            assertEquals(expected, q.options[q.correctOptionIndex])
        }

        // ae_38: ax - b = cx (+ / -) d using exact Rational
        repeat(200) {
            val q = ae.getValue("ae_38").generator(rng)
            val sides = q.mathExpression!!.split(" = ")
            val leftM = Regex("(\\d+)x − (\\d+)").find(sides[0])!!
            val a = leftM.groupValues[1].toLong()
            val b = -leftM.groupValues[2].toLong()
            val rightStr = sides[1]
            val c: Long
            val d: Long
            if (rightStr.contains(" + ")) {
                val rm = Regex("(\\d*)x \\+ (\\d+)").find(rightStr)!!
                c = if (rm.groupValues[1].isEmpty()) 1L else rm.groupValues[1].toLong()
                d = rm.groupValues[2].toLong()
            } else if (rightStr.contains(" − ") || rightStr.contains(" - ")) {
                val rm = Regex("(\\d*)x [−-] (\\d+)").find(rightStr)!!
                c = if (rm.groupValues[1].isEmpty()) 1L else rm.groupValues[1].toLong()
                d = -rm.groupValues[2].toLong()
            } else {
                val rm = Regex("(\\d*)x").find(rightStr)!!
                c = if (rm.groupValues[1].isEmpty()) 1L else rm.groupValues[1].toLong()
                d = 0L
            }
            val expected = Rational.of(d - b, a - c)
            assertEquals(expected.toDisplayString(), q.options[q.correctOptionIndex])
        }

        // ae_39: x + (x + diff) = total
        repeat(200) {
            val q = ae.getValue("ae_39").generator(rng)
            val m = Regex("x \\+ \\(x \\+ (\\d+)\\) = (\\d+)").find(q.mathExpression!!)!!
            val diff = m.groupValues[1].toLong()
            val total = m.groupValues[2].toLong()
            assertEquals(Rational.of(total - diff, 2).toDisplayString(), q.options[q.correctOptionIndex])
        }

        // ae_40: classify linear equation solutions
        repeat(200) {
            val q = ae.getValue("ae_40").generator(rng)
            val m = Regex("(\\d+)x \\+ (\\d+) = (\\d+)x \\+ (\\d+)").find(q.mathExpression!!)!!
            val a = m.groupValues[1].toInt()
            val b = m.groupValues[2].toInt()
            val c = m.groupValues[3].toInt()
            val d = m.groupValues[4].toInt()
            val expected = when {
                a != c -> "دقیقاً یک جواب دارد"
                b == d -> "بی‌نهایت جواب دارد"
                else -> "هیچ جوابی ندارد"
            }
            assertEquals(expected, q.options[q.correctOptionIndex])
        }

        // ps_31: figural L (+2 each step)
        repeat(200) {
            val q = ps.getValue("ps_31").generator(rng)
            val nums = q.mathExpression!!.removeSuffix(", ?").split(", ").map { it.toLong() }
            assertEquals("${nums.last() + 2}", q.options[q.correctOptionIndex])
        }

        // ps_32: decreasing arithmetic
        repeat(200) {
            val q = ps.getValue("ps_32").generator(rng)
            val nums = q.mathExpression!!.removeSuffix(", ?").split(", ").map { it.toLong() }
            val step = nums[1] - nums[0]
            assertEquals("${nums.last() + step}", q.options[q.correctOptionIndex])
        }

        // ps_33: skip count missing middle term
        repeat(200) {
            val q = ps.getValue("ps_33").generator(rng)
            val parts = q.mathExpression!!.split(", ")
            val first = parts[0].toLong()
            val second = parts[1].toLong()
            val expected = second + (second - first)
            assertEquals("$expected", q.options[q.correctOptionIndex])
        }

        // ps_34: rule table 5th term
        repeat(200) {
            val q = ps.getValue("ps_34").generator(rng)
            val nums = q.mathExpression!!.split(" | ").map { it.substringAfter("→").toLong() }
            val d = nums[1] - nums[0]
            assertEquals("${nums[3] + d}", q.options[q.correctOptionIndex])
        }

        // ps_35: seating word problem
        repeat(200) {
            val q = ps.getValue("ps_35").generator(rng)
            val m = Regex("(\\d+) \\+ \\((\\d+) × (\\d+)\\)").find(q.mathExpression!!)!!
            val expected = BigInteger.valueOf(m.groupValues[1].toLong()) +
                BigInteger.valueOf(m.groupValues[2].toLong()) * BigInteger.valueOf(m.groupValues[3].toLong())
            assertEquals(expected.toString(), q.options[q.correctOptionIndex])
        }

        // ps_36: constant difference
        repeat(200) {
            val q = ps.getValue("ps_36").generator(rng)
            val nums = q.mathExpression!!.split(", ").map { it.toLong() }
            assertEquals("+${nums[1] - nums[0]}", q.options[q.correctOptionIndex])
        }

        // ps_37: find wrong term in geometric sequence
        repeat(200) {
            val q = ps.getValue("ps_37").generator(rng)
            val ratio = Regex("×(\\d+)").find(q.prompt)!!.groupValues[1].toLong()
            val nums = q.mathExpression!!.split(", ").map { it.toLong() }
            val expected = listOf(nums[0], nums[0] * ratio, nums[0] * ratio * ratio, nums[0] * ratio * ratio * ratio)
            val wrong = nums.zip(expected).first { it.first != it.second }.first
            assertEquals("$wrong", q.options[q.correctOptionIndex])
        }

        // ps_38: nth term decreasing
        repeat(200) {
            val q = ps.getValue("ps_38").generator(rng)
            val n = Regex("جملهٔ (\\d+)ام").find(q.prompt)!!.groupValues[1].toLong()
            val nums = q.mathExpression!!.removeSuffix(", …").split(", ").map { it.toLong() }
            val d = nums[1] - nums[0]
            assertEquals("${nums[0] + (n - 1) * d}", q.options[q.correctOptionIndex])
        }

        // ps_39: match formula d*n - c
        repeat(200) {
            val q = ps.getValue("ps_39").generator(rng)
            val nums = q.mathExpression!!.removeSuffix(", …").split(", ").map { it.toLong() }
            val d = nums[1] - nums[0]
            val c = d - nums[0]
            assertEquals("${d}n − $c", q.options[q.correctOptionIndex])
        }

        // ps_40: second difference +2
        repeat(200) {
            val q = ps.getValue("ps_40").generator(rng)
            val nums = q.mathExpression!!.removeSuffix(", ?").split(", ").map { it.toLong() }
            val lastDiff = nums[4] - nums[3]
            assertEquals("${nums[4] + lastDiff + 2}", q.options[q.correctOptionIndex])
        }
    }

    @Test
    fun practiceJsonCodecRoundTripsAll4NewBatch1VisualSpecs() {
        val visuals = listOf(
            VisualSpec.AlgebraTilesSpec(xCount = 3, unitCount = 4, negXCount = 1, negUnitCount = 2, label = "کاشی"),
            VisualSpec.EquationStepsSpec(
                steps = listOf("2x + 3 = 11" to "اولیه", "2x = 8" to "تفریق 3", "x = 4" to "تقسیم بر 2"),
                label = "نردبان حل"
            ),
            VisualSpec.FiguralPatternSpec(stageCounts = listOf(1, 3, 5, 7), shapeKind = "L", label = "الگوی L"),
            VisualSpec.SequenceDifferenceSpec(
                terms = listOf(2, 5, 8, 11),
                differences = listOf(3, 3, 3),
                isGeometric = false,
                label = "اختلاف ثابت"
            )
        )
        val qs = visuals.mapIndexed { idx, v ->
            GeneratedQuestion(
                id = "b1q_$idx",
                templateId = "b1t_$idx",
                moduleKey = "algebra_equations",
                skillTag = "test",
                difficulty = DifficultyLevel.EASY,
                semanticFingerprint = "b1fp_$idx",
                prompt = "سؤال آزمایشی $idx",
                mathExpression = null,
                options = listOf("1", "2", "3", "4"),
                correctOptionIndex = 0,
                steps = listOf("گام ۱"),
                explanation = "توضیح",
                visual = v
            )
        }
        val session = SavedPracticeSession(
            moduleKey = "algebra_equations",
            difficultyMode = DifficultyMode.ADAPTIVE,
            activeLevel = DifficultyLevel.MEDIUM,
            questions = qs,
            selectedAnswers = emptyMap(),
            hintsRevealed = emptyMap()
        )
        val encoded = PracticeJsonCodec.encodePracticeSession(session)
        val decoded = PracticeJsonCodec.decodePracticeSession(encoded)
        assertNotNull(decoded)
        assertEquals(visuals, decoded!!.questions.map { it.visual })
    }
}
