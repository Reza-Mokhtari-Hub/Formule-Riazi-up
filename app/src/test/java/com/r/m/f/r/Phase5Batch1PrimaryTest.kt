package com.r.m.f.r

import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.DifficultyMode
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.PracticeJsonCodec
import com.r.m.f.r.core.practice.SavedPracticeSession
import com.r.m.f.r.feature.home.GradeFilter
import com.r.m.f.r.feature.home.SectionCatalog
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.learning.EducationalLevel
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

class Phase5Batch1PrimaryTest {

    private val batch1Modules = listOf(
        LearningModuleId.PRIMARY_COUNTING_100,
        LearningModuleId.PRIMARY_ADD_SUB,
        LearningModuleId.PRIMARY_MULT_DIV
    )

    @Test
    fun batch1ModulesMeetCurriculumStructureAndDifficultySplit() {
        batch1Modules.forEach { moduleId ->
            val mod = LearningContentRepository.getModule(moduleId)
            assertEquals(EducationalLevel.PRIMARY, mod.educationalLevel)
            assertTrue(moduleId.isPrimaryKidsModule)
            assertTrue("${moduleId.wireId}: lessons >= 10", mod.lessons.size >= 10)
            assertTrue("${moduleId.wireId}: workedExamples >= 6", mod.workedExamples.size >= 6)
            mod.lessons.forEach { lesson ->
                assertNotNull("${lesson.id} missing visual", lesson.visual)
                assertFalse("${lesson.id} blank gradeLabel", lesson.gradeLabel.isNullOrBlank())
                assertFalse("${lesson.id} blank commonMistake", lesson.commonMistake.isNullOrBlank())
                assertFalse("${lesson.id} blank realLifeUse", lesson.realLifeUse.isNullOrBlank())
                assertTrue("${lesson.id} miniChecks 1..3", lesson.miniChecks.size in 1..3)
                lesson.miniChecks.forEach { mc ->
                    assertEquals(4, mc.options.size)
                    assertEquals(4, mc.options.toSet().size)
                    assertTrue(mc.correctOptionIndex in 0..3)
                }
            }

            val templates = Phase8PracticeTemplates.templatesFor(moduleId)
            assertEquals("${moduleId.wireId} must have 40 templates", 40, templates.size)
            assertEquals(40, templates.map { it.id }.toSet().size)
            assertEquals(16, templates.count { it.difficulty == DifficultyLevel.EASY })
            assertEquals(14, templates.count { it.difficulty == DifficultyLevel.MEDIUM })
            assertEquals(10, templates.count { it.difficulty == DifficultyLevel.HARD })
        }
    }

    @Test
    fun batch1UserTextContainsNoEnglishWords() {
        val tagPattern = Regex("\\{(frac|mixed|pow|sub|sqrt|abs|sys):")
        val multiLatin = Regex("[A-Za-z]{2,}")

        fun checkText(label: String, text: String?) {
            if (text.isNullOrBlank()) return
            val cleaned = tagPattern.replace(text, "{")
            val bad = multiLatin.findAll(cleaned).map { it.value }.toList()
            assertTrue("English token $bad in $label: '$text'", bad.isEmpty())
        }

        batch1Modules.forEach { moduleId ->
            val mod = LearningContentRepository.getModule(moduleId)
            checkText("${moduleId.wireId}.title", mod.title)
            checkText("${moduleId.wireId}.description", mod.description)
            mod.lessons.forEach { l ->
                checkText("${l.id}.title", l.title)
                checkText("${l.id}.explanation", l.explanation)
                checkText("${l.id}.formula", l.formula)
                checkText("${l.id}.commonMistake", l.commonMistake)
                checkText("${l.id}.realLifeUse", l.realLifeUse)
                l.miniChecks.forEach { mc ->
                    checkText("${mc.id}.prompt", mc.prompt)
                    checkText("${mc.id}.explanation", mc.explanation)
                    mc.options.forEach { checkText("${mc.id}.opt", it) }
                }
            }
            mod.workedExamples.forEach { e ->
                checkText("${e.id}.title", e.title)
                checkText("${e.id}.problem", e.problem)
                checkText("${e.id}.finalAnswer", e.finalAnswer)
                e.steps.forEach { checkText("${e.id}.step", it) }
            }
            val rng = Random(77)
            Phase8PracticeTemplates.templatesFor(moduleId).forEach { tpl ->
                val q = tpl.generator(rng)
                checkText("${tpl.id}.prompt", q.prompt)
                checkText("${tpl.id}.expr", q.mathExpression)
                checkText("${tpl.id}.explanation", q.explanation)
                q.options.forEach { checkText("${tpl.id}.opt", it) }
            }
        }
    }

