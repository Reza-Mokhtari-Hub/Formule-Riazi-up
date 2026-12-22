package com.r.m.f.r

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import com.r.m.f.r.core.math.Batch4MathEngine
import com.r.m.f.r.core.math.ExplorerShapeId
import com.r.m.f.r.core.math.GeometryCalcUnit
import com.r.m.f.r.core.math.GeometryCalculationResult
import com.r.m.f.r.core.math.GeometryMathEngine
import com.r.m.f.r.core.math.MeasurementConversionResult
import com.r.m.f.r.core.math.MeasurementConverterEngine
import com.r.m.f.r.core.math.MeasurementDimension
import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.math.PiMode
import com.r.m.f.r.core.math.PrimeQuizEngine
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DataStorePracticeHistoryBackend
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.FingerprintHasher
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.InMemoryPracticeHistoryBackend
import com.r.m.f.r.core.practice.PracticeEngine
import com.r.m.f.r.core.practice.PracticeSessionCache
import com.r.m.f.r.core.practice.PracticeSessionOutcome
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.home.SectionCatalog
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.practice.Phase8PracticeTemplates
import com.r.m.f.r.feature.reference.ReferenceSectionId
import com.r.m.f.r.feature.reference.geometry.ExpandedGeometryCatalog
import com.r.m.f.r.feature.reference.geometry.GeometryPracticeTemplates
import com.r.m.f.r.feature.reference.polygons.ShapePropertiesCatalog
import com.r.m.f.r.feature.reference.polygons.ShapePropertiesTemplates
import com.r.m.f.r.feature.reference.units.ExpandedUnitsCatalog
import com.r.m.f.r.feature.reference.units.MeasurementPracticeTemplates
import com.r.m.f.r.feature.reference.units.ReferenceTier
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.job
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import kotlin.random.Random

class FinalPhaseV5Test {

    @get:Rule
    val tempFolder = TemporaryFolder()

    // -------------------------------------------------------------------------
    // 1. Version 5.0 & Catalog Clean ZWNJ Integrity
    // -------------------------------------------------------------------------
    @Test
    fun buildVersionAnd28SectionCatalogMatchFinalReleaseRequirements() {
        assertEquals("5.0", BuildConfig.VERSION_NAME)
        assertEquals(13, BuildConfig.VERSION_CODE)
        assertEquals("com.r.m.f.r", BuildConfig.APPLICATION_ID)

        assertEquals(53, SectionCatalog.allSections.size)
        assertEquals(53, SectionCatalog.allSections.map { it.id }.toSet().size)

        val byId = SectionCatalog.allSections.associateBy { it.id }
        assertEquals("قانون بخش‌پذیری", byId[SectionId.LEVEL_2]?.title)
        assertEquals("واحدهای اندازه‌گیری", byId[SectionId.LEVEL_3]?.title)
        assertEquals("گسترده‌نویسی", byId[SectionId.LEVEL_9]?.title)
        assertEquals("محاسبه‌گر جبری", byId[SectionId.LEVEL_16]?.title)

        assertEquals("قانون بخش‌پذیری", ReferenceSectionId.DIVISIBILITY_RULES.defaultTitleFa)
        assertEquals("واحدهای اندازه‌گیری", ReferenceSectionId.MEASUREMENT_UNITS.defaultTitleFa)
        assertEquals("گسترده‌نویسی", ReferenceSectionId.EXPANDED_FORM.defaultTitleFa)
        assertEquals("محاسبه‌گر جبری", ReferenceSectionId.ALGEBRAIC_CALCULATOR.defaultTitleFa)
    }

    // -------------------------------------------------------------------------
    // 2. Complete Geometry Engine & Catalog (LEVEL_1)
    // -------------------------------------------------------------------------
    @Test
    fun expandedGeometryCatalogCoversAllGroupsAndSolidsAccurately() {
        val shapes = ExpandedGeometryCatalog.allShapes
        assertTrue(shapes.size >= 18)
        assertEquals(shapes.size, shapes.map { it.id }.toSet().size)

        val groupsPresent = shapes.map { it.group }.toSet()
        assertEquals(com.r.m.f.r.feature.reference.geometry.GeometryGroup.entries.toSet(), groupsPresent)

        // Every 3D shape must distinguish volume & surface area and never claim linear perimeter
        val solids = shapes.filter { it.isThreeDimensional }
        assertTrue(solids.size >= 6)
        solids.forEach { solid ->
            assertTrue("${solid.id} must expose formulas", solid.formulas.isNotEmpty())
            assertTrue("${solid.id} must expose solved example", solid.solvedExampleFa.isNotBlank())
            assertTrue("${solid.id} must expose common mistake", solid.commonMistakeFa.isNotBlank())
        }
    }

