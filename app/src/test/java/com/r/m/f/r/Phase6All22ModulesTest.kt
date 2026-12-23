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

class Phase6All22ModulesTest {

    private val all22Modules = listOf(
        LearningModuleId.PRIMARY_CLOCK_TIME_CALENDAR,
        LearningModuleId.PRIMARY_MONEY_SHOPPING,
        LearningModuleId.PRIMARY_SHAPES_SYMMETRY,
        LearningModuleId.PRIMARY_MEASUREMENT_UNITS,
        LearningModuleId.PRIMARY_PERIMETER_AREA_VOLUME,
        LearningModuleId.PRIMARY_ROUNDING_ESTIMATION,
        LearningModuleId.PRIMARY_CHARTS_DATA,
        LearningModuleId.PRIMARY_PATTERNS,
        LearningModuleId.PRIMARY_PROBLEM_SOLVING,
        LearningModuleId.MIDDLE_VECTORS,
        LearningModuleId.MIDDLE_CONGRUENCE_SIMILARITY,
        LearningModuleId.MIDDLE_POLYGONS_ANGLES,
        LearningModuleId.MIDDLE_CIRCLE_ANGLES,
        LearningModuleId.MIDDLE_SOLID_VOLUME_SURFACE,
        LearningModuleId.MIDDLE_ALGEBRA_IDENTITIES,
        LearningModuleId.MIDDLE_ALGEBRAIC_FRACTIONS,
        LearningModuleId.MIDDLE_INEQUALITIES_INTERVALS,
        LearningModuleId.MIDDLE_LINEAR_SYSTEMS,
        LearningModuleId.MIDDLE_ROOTS_RATIONAL_POWERS,
        LearningModuleId.MIDDLE_IRRATIONAL_REALS,
        LearningModuleId.MIDDLE_GEOMETRIC_PROOF,
        LearningModuleId.MIDDLE_FUNCTIONS_GRAPHS
    )

    @Test
    fun all22ModulesMeetStructureDifficultySplitAndLevelFlags() {
        assertEquals(22, all22Modules.size)
        all22Modules.forEach { moduleId ->
            val mod = LearningContentRepository.getModule(moduleId)
            assertTrue("${moduleId.wireId} must be marked isPhase6V6Module", moduleId.isPhase6V6Module)
            if (moduleId.name.startsWith("PRIMARY_")) {
                assertEquals(EducationalLevel.PRIMARY, mod.educationalLevel)
                assertTrue("${moduleId.wireId} must be isPrimaryKidsModule", moduleId.isPrimaryKidsModule)
            } else {
                assertEquals(EducationalLevel.LOWER_SECONDARY, mod.educationalLevel)
                assertFalse("${moduleId.wireId} must not be isPrimaryKidsModule", moduleId.isPrimaryKidsModule)
            }

            assertTrue("${moduleId.wireId}: lessons >= 10 (got ${mod.lessons.size})", mod.lessons.size >= 10)
            assertTrue("${moduleId.wireId}: workedExamples >= 6 (got ${mod.workedExamples.size})", mod.workedExamples.size >= 6)

            mod.lessons.forEach { lesson ->
                assertNotNull("${lesson.id} missing visual", lesson.visual)
                assertFalse("${lesson.id} blank gradeLabel", lesson.gradeLabel.isNullOrBlank())
                assertFalse("${lesson.id} blank commonMistake", lesson.commonMistake.isNullOrBlank())
                assertFalse("${lesson.id} blank realLifeUse", lesson.realLifeUse.isNullOrBlank())
                assertTrue("${lesson.id} miniChecks 1..3", lesson.miniChecks.size in 1..3)
                lesson.miniChecks.forEach { mc ->
                    assertEquals("${mc.id} options size", 4, mc.options.size)
                    assertEquals("${mc.id} distinct options", 4, mc.options.toSet().size)
                    assertTrue("${mc.id} valid index", mc.correctOptionIndex in 0..3)
                }
            }

            val templates = Phase8PracticeTemplates.templatesFor(moduleId)
            assertEquals("${moduleId.wireId} must have 40 templates", 40, templates.size)
            assertEquals("${moduleId.wireId} duplicate template ids", 40, templates.map { it.id }.toSet().size)
            assertEquals("${moduleId.wireId} EASY count", 16, templates.count { it.difficulty == DifficultyLevel.EASY })
            assertEquals("${moduleId.wireId} MEDIUM count", 14, templates.count { it.difficulty == DifficultyLevel.MEDIUM })
            assertEquals("${moduleId.wireId} HARD count", 10, templates.count { it.difficulty == DifficultyLevel.HARD })
        }
    }