    @Test
    fun all120Batch1TemplatesGenerate200ValidQuestionsAndReportDiversity() {
        val rng = Random(60123)
        val lowDiversity = mutableListOf<String>()

        batch1Modules.forEach { moduleId ->
            Phase8PracticeTemplates.templatesFor(moduleId).forEach { tpl ->
                val fingerprints = HashSet<String>(200)
                repeat(200) { sample ->
                    val q = tpl.generator(rng)
                    assertTrue(
                        "Invalid ${tpl.id}#$sample: prompt='${q.prompt}', opts=${q.options}, idx=${q.correctOptionIndex}",
                        q.isValid()
                    )
                    assertFalse("NaN in ${tpl.id}", q.options.any { it.contains("NaN") })
                    assertFalse("Infinity in ${tpl.id}", q.options.any { it.contains("Infinity") })
                    fingerprints.add(q.semanticFingerprint)
                }
                if (fingerprints.size < 60) {
                    lowDiversity.add("${tpl.id}=${fingerprints.size}/200")
                }
            }
        }
        println("BATCH1_LOW_DIVERSITY_TEMPLATES: ${lowDiversity.joinToString(", ")}")
    }

    @Test
    fun independentArithmeticVerifiesBatch1Templates() {
        val rng = Random(31415)
        val p1 = Phase8PracticeTemplates.templatesFor(LearningModuleId.PRIMARY_COUNTING_100).associateBy { it.id }
        val p2 = Phase8PracticeTemplates.templatesFor(LearningModuleId.PRIMARY_ADD_SUB).associateBy { it.id }
        val p3 = Phase8PracticeTemplates.templatesFor(LearningModuleId.PRIMARY_MULT_DIV).associateBy { it.id }

        // p1_t31: complement to 100
        repeat(200) {
            val q = p1.getValue("p1_t31").generator(rng)
            val m = Regex("(\\d+) \\+ ؟ = 100").find(q.mathExpression!!)!!
            val n = m.groupValues[1].toInt()
            assertEquals((100 - n).toString(), q.options[q.correctOptionIndex])
        }

        // p1_t12: comparison sign
        repeat(200) {
            val q = p1.getValue("p1_t12").generator(rng)
            val m = Regex("(\\d+)\\s+؟\\s+(\\d+)").find(q.mathExpression!!)!!
            val a = m.groupValues[1].toInt()
            val b = m.groupValues[2].toInt()
            val expected = when { a > b -> ">"; a < b -> "<"; else -> "=" }
            assertEquals(expected, q.options[q.correctOptionIndex])
        }

        // p2_t17: add with carry
        repeat(200) {
            val q = p2.getValue("p2_t17").generator(rng)
            val m = Regex("(\\d+) \\+ (\\d+)").find(q.mathExpression!!)!!
            val a = m.groupValues[1].toInt()
            val b = m.groupValues[2].toInt()
            assertEquals((a + b).toString(), q.options[q.correctOptionIndex])
        }

        // p2_t18: sub with borrow
        repeat(200) {
            val q = p2.getValue("p2_t18").generator(rng)
            val m = Regex("(\\d+) − (\\d+)").find(q.mathExpression!!)!!
            val a = m.groupValues[1].toInt()
            val b = m.groupValues[2].toInt()
            assertTrue(a > b)
            assertEquals((a - b).toString(), q.options[q.correctOptionIndex])
        }

        // p2_t33: sub across zero
        repeat(200) {
            val q = p2.getValue("p2_t33").generator(rng)
            val m = Regex("(\\d+) − (\\d+)").find(q.mathExpression!!)!!
            val a = m.groupValues[1].toInt()
            val b = m.groupValues[2].toInt()
            assertEquals((a - b).toString(), q.options[q.correctOptionIndex])
        }

        // p3_t01: basic mult
        repeat(200) {
            val q = p3.getValue("p3_t01").generator(rng)
            val m = Regex("(\\d+) × (\\d+)").find(q.mathExpression!!)!!
            assertEquals((m.groupValues[1].toInt() * m.groupValues[2].toInt()).toString(), q.options[q.correctOptionIndex])
        }

        // p3_t09: exact division
        repeat(200) {
            val q = p3.getValue("p3_t09").generator(rng)
            val m = Regex("(\\d+) ÷ (\\d+)").find(q.mathExpression!!)!!
            val a = m.groupValues[1].toInt()
            val b = m.groupValues[2].toInt()
            assertEquals(0, a % b)
            assertEquals((a / b).toString(), q.options[q.correctOptionIndex])
        }

        // p3_t18: remainder
        repeat(200) {
            val q = p3.getValue("p3_t18").generator(rng)
            val m = Regex("(\\d+) ÷ (\\d+)").find(q.mathExpression!!)!!
            val a = m.groupValues[1].toInt()
            val b = m.groupValues[2].toInt()
            val rem = a % b
            assertTrue(rem in 1 until b)
            assertEquals(rem.toString(), q.options[q.correctOptionIndex])
        }

        // p3_t22: order of operations a + b * c
        repeat(200) {
            val q = p3.getValue("p3_t22").generator(rng)
            val m = Regex("(\\d+) \\+ (\\d+) × (\\d+)").find(q.mathExpression!!)!!
            val ans = m.groupValues[1].toInt() + m.groupValues[2].toInt() * m.groupValues[3].toInt()
            assertEquals(ans.toString(), q.options[q.correctOptionIndex])
        }
    }

