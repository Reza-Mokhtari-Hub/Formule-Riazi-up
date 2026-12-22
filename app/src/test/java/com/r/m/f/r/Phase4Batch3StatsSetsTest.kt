package com.r.m.f.r

import com.r.m.f.r.core.components.MathMarkupParser
import com.r.m.f.r.core.components.MathNode
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.DifficultyMode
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
import kotlin.random.Random

class Phase4Batch3StatsSetsTest {

    private val batch3Modules = listOf(
        LearningModuleId.STATISTICS_PROBABILITY,
        LearningModuleId.SETS_NUMBER_SYSTEMS
    )

    @Test
    fun statsAndSetsMeetBatch3CurriculumAndBalanceRequirements() {
        val tagPattern = Regex("\\{(frac|mixed|pow|sub|sqrt|abs|sys):")
        val multiLatinWord = Regex("[A-Za-z]{2,}")
        val allowedTokens = setOf("AB", "II", "III", "IV")

        batch3Modules.forEach { moduleId ->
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
                    assertEquals("${lesson.id} mc options", 4, mc.options.size)
                    assertEquals("${lesson.id} mc unique options", 4, mc.options.toSet().size)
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
    fun all80Batch3TemplatesProduce200ValidUniqueSamplesAndReportSmallPools() {
        val rng = Random(20260505)
        val tagPattern = Regex("\\{(frac|mixed|pow|sub|sqrt|abs|sys):")
        val multiLatinWord = Regex("[A-Za-z]{2,}")
        val allowedTokens = setOf("AB", "II", "III", "IV")
        val smallPools = mutableListOf<String>()

        batch3Modules.forEach { moduleId ->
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

                    val texts = listOfNotNull(q.prompt, q.mathExpression, q.explanation) + q.options + q.steps
                    texts.forEach { t ->
                        val stripped = tagPattern.replace(t, "{")
                        val bad = multiLatinWord.findAll(stripped).map { it.value }.filterNot { it in allowedTokens }.toList()
                        assertTrue("English word(s) $bad in ${tpl.id}: '$t'", bad.isEmpty())
                    }
                    seen.add(q.semanticFingerprint)
                }
                if (seen.size < 60) {
                    smallPools.add("${tpl.id}:${seen.size}/200")
                }
            }
        }
        if (smallPools.isNotEmpty()) {
            println("BATCH3_SMALL_INPUT_SPACES=" + smallPools.joinToString(","))
        }
    }

    @Test
    fun newBatch3VisualSpecsRoundTripThroughPracticeJsonCodec() {
        val visuals: List<VisualSpec> = listOf(
            VisualSpec.FrequencyTableSpec(listOf(Triple("آبی", 4, 40), Triple("قرمز", 6, 60)), "فراوانی رنگ‌ها"),
            VisualSpec.ProbabilitySpinnerSpec(listOf("سبز" to 2, "زرد" to 3, "آبی" to 1), "چرخنده نمونه"),
            VisualSpec.NumberSystemNestedSpec(highlightValue = "-3", highlightSystem = "Z", label = "دستگاه اعداد"),
            VisualSpec.SetOperationVennSpec(listOf("1"), listOf("2"), listOf("3"), "INTERSECTION", "اشتراک")
        )

        val qs = visuals.mapIndexed { idx, spec ->
            com.r.m.f.r.core.practice.GeneratedQuestion(
                id = "v_$idx",
                templateId = "tv_$idx",
                moduleKey = "batch3_visual_test",
                skillTag = "visual",
                difficulty = DifficultyLevel.EASY,
                semanticFingerprint = "fp:$idx",
                prompt = "تست تصویر $idx",
                mathExpression = null,
                options = listOf("1", "2", "3", "4"),
                correctOptionIndex = 0,
                steps = listOf("گام ۱"),
                explanation = "توضیح",
                visual = spec
            )
        }
        val session = SavedPracticeSession(
            moduleKey = "batch3_visual_test",
            difficultyMode = DifficultyMode.ADAPTIVE,
            activeLevel = DifficultyLevel.EASY,
            questions = qs,
            selectedAnswers = emptyMap(),
            hintsRevealed = emptyMap()
        )
        val json = PracticeJsonCodec.encodePracticeSession(session)
        val decoded = PracticeJsonCodec.decodePracticeSession(json)
        assertNotNull("Failed to decode Batch 3 visuals", decoded)
        assertEquals(visuals, decoded!!.questions.map { it.visual })
    }
}