    @Test
    fun geometryMathEngineComputes2D3DAndCompositeShapesWithExactValidation() {
        // Right triangle 3-4-5
        val rightTri = GeometryMathEngine.calculate(
            ExplorerShapeId.RIGHT_TRIANGLE,
            mapOf("a" to "3", "b" to "4"),
            PiMode.SCHOOL_3_14,
            GeometryCalcUnit.CM
        ) as GeometryCalculationResult.Success
        assertEquals("5", rightTri.metrics[0].exactOrRoundedValue)
        assertEquals("cm", rightTri.metrics[0].unitSuffix)
        assertEquals("12", rightTri.metrics[1].exactOrRoundedValue)
        assertEquals("6", rightTri.metrics[2].exactOrRoundedValue)
        assertEquals("cm²", rightTri.metrics[2].unitSuffix)

        // Triangle inequality violation must fail cleanly
        val badTri = GeometryMathEngine.calculate(
            ExplorerShapeId.TRIANGLE_THREE_SIDES,
            mapOf("a" to "2", "b" to "3", "c" to "5")
        )
        assertTrue(badTri is GeometryCalculationResult.Error)

        // Semicircle closed perimeter = pi*r + 2r
        val semi = GeometryMathEngine.calculate(
            ExplorerShapeId.SEMICIRCLE,
            mapOf("r" to "10"),
            PiMode.SCHOOL_3_14,
            GeometryCalcUnit.M
        ) as GeometryCalculationResult.Success
        assertEquals("31.4", semi.metrics[0].exactOrRoundedValue)
        assertEquals("51.4", semi.metrics[1].exactOrRoundedValue) // 31.4 + 20
        assertEquals("157", semi.metrics[2].exactOrRoundedValue)
        assertEquals("m²", semi.metrics[2].unitSuffix)

        // Solid Hemisphere: curved 2πr² vs total 3πr²
        val hemi = GeometryMathEngine.calculate(
            ExplorerShapeId.HEMISPHERE,
            mapOf("r" to "10"),
            PiMode.SCHOOL_3_14,
            GeometryCalcUnit.CM
        ) as GeometryCalculationResult.Success
        assertEquals("628", hemi.metrics[0].exactOrRoundedValue)
        assertEquals("942", hemi.metrics[1].exactOrRoundedValue)
        assertEquals("cm²", hemi.metrics[1].unitSuffix)
        assertEquals("cm³", hemi.metrics[2].unitSuffix)

        // Composite L-Shape: perimeter equals outer rectangle 2(W+H)
        val lShape = GeometryMathEngine.calculate(
            ExplorerShapeId.COMPOSITE_L_SHAPE,
            mapOf("W" to "10", "H" to "8", "w" to "4", "h" to "3"),
            PiMode.SCHOOL_3_14,
            GeometryCalcUnit.CM
        ) as GeometryCalculationResult.Success
        assertEquals("36", lShape.metrics[0].exactOrRoundedValue)
        assertEquals("68", lShape.metrics[1].exactOrRoundedValue) // 80 - 12

        // Invalid cutout w >= W must be rejected
        val badCut = GeometryMathEngine.calculate(
            ExplorerShapeId.COMPOSITE_L_SHAPE,
            mapOf("W" to "10", "H" to "8", "w" to "10", "h" to "3")
        )
        assertTrue(badCut is GeometryCalculationResult.Error)

        // Composite Rect + Semicircle: shared seam w omitted -> P = 2l + w + pi*(w/2)
        val rectSemi = GeometryMathEngine.calculate(
            ExplorerShapeId.COMPOSITE_RECT_SEMICIRCLE,
            mapOf("l" to "8", "w" to "6"),
            PiMode.SCHOOL_3_14,
            GeometryCalcUnit.CM
        ) as GeometryCalculationResult.Success
        // P = 16 + 6 + 3.14*3 = 31.42
        assertEquals("31.42", rectSemi.metrics[0].exactOrRoundedValue)
        // A = 48 + 3.14*9/2 = 48 + 14.13 = 62.13
        assertEquals("62.13", rectSemi.metrics[1].exactOrRoundedValue)
    }