    @Test
    fun all6NewVisualSpecsRoundTripThroughPracticeJsonCodec() {
        val visuals: List<VisualSpec> = listOf(
            VisualSpec.ObjectGroupCountSpec(count = 24, groupSize = 10, itemKind = "star", label = "تست"),
            VisualSpec.TenBlocksSpec(hundreds = 1, tens = 3, ones = 7, label = "۱۳۷"),
            VisualSpec.FrogHopLineSpec(start = 2, step = 3, hops = 4, maxVal = 20, label = "پرش"),
            VisualSpec.ColumnArithmeticSpec(top = 58, bottom = 27, operator = "+", showCarryBorrow = true, label = "جمع"),
            VisualSpec.DotArraySpec(rows = 3, cols = 5, highlightGroups = true, label = "آرایه"),
            VisualSpec.EqualSharingSpec(total = 17, groups = 4, label = "تقسیم")
        )
        val questions = visuals.mapIndexed { idx, v ->
            GeneratedQuestion(
                id = "vis_$idx",
                templateId = "tpl_$idx",
                moduleKey = "primary_counting_100",
                skillTag = "vis",
                difficulty = DifficultyLevel.EASY,
                semanticFingerprint = "vis:$idx",
                prompt = "سؤال آزمایشی $idx",
                mathExpression = "1 + 1",
                options = listOf("۲", "۳", "۴", "۵"),
                correctOptionIndex = 0,
                steps = listOf("گام ۱"),
                explanation = "توضیح",
                visual = v
            )
        }
        val session = SavedPracticeSession(
            moduleKey = "primary_counting_100",
            difficultyMode = DifficultyMode.ADAPTIVE,
            activeLevel = DifficultyLevel.EASY,
            questions = questions,
            selectedAnswers = emptyMap(),
            hintsRevealed = emptyMap()
        )
        val decoded = PracticeJsonCodec.decodePracticeSession(PracticeJsonCodec.encodePracticeSession(session))
        assertNotNull(decoded)
        assertEquals(visuals, decoded!!.questions.map { it.visual })
    }

    @Test
    fun batch1SectionsHaveCorrectGradeFiltersAndVersion6Badge() {
        val byId = SectionCatalog.allSections.associateBy { it.id }
        val p1 = byId.getValue(SectionId.LEVEL_29)
        val p2 = byId.getValue(SectionId.LEVEL_30)
        val p3 = byId.getValue(SectionId.LEVEL_31)

        assertEquals(SectionCatalog.CURRENT_RELEASE_VERSION, p1.sinceVersion)
        assertEquals(SectionCatalog.CURRENT_RELEASE_VERSION, p2.sinceVersion)
        assertEquals(SectionCatalog.CURRENT_RELEASE_VERSION, p3.sinceVersion)
        assertTrue(p1.isNewInVersion(SectionCatalog.CURRENT_RELEASE_VERSION))
        assertEquals(setOf(1, 2), p1.grades)
        assertEquals(setOf(1, 2, 3), p2.grades)
        assertEquals(setOf(2, 3, 4, 5), p3.grades)

        assertTrue(GradeFilter.Band1To3.matches(p1.grades, studentGrade = 1))
        assertTrue(GradeFilter.Band1To3.matches(p2.grades, studentGrade = 1))
        assertTrue(GradeFilter.Band1To3.matches(p3.grades, studentGrade = 2))
        assertTrue(GradeFilter.Band4To6.matches(p3.grades, studentGrade = 4))
        assertFalse(GradeFilter.Band7To9.matches(p1.grades, studentGrade = 8))
    }
}