    @Test
    fun all22ModulesContainNoMultiLetterLatinTokens() {
        val tagPattern = Regex("\\{(frac|mixed|pow|sub|sqrt|abs|sys):")
        val multiLatin = Regex("[A-Za-z]{2,}")
        val violations = mutableListOf<String>()

        fun checkText(label: String, text: String?) {
            if (text.isNullOrBlank()) return
            val cleaned = tagPattern.replace(text, "{")
            val bad = multiLatin.findAll(cleaned).map { it.value }.toList()
            if (bad.isNotEmpty()) {
                violations.add("$label -> $bad in '$text'")
            }
        }

        all22Modules.forEach { moduleId ->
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
            val rng = Random(2026)
            Phase8PracticeTemplates.templatesFor(moduleId).forEach { tpl ->
                val q = tpl.generator(rng)
                checkText("${tpl.id}.prompt", q.prompt)
                checkText("${tpl.id}.expr", q.mathExpression)
                checkText("${tpl.id}.explanation", q.explanation)
                q.options.forEach { checkText("${tpl.id}.opt", it) }
            }
        }
        assertTrue(
            "Found ${violations.size} multi-letter Latin tokens:\n${violations.joinToString("\n")}",
            violations.isEmpty()
        )
    }

    @Test
    fun all880TemplatesGenerate200ValidQuestionsWithoutNaNOrDuplicates() {
        val rng = Random(98765)
        val failures = mutableListOf<String>()

        all22Modules.forEach { moduleId ->
            Phase8PracticeTemplates.templatesFor(moduleId).forEach { tpl ->
                repeat(200) { sample ->
                    try {
                        val q = tpl.generator(rng)
                        if (!q.isValid()) {
                            failures.add("${tpl.id}#$sample invalid: opts=${q.options}, idx=${q.correctOptionIndex}, prompt='${q.prompt}'")
                            return@repeat
                        }
                        if (q.options.any { it.contains("NaN") || it.contains("Infinity") }) {
                            failures.add("${tpl.id}#$sample NaN/Infinity: ${q.options}")
                            return@repeat
                        }
                    } catch (e: Exception) {
                        failures.add("${tpl.id}#$sample threw ${e::class.simpleName}: ${e.message}")
                        return@repeat
                    }
                }
            }
        }
        assertTrue("Template failures (${failures.size}):\n${failures.take(40).joinToString("\n")}", failures.isEmpty())
    }

    @Test
    fun independentArithmeticChecksOnRepresentativeTemplates() {
        val rng = Random(4242)
        val m1 = Phase8PracticeTemplates.templatesFor(LearningModuleId.MIDDLE_VECTORS).associateBy { it.id }
        val m9 = Phase8PracticeTemplates.templatesFor(LearningModuleId.MIDDLE_LINEAR_SYSTEMS).associateBy { it.id }
        val m12 = Phase8PracticeTemplates.templatesFor(LearningModuleId.MIDDLE_GEOMETRIC_PROOF).associateBy { it.id }
        val fn = Phase8PracticeTemplates.templatesFor(LearningModuleId.MIDDLE_FUNCTIONS_GRAPHS).associateBy { it.id }

        // m12_t02: supplementary angles sum to 180
        repeat(100) {
            val q = m12.getValue("m12_t02").generator(rng)
            val a = Regex("یکی (\\d+) درجه").find(q.prompt)!!.groupValues[1].toInt()
            assertEquals((180 - a).toString(), q.options[q.correctOptionIndex])
        }

        // m12_t11: exterior angle = sum of two non-adjacent interior angles
        repeat(100) {
            val q = m12.getValue("m12_t11").generator(rng)
            val m = Regex("مثلث (\\d+) و (\\d+)").find(q.prompt)!!
            val expected = m.groupValues[1].toInt() + m.groupValues[2].toInt()
            assertEquals(expected.toString(), q.options[q.correctOptionIndex])
        }

        // fn_t01: linear function evaluation f(x) = a*x + b
        repeat(100) {
            val q = fn.getValue("fn_t01").generator(rng)
            val m = Regex("f\\(x\\)=(\\d+)x\\+(\\d+) باشد، مقدار f\\((\\d+)\\)").find(q.prompt)!!
            val ans = m.groupValues[1].toInt() * m.groupValues[3].toInt() + m.groupValues[2].toInt()
            assertEquals(ans.toString(), q.options[q.correctOptionIndex])
        }

        // m9_t01: sum and difference system x = (s + d) / 2
        repeat(100) {
            val q = m9.getValue("m9_t01").generator(rng)
            val m = Regex("x\\+y=(\\d+) و x−y=(\\d+)").find(q.prompt)!!
            val s = m.groupValues[1].toInt()
            val d = m.groupValues[2].toInt()
            assertEquals(((s + d) / 2).toString(), q.options[q.correctOptionIndex])
        }

        // m1_t01: sanity check vector template generates cleanly
        repeat(50) {
            assertTrue(m1.getValue("m1_t01").generator(rng).isValid())
        }
    }