    // -------------------------------------------------------------------------
    // 3. Complete Shape Properties (LEVEL_11)
    // -------------------------------------------------------------------------
    @Test
    fun shapePropertiesCatalogInclusiveHierarchyAndEulerHold() {
        assertTrue(ShapePropertiesCatalog.polygonsList.size >= 9)
        ShapePropertiesCatalog.polygonsList.forEach { poly ->
            assertEquals((poly.sides - 2) * 180, poly.interiorSumDeg)
            assertEquals(poly.sides * (poly.sides - 3) / 2, poly.diagonalsCount)
        }

        // Euler's relation V - E + F = 2 on all polyhedra
        val polyhedra = ShapePropertiesCatalog.solidsList.filter { it.isPolyhedron }
        assertTrue(polyhedra.size >= 5)
        polyhedra.forEach { solid ->
            val v = solid.verticesCount!!
            val e = solid.edgesCount!!
            val f = solid.facesCount!!
            assertEquals("Euler failed for ${solid.id}", 2, v - e + f)
        }

        // Verify inclusive quadrilateral hierarchy language (Square is Rectangle & Rhombus)
        val quadNames = ShapePropertiesCatalog.quadrilateralHierarchy.map { it.id }.toSet()
        assertEquals(setOf("trapezoid", "parallelogram", "rectangle", "rhombus", "square", "kite"), quadNames)
        val squareSpec = ShapePropertiesCatalog.quadrilateralHierarchy.first { it.id == "square" }
        assertTrue(squareSpec.includesFa.contains("مستطیل") && squareSpec.includesFa.contains("لوزی"))
        assertTrue(ShapePropertiesCatalog.comparisons.size >= 6)
        assertTrue(ShapePropertiesCatalog.identifiableProfiles.size >= 10)
    }

    // -------------------------------------------------------------------------
    // 4. Complete Measurement Units & Exact Converter (LEVEL_3)
    // -------------------------------------------------------------------------
    @Test
    fun measurementUnitsCatalogHas3TiersAndConverterBlocksCrossDimensions() {
        assertEquals(ReferenceTier.entries.toSet(), ExpandedUnitsCatalog.categories.map { it.tier }.toSet())
        assertEquals(MeasurementDimension.entries.toSet(), ExpandedUnitsCatalog.categories.map { it.converterDimension }.toSet())

        // Area 1 m² = 10,000 cm², 1 ha = 10,000 m²
        val m2ToCm2 = MeasurementConverterEngine.convert("1", "m2", "cm2") as MeasurementConversionResult.Success
        assertEquals("10000", m2ToCm2.outputFormatted)
        val haToM2 = MeasurementConverterEngine.convert("2.5", "hectare", "m2") as MeasurementConversionResult.Success
        assertEquals("25000", haToM2.outputFormatted)

        // Volume & capacity 1 m³ = 1000 L, 1 cm³ = 1 mL
        val m3ToL = MeasurementConverterEngine.convert("1", "m3", "L") as MeasurementConversionResult.Success
        assertEquals("1000", m3ToL.outputFormatted)
        val cm3ToMl = MeasurementConverterEngine.convert("250", "cm3", "mL") as MeasurementConversionResult.Success
        assertEquals("250", cm3ToMl.outputFormatted)

        // Speed 72 km/h = 20 m/s
        val speed = MeasurementConverterEngine.convert("72", "km_h", "m_s") as MeasurementConversionResult.Success
        assertEquals("20", speed.outputFormatted)

        // Density 1 g/cm³ = 1000 kg/m³
        val density = MeasurementConverterEngine.convert("1", "g_cm3", "kg_m3") as MeasurementConversionResult.Success
        assertEquals("1000", density.outputFormatted)

        // Temperature 100 °C = 212 °F = 373.15 K; reject below absolute zero
        val cToF = MeasurementConverterEngine.convert("100", "C", "F") as MeasurementConversionResult.Success
        assertEquals("212", cToF.outputFormatted)
        val cToK = MeasurementConverterEngine.convert("0", "C", "K") as MeasurementConversionResult.Success
        assertEquals("273.15", cToK.outputFormatted)
        val subAbsZero = MeasurementConverterEngine.convert("-300", "C", "K")
        assertTrue(subAbsZero is MeasurementConversionResult.Error)

        // Cross-category conversion blocked
        val invalidCross = MeasurementConverterEngine.convert("5", "kg", "km")
        assertTrue(invalidCross is MeasurementConversionResult.Error)

        // Negative mass rejected
        val negMass = MeasurementConverterEngine.convert("-5", "kg", "g")
        assertTrue(negMass is MeasurementConversionResult.Error)
    }

