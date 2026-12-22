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
import kotlin.math.sqrt
import kotlin.random.Random

class Phase4Batch2GeometryCoordinateTest {

    private val batch2Modules = listOf(
        LearningModuleId.LINES_ANGLES_TRIANGLES,
        LearningModuleId.COORDINATE_GRAPHS
    )

    @Test
    fun linesAnglesAndCoordinateMeetBatch2CurriculumAndBalanceRequirements() {
        val tagPattern = Regex("\\{(frac|mixed|pow|sub|sqrt|abs|sys):")
        val multiLatinWord = Regex("[A-Za-z]{2,}")
        val allowedTokens = setOf("AB", "II", "III", "IV")

        batch2Modules.forEach { moduleId ->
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

                listOfNotNull(lesson.title, lesson.explanation, lesson.formula, lesson.commonMistake, lesson.realLifeUse, lesson.keyPoint).forEach { text ->
                    val stripped = tagPattern.replace(text, "{")
                    val bad = multiLatinWord.findAll(stripped).map { it.value }.filterNot { it in allowedTokens }.toList()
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
    fun all80Batch2TemplatesProduce200ValidUniqueSamplesAndReportSmallPools() {
        val rng = Random(20260404)
        val smallPools = mutableListOf<String>()

        batch2Modules.forEach { moduleId ->
            val templates = Phase8PracticeTemplates.templatesFor(moduleId)
            templates.forEach { tpl ->
                val seen = HashSet<String>()
                repeat(200) { sample ->
                    val q = tpl.generator(rng)
                    assertTrue(
                        "Invalid question ${tpl.id}#$sample: prompt='${q.prompt}', opts=${q.options}, idx=${q.correctOptionIndex}",
                        q.isValid()
                    )
                    assertFalse("NaN found in ${tpl.id}#$sample", q.options.any { it.contains("NaN") } || q.prompt.contains("NaN"))
                    assertFalse("Infinity found in ${tpl.id}#$sample", q.options.any { it.contains("Infinity") })
                    assertFalse("Division by zero found in ${tpl.id}#$sample", q.options.any { it.endsWith("/0") || it.contains("÷ 0") })
                    seen.add(q.semanticFingerprint)
                }
                if (seen.size < 60) {
                    smallPools.add("${tpl.id}:${seen.size}/200")
                }
            }
        }
        if (smallPools.isNotEmpty()) {
            println("BATCH2_SMALL_INPUT_SPACES=" + smallPools.joinToString(","))
        }
    }

    @Test
    fun independentMathEngineVerifiesAll20NewBatch2Templates() {
        val rng = Random(8822)
        val lat = Phase8PracticeTemplates.templatesFor(LearningModuleId.LINES_ANGLES_TRIANGLES).associateBy { it.id }
        val cg = Phase8PracticeTemplates.templatesFor(LearningModuleId.COORDINATE_GRAPHS).associateBy { it.id }

        // lat_31: complement
        repeat(200) {
            val q = lat.getValue("lat_31").generator(rng)
            val a = Regex("(\\d+)° \\+ \\? = 90°").find(q.mathExpression!!)!!.groupValues[1].toInt()
            assertEquals("${90 - a}°", q.options[q.correctOptionIndex])
        }

        // lat_32: supplement
        repeat(200) {
            val q = lat.getValue("lat_32").generator(rng)
            val a = Regex("(\\d+)° \\+ \\? = 180°").find(q.mathExpression!!)!!.groupValues[1].toInt()
            assertEquals("${180 - a}°", q.options[q.correctOptionIndex])
        }

        // lat_33: angle classification
        repeat(200) {
            val q = lat.getValue("lat_33").generator(rng)
            val deg = q.mathExpression!!.removeSuffix("°").toInt()
            val expected = when {
                deg < 90 -> "تند (حاده)"
                deg == 90 -> "راست (قائمه)"
                deg < 180 -> "باز (منفرجه)"
                else -> "نیم‌صفحه"
            }
            assertEquals(expected, q.options[q.correctOptionIndex])
        }

        // lat_34: triangle angle sum
        repeat(200) {
            val q = lat.getValue("lat_34").generator(rng)
            val m = Regex("180° − (\\d+)° − (\\d+)°").find(q.mathExpression!!)!!
            assertEquals("${180 - m.groupValues[1].toInt() - m.groupValues[2].toInt()}°", q.options[q.correctOptionIndex])
        }

        // lat_35: parallel transversal obtuse
        repeat(200) {
            val q = lat.getValue("lat_35").generator(rng)
            val a = Regex("180° − (\\d+)°").find(q.mathExpression!!)!!.groupValues[1].toInt()
            assertEquals("${180 - a}°", q.options[q.correctOptionIndex])
        }

        // lat_36: exterior angle
        repeat(200) {
            val q = lat.getValue("lat_36").generator(rng)
            val m = Regex("(\\d+)° \\+ (\\d+)°").find(q.mathExpression!!)!!
            assertEquals("${m.groupValues[1].toInt() + m.groupValues[2].toInt()}°", q.options[q.correctOptionIndex])
        }

        // lat_37: isosceles apex
        repeat(200) {
            val q = lat.getValue("lat_37").generator(rng)
            val base = Regex("180° − 2 × (\\d+)°").find(q.mathExpression!!)!!.groupValues[1].toInt()
            assertEquals("${180 - 2 * base}°", q.options[q.correctOptionIndex])
        }

        // lat_38: Pythagoras hypotenuse
        repeat(200) {
            val q = lat.getValue("lat_38").generator(rng)
            val m = Regex("\\{pow:(\\d+)\\|2\\} \\+ \\{pow:(\\d+)\\|2\\}").find(q.mathExpression!!)!!
            val a = m.groupValues[1].toLong()
            val b = m.groupValues[2].toLong()
            val c = sqrt((a * a + b * b).toDouble()).toLong()
            assertEquals("$c", q.options[q.correctOptionIndex])
        }

        // lat_39: Pythagoras leg
        repeat(200) {
            val q = lat.getValue("lat_39").generator(rng)
            val m = Regex("\\{pow:(\\d+)\\|2\\} − \\{pow:(\\d+)\\|2\\}").find(q.mathExpression!!)!!
            val c = m.groupValues[1].toLong()
            val a = m.groupValues[2].toLong()
            val b = sqrt((c * c - a * a).toDouble()).toLong()
            assertEquals("$b", q.options[q.correctOptionIndex])
        }

        // lat_40: angle ratio comp/supp
        repeat(200) {
            val q = lat.getValue("lat_40").generator(rng)
            val m = Regex("(\\d+)x \\+ x = (\\d+)°").find(q.mathExpression!!)!!
            val k = m.groupValues[1].toLong()
            val total = m.groupValues[2].toLong()
            val expected = (Rational.of(total, k + 1) * Rational.of(k, 1)).toDisplayString() + "°"
            assertEquals(expected, q.options[q.correctOptionIndex])
        }

        // cg_31: quadrant
        repeat(200) {
            val q = cg.getValue("cg_31").generator(rng)
            val m = Regex("\\((-?\\d+), (-?\\d+)\\)").find(q.mathExpression!!)!!
            val x = m.groupValues[1].toInt()
            val y = m.groupValues[2].toInt()
            val expected = when {
                x > 0 && y > 0 -> "ناحیه اول"
                x < 0 && y > 0 -> "ناحیه دوم"
                x < 0 && y < 0 -> "ناحیه سوم"
                else -> "ناحیه چهارم"
            }
            assertEquals(expected, q.options[q.correctOptionIndex])
        }

        // cg_32: y-intercept
        repeat(200) {
            val q = cg.getValue("cg_32").generator(rng)
            val m = Regex("y = -?\\d+x ([+−]) (\\d+)").find(q.mathExpression!!)!!
            val b = if (m.groupValues[1] == "+") m.groupValues[2].toInt() else -m.groupValues[2].toInt()
            assertEquals("(0, $b)", q.options[q.correctOptionIndex])
        }

        // cg_33: symmetry across y-axis quadrant
        repeat(200) {
            val q = cg.getValue("cg_33").generator(rng)
            val m = Regex("→ \\((-?\\d+), (-?\\d+)\\)").find(q.mathExpression!!)!!
            val sx = m.groupValues[1].toInt()
            val sy = m.groupValues[2].toInt()
            val expected = when {
                sx > 0 && sy > 0 -> "ناحیه اول"
                sx < 0 && sy > 0 -> "ناحیه دوم"
                sx < 0 && sy < 0 -> "ناحیه سوم"
                else -> "ناحیه چهارم"
            }
            assertEquals(expected, q.options[q.correctOptionIndex])
        }

        // cg_34: evaluate linear with negative x
        repeat(200) {
            val q = cg.getValue("cg_34").generator(rng)
            val eqM = Regex("y = (\\d+)x ([+−]) (\\d+)").find(q.prompt)!!
            val k = eqM.groupValues[1].toLong()
            val b = if (eqM.groupValues[2] == "+") eqM.groupValues[3].toLong() else -eqM.groupValues[3].toLong()
            val x = q.mathExpression!!.removePrefix("x = ").toLong()
            assertEquals("${k * x + b}", q.options[q.correctOptionIndex])
        }

        // cg_35: horizontal midpoint
        repeat(200) {
            val q = cg.getValue("cg_35").generator(rng)
            val m = Regex("\\(\\{frac:(-?\\d+) \\+ (-?\\d+)\\|2\\}, (-?\\d+)\\)").find(q.mathExpression!!)!!
            val mx = (m.groupValues[1].toInt() + m.groupValues[2].toInt()) / 2
            val y = m.groupValues[3].toInt()
            assertEquals("($mx, $y)", q.options[q.correctOptionIndex])
        }

        // cg_36: move left/down
        repeat(200) {
            val q = cg.getValue("cg_36").generator(rng)
            val m = Regex("\\((-?\\d+) − (\\d+), (-?\\d+) − (\\d+)\\)").find(q.mathExpression!!)!!
            val nx = m.groupValues[1].toInt() - m.groupValues[2].toInt()
            val ny = m.groupValues[3].toInt() - m.groupValues[4].toInt()
            assertEquals("($nx, $ny)", q.options[q.correctOptionIndex])
        }

        // cg_37: negative slope
        repeat(200) {
            val q = cg.getValue("cg_37").generator(rng)
            val m = Regex("\\{frac:(-?\\d+) − (-?\\d+)\\|(-?\\d+) − (-?\\d+)\\}").find(q.mathExpression!!)!!
            val num = m.groupValues[1].toLong() - m.groupValues[2].toLong()
            val den = m.groupValues[3].toLong() - m.groupValues[4].toLong()
            assertEquals(Rational.of(num, den).toDisplayString(), q.options[q.correctOptionIndex])
        }

        // cg_38: line equation through 2 points
        repeat(200) {
            val q = cg.getValue("cg_38").generator(rng)
            val pts = Regex("\\((-?\\d+), (-?\\d+)\\)").findAll(q.mathExpression!!).toList()
            val x1 = pts[0].groupValues[1].toLong()
            val y1 = pts[0].groupValues[2].toLong()
            val x2 = pts[1].groupValues[1].toLong()
            val y2 = pts[1].groupValues[2].toLong()
            val slope = Rational.of(y2 - y1, x2 - x1)
            val b = Rational.of(y1, 1) - slope * Rational.of(x1, 1)
            val bLong = b.toDisplayString().toLong()
            val bStr = if (bLong >= 0) "+ $bLong" else "− ${-bLong}"
            assertEquals("y = ${slope.toDisplayString()}x $bStr", q.options[q.correctOptionIndex])
        }

        // cg_39: y-intercept from slope and point
        repeat(200) {
            val q = cg.getValue("cg_39").generator(rng)
            val m = Regex("(-?\\d+) = (-?\\d+)\\((-?\\d+)\\) \\+ b").find(q.mathExpression!!)!!
            val y = m.groupValues[1].toLong()
            val k = m.groupValues[2].toLong()
            val x = m.groupValues[3].toLong()
            assertEquals("${y - k * x}", q.options[q.correctOptionIndex])
        }

        // cg_40: full midpoint
        repeat(200) {
            val q = cg.getValue("cg_40").generator(rng)
            val m = Regex("\\(\\{frac:(-?\\d+) \\+ (-?\\d+)\\|2\\}, \\{frac:(-?\\d+) \\+ (-?\\d+)\\|2\\}\\)").find(q.mathExpression!!)!!
            val mx = (m.groupValues[1].toInt() + m.groupValues[2].toInt()) / 2
            val my = (m.groupValues[3].toInt() + m.groupValues[4].toInt()) / 2
            assertEquals("($mx, $my)", q.options[q.correctOptionIndex])
        }
    }

    @Test
    fun practiceJsonCodecRoundTripsAll4NewBatch2VisualSpecs() {
        val visuals = listOf(
            VisualSpec.ParallelTransversalSpec(acuteDegrees = 55, label = "موازی"),
            VisualSpec.TriangleDiagramSpec(angleA = 50, angleB = 60, angleC = 70, showExterior = true, label = "مثلث"),
            VisualSpec.RightTrianglePythagorasSpec(legA = 3, legB = 4, hypLabel = "5", label = "فیثاغورس"),
            VisualSpec.LinearGraphSpec(slopeNum = 2, slopeDen = 1, intercept = -1, highlightPoints = listOf(0 to -1, 2 to 3), label = "خط")
        )
        val qs = visuals.mapIndexed { idx, v ->
            GeneratedQuestion(
                id = "b2q_$idx",
                templateId = "b2t_$idx",
                moduleKey = "coordinate_graphs",
                skillTag = "test",
                difficulty = DifficultyLevel.MEDIUM,
                semanticFingerprint = "b2fp_$idx",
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
            moduleKey = "coordinate_graphs",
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
