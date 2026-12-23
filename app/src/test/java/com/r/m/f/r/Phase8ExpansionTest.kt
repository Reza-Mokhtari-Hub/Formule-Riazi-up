package com.r.m.f.r

import com.r.m.f.r.core.math.AngleKind
import com.r.m.f.r.core.math.NumberSystem
import com.r.m.f.r.core.math.Phase8AlgebraAndNumbersMath
import com.r.m.f.r.core.math.Phase8GeometryStatsSetsMath
import com.r.m.f.r.core.math.QuadrantKind
import com.r.m.f.r.core.math.Rational
import com.r.m.f.r.core.math.SequenceKind
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.InMemoryPracticeHistoryBackend
import com.r.m.f.r.core.practice.PracticeEngine
import com.r.m.f.r.feature.home.SectionCatalog
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.learning.LearningContentRepository
import com.r.m.f.r.feature.learning.LearningModuleActivity
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.practice.Phase8PracticeTemplates
import com.r.m.f.r.navigation.AppNavigator
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigInteger
import kotlin.random.Random

class Phase8ExpansionTest {

    private val phase8Modules = LearningModuleId.entries.filter { it.isPhase8Module && !it.isPhase6V6Module }

    @Test
    fun exactRationalArithmeticAndComparisonWork() {
        val a = Rational.of(-2, 3)
        val b = Rational.of(-3, 4)
        assertTrue(a > b)
        assertEquals(Rational.of(-17, 12), a + b)
        assertEquals(Rational.of(1, 12), a - b)
        assertEquals(Rational.of(1, 2), a * b)
        assertEquals(Rational.of(8, 9), a / b)
        assertEquals(Rational.of(2, 4), Rational.of(1, 2))
        assertEquals("-1/2", Rational.of(1, -2).toDisplayString())
        assertEquals("0.5", Rational.of(1, 2).toDecimalString(2))
    }

    @Test
    fun powersRootsEquationsAndSequencesMatchExactMath() {
        val p = Phase8AlgebraAndNumbersMath.computePower(-3, 3)
        assertEquals(BigInteger.valueOf(-27), p.value)
        assertEquals(BigInteger.ONE, Phase8AlgebraAndNumbersMath.computePower(7, 0).value)

        val exactRoot = Phase8AlgebraAndNumbersMath.estimateSquareRoot(144)
        assertTrue(exactRoot.isPerfectSquare)
        assertEquals(12L, exactRoot.lowerRoot)

        val approxRoot = Phase8AlgebraAndNumbersMath.estimateSquareRoot(50)
        assertFalse(approxRoot.isPerfectSquare)
        assertEquals(7L, approxRoot.lowerRoot)
        assertEquals(8L, approxRoot.upperRoot)
        assertEquals(7L, approxRoot.closerRoot)

        val solved = Phase8AlgebraAndNumbersMath.solveLinearEquation(3, 4, 1, 12)
        assertEquals(Rational.of(4), solved.solution)

        val inf = Phase8AlgebraAndNumbersMath.solveLinearEquation(2, 5, 2, 5)
        assertNull(inf.solution)
        assertTrue(inf.hasInfiniteSolutions)

        val none = Phase8AlgebraAndNumbersMath.solveLinearEquation(2, 5, 2, 9)
        assertNull(none.solution)
        assertFalse(none.hasInfiniteSolutions)

        val arith = Phase8AlgebraAndNumbersMath.generateSequence(SequenceKind.ARITHMETIC, 3, 4, 5)
        assertEquals(listOf(3, 7, 11, 15, 19).map { BigInteger.valueOf(it.toLong()) }, arith.terms)

        val geom = Phase8AlgebraAndNumbersMath.generateSequence(SequenceKind.GEOMETRIC, 2, 3, 4)
        assertEquals(listOf(2, 6, 18, 54).map { BigInteger.valueOf(it.toLong()) }, geom.terms)
    }