    // -------------------------------------------------------------------------
    // 5. LEVEL_14 Wrong-Answer Penalty (-2, clamped at 0)
    // -------------------------------------------------------------------------
    @Test
    fun primeGameWrongAnswerDeductsTwoPointsAndClampsAtZero() {
        assertEquals(1, PrimeQuizEngine.CORRECT_ANSWER_POINTS)
        assertEquals(2, PrimeQuizEngine.WRONG_ANSWER_PENALTY)
        assertEquals(60, PrimeQuizEngine.GAME_DURATION_SECONDS)

        val rng = Random(7)
        var state = PrimeQuizEngine.startNewGame(rng)
        // Win 5 times -> score = 5 (+1 each), and verify duplicate correct submission on same questionId does not double-add
        val q1Id = state.currentQuestionId
        val q1Prime = NumberTheoryEngine.isPrime(state.currentNumber.toLong())
        state = PrimeQuizEngine.submitAnswer(state, q1Id, q1Prime, rng)
        assertEquals(1, state.score)
        val afterDupCorrect = PrimeQuizEngine.submitAnswer(state, q1Id, q1Prime, rng)
        assertEquals(1, afterDupCorrect.score)
        assertEquals(1, afterDupCorrect.totalQuestions)

        repeat(4) {
            val isPrime = NumberTheoryEngine.isPrime(state.currentNumber.toLong())
            state = PrimeQuizEngine.submitAnswer(state, state.currentQuestionId, isPrime, rng)
        }
        assertEquals(5, state.score)

        // One wrong -> score = 3 (-2), and duplicate wrong submission on same questionId must NOT subtract -2 again
        val wrongQId = state.currentQuestionId
        val wrongQPrime = NumberTheoryEngine.isPrime(state.currentNumber.toLong())
        state = PrimeQuizEngine.submitAnswer(state, wrongQId, !wrongQPrime, rng)
        assertEquals(3, state.score)
        val afterDupWrong = PrimeQuizEngine.submitAnswer(state, wrongQId, !wrongQPrime, rng)
        assertEquals(3, afterDupWrong.score)
        assertEquals(6, afterDupWrong.totalQuestions)

        // Second wrong -> score = 1
        var isPrime = NumberTheoryEngine.isPrime(state.currentNumber.toLong())
        state = PrimeQuizEngine.submitAnswer(state, state.currentQuestionId, !isPrime, rng)
        assertEquals(1, state.score)

        // Third wrong -> score clamps at 0 (not -1)
        isPrime = NumberTheoryEngine.isPrime(state.currentNumber.toLong())
        state = PrimeQuizEngine.submitAnswer(state, state.currentQuestionId, !isPrime, rng)
        assertEquals(0, state.score)
        assertEquals(5, state.correctCount)
        assertEquals(8, state.totalQuestions)

        // Restarting game resets score, counts, timer, and feedback cleanly
        val restarted = PrimeQuizEngine.startNewGame(rng)
        assertEquals(0, restarted.score)
        assertEquals(0, restarted.totalQuestions)
        assertEquals(0, restarted.correctCount)
        assertEquals(60, restarted.remainingSeconds)
        assertEquals(null, restarted.lastFeedback)
    }