    @Test
    fun all10NewVisualSpecsRoundTripThroughPracticeJsonCodec() {
        val visuals: List<VisualSpec> = listOf(
            VisualSpec.AnalogClockSpec(hour = 3, minute = 45, label = "ساعت"),
            VisualSpec.CoinBagSpec(amounts = listOf(1000, 1000, 500, 500, 500), label = "کیسه"),
            VisualSpec.ShapeSymmetrySpec(shapeKind = "square", symmetryLines = 4, label = "مربع"),
            VisualSpec.RulerMeasureSpec(valueCm = 7.5, maxCm = 12, label = "خط‌کش"),
            VisualSpec.RectangleGridAreaSpec(width = 5, height = 3, showPerimeter = true, label = "مساحت"),
            VisualSpec.VectorArrowSpec(dx = 2, dy = 3, startX = -1, startY = 1, label = "بردار"),
            VisualSpec.CircleArcAngleSpec(centralDegrees = 80, showInscribed = true, label = "دایره"),
            VisualSpec.IntervalLineSpec(minBound = -2, maxBound = 4, includeMin = true, includeMax = false, label = "بازه"),
            VisualSpec.SolidShapeSpec(solidKind = "cylinder", dimA = 3, dimB = 5, dimC = 0, label = "استوانه"),
            VisualSpec.DualLineSystemSpec(a1 = 1, b1 = 1, c1 = 5, a2 = 1, b2 = -1, c2 = 1, intersectX = 3, intersectY = 2)
        )
        val questions = visuals.mapIndexed { idx, v ->
            GeneratedQuestion(
                id = "p6vis_$idx",
                templateId = "p6tpl_$idx",
                moduleKey = "middle_vectors",
                skillTag = "vis",
                difficulty = DifficultyLevel.EASY,
                semanticFingerprint = "p6vis:$idx",
                prompt = "سؤال $idx",
                mathExpression = "2 + 2",
                options = listOf("۴", "۳", "۲", "۵"),
                correctOptionIndex = 0,
                steps = listOf("گام ۱"),
                explanation = "توضیح",
                visual = v
            )
        }
        val session = SavedPracticeSession(
            moduleKey = "middle_vectors",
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
    fun all22NewSectionsHaveV6BadgeAndMatchingGradeFilters() {
        val byId = SectionCatalog.allSections.associateBy { it.id }
        val newIds = SectionId.entries.filter { it.ordinal in SectionId.LEVEL_32.ordinal..SectionId.LEVEL_53.ordinal }
        assertEquals(22, newIds.size)
        newIds.forEach { id ->
            val section = byId.getValue(id)
            assertEquals(SectionCatalog.CURRENT_RELEASE_VERSION, section.sinceVersion)
            assertTrue(section.isNewInVersion(SectionCatalog.CURRENT_RELEASE_VERSION))
            assertTrue(section.grades.all { it in 1..9 })
        }
        assertTrue(GradeFilter.Band1To3.matches(byId.getValue(SectionId.LEVEL_32).grades, studentGrade = 2))
        assertTrue(GradeFilter.Band4To6.matches(byId.getValue(SectionId.LEVEL_36).grades, studentGrade = 5))
        assertTrue(GradeFilter.Band7To9.matches(byId.getValue(SectionId.LEVEL_41).grades, studentGrade = 7))
        assertTrue(GradeFilter.Band7To9.matches(byId.getValue(SectionId.LEVEL_53).grades, studentGrade = 9))
        assertFalse(GradeFilter.Band1To3.matches(byId.getValue(SectionId.LEVEL_53).grades, studentGrade = 1))
    }
}