    @Test
    fun geometryCoordinatesStatsProbabilityAndSetsMatchExactMath() {
        assertEquals(AngleKind.ACUTE, Phase8GeometryStatsSetsMath.classifyAngle(45))
        assertEquals(AngleKind.RIGHT, Phase8GeometryStatsSetsMath.classifyAngle(90))
        assertEquals(AngleKind.OBTUSE, Phase8GeometryStatsSetsMath.classifyAngle(135))
        assertEquals(30, Phase8GeometryStatsSetsMath.complementOf(60))
        assertEquals(120, Phase8GeometryStatsSetsMath.supplementOf(60))
        assertNull(Phase8GeometryStatsSetsMath.complementOf(100))

        val tri = Phase8GeometryStatsSetsMath.classifyTriangleByAngles(60, 60)
        assertTrue(tri.isValid)
        assertEquals(60, tri.angleC)
        assertEquals(120, tri.exteriorAtC)
        assertNull(Phase8GeometryStatsSetsMath.classifyTriangleBySides(1, 2, 3))

        assertEquals(QuadrantKind.FIRST, Phase8GeometryStatsSetsMath.quadrantOf(2, 3))
        assertEquals(QuadrantKind.SECOND, Phase8GeometryStatsSetsMath.quadrantOf(-2, 3))
        assertEquals(QuadrantKind.THIRD, Phase8GeometryStatsSetsMath.quadrantOf(-2, -3))
        assertEquals(QuadrantKind.FOURTH, Phase8GeometryStatsSetsMath.quadrantOf(2, -3))
        assertEquals(QuadrantKind.ORIGIN, Phase8GeometryStatsSetsMath.quadrantOf(0, 0))
        assertEquals(Rational.of(2), Phase8GeometryStatsSetsMath.slopeBetween(1, 2, 3, 6))
        assertNull(Phase8GeometryStatsSetsMath.slopeBetween(2, 1, 2, 7))

        val stats = Phase8GeometryStatsSetsMath.summarizeData(listOf(10, 12, 12, 18, 18, 20))
        assertNotNull(stats)
        assertEquals(Rational.of(15), stats!!.mean)
        assertEquals(Rational.of(15), stats.median)
        assertEquals(listOf(12, 18), stats.modes)
        assertEquals(10, stats.range)
        assertEquals(Rational.of(3, 8), Phase8GeometryStatsSetsMath.probability(3, 8))

        val a = setOf(1, 2, 3)
        val b = setOf(3, 4)
        assertEquals(setOf(1, 2, 3, 4), Phase8GeometryStatsSetsMath.union(a, b))
        assertEquals(setOf(3), Phase8GeometryStatsSetsMath.intersection(a, b))
        assertEquals(setOf(1, 2), Phase8GeometryStatsSetsMath.difference(a, b))
        assertTrue(Phase8GeometryStatsSetsMath.isSubset(setOf(1, 2), a))

        // Explicit Iran textbook convention: N excludes 0, W includes 0
        assertEquals(NumberSystem.NATURAL, Phase8GeometryStatsSetsMath.smallestSetForInteger(5))
        assertEquals(NumberSystem.WHOLE, Phase8GeometryStatsSetsMath.smallestSetForInteger(0))
        assertEquals(NumberSystem.INTEGERS, Phase8GeometryStatsSetsMath.smallestSetForInteger(-3))
    }

    @Test
    fun allEightPhase8ModulesHaveCompleteCurriculumAndExact240Templates() {
        assertEquals(8, phase8Modules.size)
        var totalTemplates = 0
        val allTemplateIds = HashSet<String>()

        phase8Modules.forEach { moduleId ->
            val module = LearningContentRepository.getModule(moduleId)
            assertTrue("Missing objectives for $moduleId", module.learningObjectives.size >= 3)
            assertTrue("Missing rememberNotes for $moduleId", module.rememberNotes.size >= 3)
            assertTrue("Too few lessons for $moduleId", module.lessons.size >= 5)
            assertTrue("Too few workedExamples for $moduleId", module.workedExamples.size >= 2)

            val templates = Phase8PracticeTemplates.templatesFor(moduleId)
            val expectedCount = when (moduleId) {
                LearningModuleId.ALGEBRA_EQUATIONS,
                LearningModuleId.PATTERNS_SEQUENCES,
                LearningModuleId.LINES_ANGLES_TRIANGLES,
                LearningModuleId.COORDINATE_GRAPHS,
                LearningModuleId.STATISTICS_PROBABILITY,
                LearningModuleId.SETS_NUMBER_SYSTEMS -> 40
                else -> 30
            }
            assertEquals("Expected exactly $expectedCount templates for $moduleId", expectedCount, templates.size)
            totalTemplates += templates.size

            val rng = Random(2026)
            templates.forEach { template ->
                assertTrue("Duplicate template id ${template.id}", allTemplateIds.add(template.id))
                repeat(5) {
                    val q = template.generator(rng)
                    assertTrue(
                        "Invalid generated question from ${template.id}: ${q.prompt} -> ${q.options} (idx=${q.correctOptionIndex})",
                        q.isValid()
                    )
                }
            }
        }
        assertEquals(300, totalTemplates)
    }