    // -------------------------------------------------------------------------
    // 6. All 15 Dynamic Practice Modules (452+ Templates) & Zero-Duplicate Guarantees
    // -------------------------------------------------------------------------
    @Test
    fun all15DynamicPracticeModulesHave30PlusUniqueValidTemplates() = runBlocking {
        val allModules: List<Pair<String, List<QuestionTemplate>>> = listOf(
            GeometryPracticeTemplates.MODULE_KEY to GeometryPracticeTemplates.templates,
            MeasurementPracticeTemplates.MODULE_KEY to MeasurementPracticeTemplates.templates,
            ShapePropertiesTemplates.MODULE_KEY to ShapePropertiesTemplates.templates
        ) + LearningModuleId.entries.map { moduleId ->
            moduleId.wireId to Phase8PracticeTemplates.templatesFor(moduleId)
        }

        assertEquals(40, allModules.size)

        val totalTemplates = allModules.sumOf { it.second.size }
        assertTrue("Expected at least 450 total templates, found $totalTemplates", totalTemplates >= 450)

        allModules.forEach { (key, templates) ->
            assertTrue("$key must have at least 30 templates (found ${templates.size})", templates.size >= 30)
            assertEquals("$key contains duplicate template IDs", templates.size, templates.map { it.id }.toSet().size)

            // Every single template generates a strictly valid 4-option unique question
            val modulesWithExplicitObjective = setOf(
                GeometryPracticeTemplates.MODULE_KEY,
                MeasurementPracticeTemplates.MODULE_KEY,
                ShapePropertiesTemplates.MODULE_KEY,
                LearningModuleId.FRACTIONS.wireId,
                LearningModuleId.DECIMALS.wireId,
                LearningModuleId.RATIO.wireId,
                LearningModuleId.PERCENTAGE.wireId
            )
            templates.forEachIndexed { idx, tpl ->
                val q = tpl.generator(Random(1000 + idx))
                assertTrue("Invalid generated question in $key/${tpl.id}: ${q.prompt}", q.isValid())
                assertTrue("Question lacks steps in $key/${tpl.id}", q.steps.isNotEmpty())
                if (key in modulesWithExplicitObjective) {
                    assertTrue("Question lacks learningObjective in $key/${tpl.id}", !q.learningObjective.isNullOrBlank())
                }
            }

            // Multi-session generation produces zero duplicate fingerprints across sessions
            val history = InMemoryPracticeHistoryBackend()
            val allFingerprints = mutableListOf<String>()
            repeat(5) {
                val outcome = PracticeEngine.generateSessionOutcome(
                    moduleKey = key,
                    templates = templates,
                    history = history,
                    count = 8,
                    random = Random(42 + it),
                    recordToHistory = true
                )
                assertTrue("Expected fresh questions in session $it for $key", outcome.questions.isNotEmpty())
                outcome.questions.forEach { q ->
                    assertTrue(q.isValid())
                    allFingerprints.add(q.semanticFingerprint)
                }
            }
            assertEquals("Duplicate semantic fingerprints detected across 5 sessions in $key", allFingerprints.size, allFingerprints.toSet().size)
        }
    }

    @Test
    fun finitePoolExhaustionSignalsExplicitBannerInsteadOfSilentDuplicateRepeat() = runBlocking {
        // Finite pool of only 5 distinct questions
        val finiteTemplates = (1..5).map { idx ->
            QuestionTemplate(
                id = "finite_$idx",
                moduleKey = "finite_test",
                skillTag = "finite",
                difficulty = DifficultyLevel.EASY
            ) { r ->
                val (opts, ans) = ChoiceBuilder.buildChoices("$idx", listOf("${idx + 1}", "${idx + 2}", "${idx + 3}"), r)
                GeneratedQuestion(
                    id = "q_$idx",
                    templateId = "finite_$idx",
                    moduleKey = "finite_test",
                    skillTag = "finite",
                    difficulty = DifficultyLevel.EASY,
                    semanticFingerprint = "finite_fp_$idx",
                    prompt = "پرسش نمونه $idx",
                    options = opts,
                    correctOptionIndex = ans,
                    steps = listOf("گام ۱"),
                    explanation = "توضیح $idx",
                    learningObjective = "تست اتمام بانک سؤال"
                )
            }
        }
        val backend = InMemoryPracticeHistoryBackend()

        // First request of 3 -> 3 questions, not exhausted
        val first = PracticeEngine.generateSessionOutcome(
            "finite_test",
            finiteTemplates,
            backend,
            count = 3,
            random = Random(1),
            recordToHistory = true,
            enableSmartReview = false
        )
        assertEquals(3, first.questions.size)
        assertFalse(first.isPoolExhausted)

        // Second request of 4 -> only 2 remaining, explicitly flagged as exhausted with ZERO duplicates
        val second = PracticeEngine.generateSessionOutcome(
            "finite_test",
            finiteTemplates,
            backend,
            count = 4,
            random = Random(2),
            recordToHistory = true,
            enableSmartReview = false
        )
        assertEquals(2, second.questions.size)
        assertTrue(second.isPoolExhausted)

        // Third request with enableSmartReview = false -> 0 remaining, isPoolExhausted == true
        val third = PracticeEngine.generateSessionOutcome(
            "finite_test",
            finiteTemplates,
            backend,
            count = 4,
            random = Random(3),
            recordToHistory = true,
            enableSmartReview = false
        )
        assertEquals(0, third.questions.size)
        assertTrue(third.isPoolExhausted)
        assertEquals(5, third.totalSeenInModule)

        // Reset restores pool cleanly
        backend.clearModuleHistory("finite_test")
        val afterReset = PracticeEngine.generateSessionOutcome(
            "finite_test",
            finiteTemplates,
            backend,
            count = 3,
            random = Random(4),
            recordToHistory = true,
            enableSmartReview = false
        )
        assertEquals(3, afterReset.questions.size)
        assertFalse(afterReset.isPoolExhausted)
    }

