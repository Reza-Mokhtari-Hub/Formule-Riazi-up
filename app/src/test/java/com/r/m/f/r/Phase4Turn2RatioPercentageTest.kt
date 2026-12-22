package com.r.m.f.r

import com.r.m.f.r.core.components.MathMarkupParser
import com.r.m.f.r.core.components.MathNode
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
import java.math.BigDecimal
import java.math.RoundingMode
import kotlin.random.Random

class Phase4Turn2RatioPercentageTest {

    @Test
    fun ratioAndPercentageMeetTurn2ContentBalanceAndMetadataRequirements() {
        listOf(LearningModuleId.RATIO, LearningModuleId.PERCENTAGE).forEach { moduleId ->
            val mod = LearningContentRepository.getModule(moduleId)
            assertTrue("${moduleId.wireId}: expected >= 14 lessons, got ${mod.lessons.size}", mod.lessons.size >= 14)
            assertTrue("${moduleId.wireId}: expected >= 8 worked examples, got ${mod.workedExamples.size}", mod.workedExamples.size >= 8)

            mod.lessons.forEach { lesson ->
                assertNotNull("${lesson.id} missing visual", lesson.visual)
                assertTrue("${lesson.id} missing gradeLabel", !lesson.gradeLabel.isNullOrBlank())
                assertTrue("${lesson.id} missing commonMistake", !lesson.commonMistake.isNullOrBlank())
                assertTrue("${lesson.id} missing realLifeUse", !lesson.realLifeUse.isNullOrBlank())
                assertTrue("${lesson.id} missing miniChecks", lesson.miniChecks.size in 1..3)
                lesson.miniChecks.forEach { mc ->
                    assertEquals(4, mc.options.size)
                    assertEquals(4, mc.options.toSet().size)
                    assertTrue(mc.correctOptionIndex in 0..3)
                }
                lesson.formula?.let { f ->
                    val parsed = MathMarkupParser.parse(f)
                    assertTrue("${lesson.id} formula parsed empty: $f", parsed.isNotEmpty())
                    val hasUnclosed = parsed.any { it is MathNode.Text && it.value.contains("{frac:") }
                    assertFalse("${lesson.id} has malformed markup: $f", hasUnclosed)
                }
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
    fun all80RatioAndPercentageTemplatesProduce200ValidUniqueSamplesEach() {
        val rng = Random(20260402)
        listOf(LearningModuleId.RATIO, LearningModuleId.PERCENTAGE).forEach { moduleId ->
            val templates = Phase8PracticeTemplates.templatesFor(moduleId)
            templates.forEach { tpl ->
                repeat(200) { sample ->
                    val q = tpl.generator(rng)
                    assertTrue(
                        "Invalid question ${tpl.id}#$sample: prompt='${q.prompt}', opts=${q.options}, idx=${q.correctOptionIndex}",
                        q.isValid()
                    )
                    assertFalse("NaN found in ${tpl.id}#$sample", q.options.any { it.contains("NaN") } || q.prompt.contains("NaN"))
                    assertFalse("Infinity found in ${tpl.id}#$sample", q.options.any { it.contains("Infinity") })
                    assertFalse("Division by zero found in ${tpl.id}#$sample", q.options.any { it.endsWith("/0") })
                }
            }
        }
    }

    @Test
    fun independentMathCheckVerifiesNewRatioAndPercentageTemplates() {
        val rng = Random(7744)
        val rat = Phase8PracticeTemplates.templatesFor(LearningModuleId.RATIO).associateBy { it.id }
        val pct = Phase8PracticeTemplates.templatesFor(LearningModuleId.PERCENTAGE).associateBy { it.id }

        // rat_t34: map scale cm * perCm = realM
        repeat(200) {
            val q = rat.getValue("rat_t34").generator(rng)
            val (cm, perCm) = q.mathExpression!!.split(" × ").map { it.toLong() }
            assertEquals("${cm * perCm}", q.options[q.correctOptionIndex])
        }

        // rat_t35: distance = speed * hours
        repeat(200) {
            val q = rat.getValue("rat_t35").generator(rng)
            val (spd, h) = q.mathExpression!!.split(" × ").map { it.toLong() }
            assertEquals("${spd * h}", q.options[q.correctOptionIndex])
        }

        // rat_t36: inverse proportion w1 * d1 = w2 * x
        repeat(200) {
            val q = rat.getValue("rat_t36").generator(rng)
            val m = Regex("(\\d+) × (\\d+) = (\\d+) × x").find(q.mathExpression!!)!!
            val w1 = m.groupValues[1].toLong()
            val d1 = m.groupValues[2].toLong()
            val w2 = m.groupValues[3].toLong()
            assertEquals("${(w1 * d1) / w2}", q.options[q.correctOptionIndex])
        }

        // rat_t37: inverse speed * time
        repeat(200) {
            val q = rat.getValue("rat_t37").generator(rng)
            val m = Regex("(\\d+) × (\\d+) = (\\d+) × t").find(q.mathExpression!!)!!
            val v1 = m.groupValues[1].toLong()
            val t1 = m.groupValues[2].toLong()
            val v2 = m.groupValues[3].toLong()
            assertEquals("${(v1 * t1) / v2}", q.options[q.correctOptionIndex])
        }

        // pct_t31: 50% shortcut
        repeat(200) {
            val q = pct.getValue("pct_t31").generator(rng)
            val n = q.mathExpression!!.substringAfter("× ").toLong()
            assertEquals("${n / 2}", q.options[q.correctOptionIndex])
        }

        // pct_t32: pie chart degree = p * 360 / 100
        repeat(200) {
            val q = pct.getValue("pct_t32").generator(rng)
            val p = q.mathExpression!!.substringBefore("%").toInt()
            val expected = "${(p * 360) / 100}°"
            assertEquals(expected, q.options[q.correctOptionIndex])
        }

        // pct_t33: profit selling price
        repeat(200) {
            val q = pct.getValue("pct_t33").generator(rng)
            val m = Regex("(\\d+) \\+ \\((\\d+)% × \\1\\)").find(q.mathExpression!!)!!
            val cost = m.groupValues[1].toLong()
            val p = m.groupValues[2].toLong()
            assertEquals("${cost + (cost * p) / 100}", q.options[q.correctOptionIndex])
        }

        // pct_t34: pie degree to percent
        repeat(200) {
            val q = pct.getValue("pct_t34").generator(rng)
            val deg = Regex("\\{frac:(\\d+)\\|360\\}").find(q.mathExpression!!)!!.groupValues[1].toInt()
            assertEquals("${(deg * 100) / 360}%", q.options[q.correctOptionIndex])
        }

        // pct_t35: decrease rate
        repeat(200) {
            val q = pct.getValue("pct_t35").generator(rng)
            val m = Regex("\\{frac:(\\d+) − (\\d+)\\|\\1\\}").find(q.mathExpression!!)!!
            val oldV = m.groupValues[1].toLong()
            val newV = m.groupValues[2].toLong()
            assertEquals("${((oldV - newV) * 100) / oldV}%", q.options[q.correctOptionIndex])
        }

        // pct_t36: successive discounts
        repeat(200) {
            val q = pct.getValue("pct_t36").generator(rng)
            val m = Regex("(\\d+) × (\\d+)% × (\\d+)%").find(q.mathExpression!!)!!
            val base = BigDecimal(m.groupValues[1])
            val f1 = BigDecimal(m.groupValues[2]).divide(BigDecimal("100"))
            val f2 = BigDecimal(m.groupValues[3]).divide(BigDecimal("100"))
            val expected = base.multiply(f1).multiply(f2).setScale(0, RoundingMode.HALF_UP).toPlainString()
            assertEquals(expected, q.options[q.correctOptionIndex])
        }

        // pct_t37: symmetric +P% then -P%
        repeat(200) {
            val q = pct.getValue("pct_t37").generator(rng)
            val p = Regex("\\+(\\d+)%").find(q.mathExpression!!)!!.groupValues[1].toInt()
            assertEquals("${(p * p) / 100}٪ کاهش", q.options[q.correctOptionIndex])
        }

        // pct_t38: discount then tax
        repeat(200) {
            val q = pct.getValue("pct_t38").generator(rng)
            val m = Regex("(\\d+) → −(\\d+)% → \\+(\\d+)%").find(q.mathExpression!!)!!
            val base = BigDecimal(m.groupValues[1])
            val d = BigDecimal(100 - m.groupValues[2].toInt()).divide(BigDecimal("100"))
            val t = BigDecimal(100 + m.groupValues[3].toInt()).divide(BigDecimal("100"))
            val expected = base.multiply(d).multiply(t).setScale(0, RoundingMode.HALF_UP).toPlainString()
            assertEquals(expected, q.options[q.correctOptionIndex])
        }

        // pct_t39: find original before increase
        repeat(200) {
            val q = pct.getValue("pct_t39").generator(rng)
            val m = Regex("x × (\\d+)% = (\\d+)").find(q.mathExpression!!)!!
            val pctFactor = m.groupValues[1].toLong()
            val newVal = m.groupValues[2].toLong()
            assertEquals("${(newVal * 100) / pctFactor}", q.options[q.correctOptionIndex])
        }
    }

    @Test
    fun practiceJsonCodecRoundTripsNewTurn2VisualSpecs() {
        val visuals = listOf(
            VisualSpec.InverseProportionBarSpec(3, 8, 6, 4, "تست"),
            VisualSpec.ScaleMapDiagramSpec(4, 200, 50, "مقیاس"),
            VisualSpec.PercentPieChartSpec(listOf("الف" to 40, "ب" to 60), "دایره‌ای"),
            VisualSpec.PercentChangeBarSpec(80, 100, "تغییر")
        )
        val qs = visuals.mapIndexed { idx, v ->
            GeneratedQuestion(
                id = "q_$idx",
                templateId = "t_$idx",
                moduleKey = "ratio",
                skillTag = "test",
                difficulty = DifficultyLevel.EASY,
                semanticFingerprint = "fp_$idx",
                prompt = "سؤال $idx",
                mathExpression = null,
                options = listOf("1", "2", "3", "4"),
                correctOptionIndex = 0,
                steps = listOf("گام ۱"),
                explanation = "توضیح",
                visual = v
            )
        }
        val session = SavedPracticeSession(
            moduleKey = "ratio",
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