    @Test
    fun practiceEnginePreventsRepetitionAcrossConsecutiveSessionsAndPersistsStats() = runBlocking {
        phase8Modules.forEach { moduleId ->
            val backend = InMemoryPracticeHistoryBackend()
            val templates = Phase8PracticeTemplates.templatesFor(moduleId)
            val seenAll = HashSet<String>()

            // Generate 3 consecutive sessions of 8 questions each (24 total per module)
            val rng = Random(42 + moduleId.ordinal)
            repeat(3) { sessionIdx ->
                val session = PracticeEngine.generateSession(
                    moduleKey = moduleId.wireId,
                    templates = templates,
                    history = backend,
                    count = 8,
                    random = rng,
                    recordToHistory = true
                )
                assertEquals("Expected 8 questions in session $sessionIdx for $moduleId", 8, session.size)
                session.forEach { q ->
                    assertTrue("Invalid question ${q.id}", q.isValid())
                    assertTrue(
                        "Duplicate semanticFingerprint '${q.semanticFingerprint}' repeated in $moduleId session $sessionIdx",
                        seenAll.add(q.semanticFingerprint)
                    )
                }
            }
            assertEquals(24, seenAll.size)

            // Record answers & quiz score and confirm stats persist
            backend.recordAnswer(moduleId.wireId, true)
            backend.recordAnswer(moduleId.wireId, false)
            backend.recordQuizResult(moduleId.wireId, 5, 6)
            val stats = backend.getStats(moduleId.wireId)
            assertEquals(24, stats.seenCount)
            assertEquals(2, stats.totalAnswered)
            assertEquals(1, stats.totalCorrect)
            assertEquals(5, stats.bestQuizScore)
            assertEquals(6, stats.bestQuizTotal)

            // Difficulty filter returns only matching difficulty when available
            val easySession = PracticeEngine.generateSession(
                moduleKey = moduleId.wireId,
                templates = templates,
                history = backend,
                count = 4,
                difficultyFilter = DifficultyLevel.EASY,
                random = Random(999)
            )
            assertTrue(easySession.isNotEmpty())
            assertTrue(easySession.all { it.difficulty == DifficultyLevel.EASY })

            // Reset clears everything cleanly
            backend.clearModuleHistory(moduleId.wireId)
            val cleared = backend.getStats(moduleId.wireId)
            assertEquals(0, cleared.seenCount)
            assertEquals(0, cleared.totalAnswered)
            assertEquals(0, cleared.bestQuizTotal)
        }
    }

    @Test
    fun all28SectionsRouteAndSearchCleanlyWithUniqueIds() {
        assertEquals(59, SectionCatalog.allSections.size)
        assertEquals(59, SectionCatalog.allSections.map { it.id }.toSet().size)
        assertEquals(12, SectionCatalog.allSections.count { it.sinceVersion == "4.0" })
        assertEquals(31, SectionCatalog.allSections.count { it.sinceVersion == SectionCatalog.CURRENT_RELEASE_VERSION })
        assertEquals(42, LearningContentRepository.allModules().size)

        listOf(
            SectionId.LEVEL_21 to "توان",
            SectionId.LEVEL_22 to "گویا",
            SectionId.LEVEL_23 to "معادله",
            SectionId.LEVEL_24 to "الگو",
            SectionId.LEVEL_25 to "مثلث",
            SectionId.LEVEL_26 to "مختصات",
            SectionId.LEVEL_27 to "احتمال",
            SectionId.LEVEL_28 to "مجموعه"
        ).forEach { (id, keyword) ->
            assertEquals(LearningModuleActivity::class.java, AppNavigator.targetActivityFor(id))
            assertNotNull(AppNavigator.learningModuleIdFor(id))
            assertTrue("Search keyword '$keyword' did not match $id", SectionCatalog.filterSections(keyword).any { it.id == id })
        }
    }
}