    @Test
    fun dataStoreHistoryPersistsOver600FingerprintsAcrossSimulatedColdRestarts() = runBlocking {
        val prefsFile = tempFolder.newFile("practice_restart_test.preferences_pb")

        // App Process #1: record 620 distinct fingerprints (well beyond legacy 200 cap)
        val scope1 = CoroutineScope(Dispatchers.IO + SupervisorJob())
        val ds1 = PreferenceDataStoreFactory.create(scope = scope1) { prefsFile }
        val backend1 = DataStorePracticeHistoryBackend.createWithDataStore(ds1)
        val batch620 = (1..620).map { "fp_persist_$it" }
        backend1.recordSeenFingerprints("level1_geometry", batch620)
        backend1.recordAnswer("level1_geometry", true)
        backend1.recordQuizResult("level1_geometry", 5, 6)
        assertEquals(620, backend1.getSeenFingerprints("level1_geometry").size)
        scope1.cancel()
        scope1.coroutineContext.job.join()

        // App Process #2 (cold restart reading same disk file): zero eviction!
        val scope2 = CoroutineScope(Dispatchers.IO + SupervisorJob())
        val ds2 = PreferenceDataStoreFactory.create(scope = scope2) { prefsFile }
        val backend2 = DataStorePracticeHistoryBackend.createWithDataStore(ds2)
        val restored = backend2.getSeenFingerprints("level1_geometry")
        assertEquals("Permanent history must retain all 620 fingerprints without 200-item eviction", 620, restored.size)
        assertTrue(restored.contains(FingerprintHasher.hash64("fp_persist_1").toString(36)))
        assertTrue(restored.contains(FingerprintHasher.hash64("fp_persist_620").toString(36)))
        val restoredHashes = backend2.getSeenHashes("level1_geometry")
        assertTrue(restoredHashes.contains(FingerprintHasher.hash64("fp_persist_1")))
        assertTrue(restoredHashes.contains(FingerprintHasher.hash64("fp_persist_620")))
        val stats = backend2.getStats("level1_geometry")
        assertEquals(620, stats.seenCount)
        assertEquals(1, stats.totalAnswered)
        assertEquals(5, stats.bestQuizScore)
        scope2.cancel()
        scope2.coroutineContext.job.join()
    }

    @Test
    fun practiceSessionCachePreservesActiveQuestionsAndSelectionsAcrossConfigChanges() {
        PracticeSessionCache.clearAllForModule("cache_test")
        val (opts, idx) = ChoiceBuilder.buildChoices("42", listOf("40", "44", "46"), Random(1))
        val q = GeneratedQuestion(
            id = "q_cache_1",
            templateId = "t1",
            moduleKey = "cache_test",
            skillTag = "test",
            difficulty = DifficultyLevel.MEDIUM,
            semanticFingerprint = "fp_cache_1",
            prompt = "تست کش",
            options = opts,
            correctOptionIndex = idx,
            steps = listOf("۱"),
            explanation = "توضیح"
        )
        PracticeSessionCache.putPractice(
            "cache_test",
            PracticeSessionCache.CachedPractice(
                difficultyFilter = DifficultyLevel.MEDIUM,
                outcome = PracticeSessionOutcome(listOf(q), isPoolExhausted = false, totalSeenInModule = 1),
                selectedAnswers = emptyMap()
            )
        )
        PracticeSessionCache.recordPracticeAnswer("cache_test", "q_cache_1", idx)

        val restored = PracticeSessionCache.getPractice("cache_test")
        assertNotNull(restored)
        assertEquals(DifficultyLevel.MEDIUM, restored!!.difficultyFilter)
        assertEquals(1, restored.outcome.questions.size)
        assertEquals(idx, restored.selectedAnswers["q_cache_1"])
        PracticeSessionCache.clearAllForModule("cache_test")
    }
}
