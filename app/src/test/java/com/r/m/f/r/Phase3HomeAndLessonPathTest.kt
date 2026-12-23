package com.r.m.f.r

import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.InMemoryPracticeHistoryBackend
import com.r.m.f.r.core.settings.AppSettings
import com.r.m.f.r.core.settings.DecimalSeparator
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.settings.NumberStyle
import com.r.m.f.r.core.settings.SettingsCodec
import com.r.m.f.r.feature.home.GradeFilter
import com.r.m.f.r.feature.home.HomeViewModel
import com.r.m.f.r.feature.home.SectionCatalog
import com.r.m.f.r.feature.home.SectionCategory
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.home.SectionKind
import com.r.m.f.r.feature.learning.LearningContentRepository
import com.r.m.f.r.feature.learning.LearningModuleId
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class Phase3HomeAndLessonPathTest {

    @Test
    fun all28SectionsHaveValidGradesCategoryKindAndVersionBadgeLogic() {
        assertEquals(59, SectionCatalog.allSections.size)
        SectionCatalog.allSections.forEach { section ->
            assertTrue("Empty grades for ${section.id}", section.grades.isNotEmpty())
            assertTrue("Grades out of 1..9 for ${section.id}: ${section.grades}", section.grades.all { it in 1..9 })
            assertTrue("Blank sinceVersion for ${section.id}", section.sinceVersion.isNotBlank())
            assertTrue("Empty gradeRangeLabelFa for ${section.id}", section.gradeRangeLabelFa.isNotBlank())
            if (section.sinceVersion == SectionCatalog.CURRENT_RELEASE_VERSION) {
                assertTrue(
                    "Section ${section.id} introduced in ${SectionCatalog.CURRENT_RELEASE_VERSION} must show New badge",
                    section.isNewInVersion()
                )
            } else {
                assertFalse(
                    "Older section ${section.id} (sinceVersion=${section.sinceVersion}) must not show New badge",
                    section.isNewInVersion()
                )
            }
            assertTrue(section.isNewInVersion(section.sinceVersion))
        }
        assertEquals(42, SectionCatalog.allSections.count { it.kind == SectionKind.LEARNING })
        assertEquals(1, SectionCatalog.allSections.count { it.kind == SectionKind.GAME })
    }

    @Test
    fun gradeAndCategoryFiltersWorkTogetherInHomeViewModel() {
        val vm = HomeViewModel()
        vm.syncProfile(AppSettings(studentGrade = 8, studentNickname = "سارا", onboardingCompleted = true))

        // Verify lazy companion lists never hold nulls from circular static init
        val quick = GradeFilter.quickFilters
        assertEquals(5, quick.size)
        quick.forEach { filter ->
            assertNotNull(filter)
            assertTrue(filter.key.isNotBlank())
            assertTrue(filter.labelFa.isNotBlank())
        }
        assertEquals(9, GradeFilter.individualGrades.size)
        assertTrue(GradeFilter.individualGrades.all { it.grade in 1..9 && it.labelFa.isNotBlank() })

        // Quick filter: MyGrade (grade 8)
        vm.onGradeFilterChange(GradeFilter.MyGrade)
        assertTrue(vm.uiState.value.sections.isNotEmpty())
        assertTrue(vm.uiState.value.sections.all { 8 in it.grades })
        assertTrue(vm.uiState.value.hasActiveFilter)

        // Band 1..3
        vm.onGradeFilterChange(GradeFilter.Band1To3)
        assertTrue(vm.uiState.value.sections.all { s -> s.grades.any { it in 1..3 } })

        // Band 4..6
        vm.onGradeFilterChange(GradeFilter.Band4To6)
        assertTrue(vm.uiState.value.sections.all { s -> s.grades.any { it in 4..6 } })

        // Band 7..9
        vm.onGradeFilterChange(GradeFilter.Band7To9)
        assertTrue(vm.uiState.value.sections.all { s -> s.grades.any { it in 7..9 } })

        // Single grade + category
        vm.onGradeFilterChange(GradeFilter.SingleGrade(7))
        vm.onCategoryFilterChange(SectionCategory.GEOMETRY_MEASUREMENT)
        assertTrue(vm.uiState.value.sections.all { 7 in it.grades && it.category == SectionCategory.GEOMETRY_MEASUREMENT })

        // Clear restores all 28
        vm.clearAllFilters()
        assertFalse(vm.uiState.value.hasActiveFilter)
        assertEquals(59, vm.uiState.value.sections.size)
        assertTrue(vm.uiState.value.lessonHits.isEmpty())
    }

    @Test
    fun lessonTitleSearchReturnsDirectDeepLinkHits() {
        val sampleLesson = LearningContentRepository.getModule(LearningModuleId.FRACTIONS).lessons.first()
        val hits = SectionCatalog.searchLessons(sampleLesson.title)
        assertTrue("Expected lesson hit for '${sampleLesson.title}'", hits.any {
            it.sectionId == SectionId.LEVEL_17 && it.lessonId == sampleLesson.id
        })

        val vm = HomeViewModel()
        vm.onSearchQueryChange(sampleLesson.title)
        assertTrue(vm.uiState.value.lessonHits.any { it.lessonId == sampleLesson.id })
        assertTrue(vm.uiState.value.sections.any { it.id == SectionId.LEVEL_17 })
    }

    @Test
    fun suggestTodaySectionPrioritizesLowestProgressLearningSectionInGrade() {
        val grade = 5
        val gradeLearning = SectionCatalog.allSections.filter {
            grade in it.grades && it.kind == SectionKind.LEARNING
        }
        assertTrue(gradeLearning.size >= 2)

        val first = gradeLearning.first()
        val second = gradeLearning[1]
        val progress = mapOf(
            first.id to 0.9f,
            second.id to 0.1f
        ) + gradeLearning.drop(2).associate { it.id to 0.8f }

        val suggested = SectionCatalog.suggestTodaySection(grade, progress)
        assertNotNull(suggested)
        assertEquals(second.id, suggested!!.id)
    }

    @Test
    fun settingsCodecDecodesAndClampsNewProfileAndFeedbackFields() {
        val decoded = SettingsCodec.decode(
            themeKey = "dark",
            fontKey = "large",
            numberKey = "english",
            decimalSepKey = "dot",
            soundEnabled = false,
            hapticsEnabled = false,
            dailyGoal = 99,
            largeButtonsMode = true,
            studentGrade = 0,
            studentNickname = "  نام بسیار طولانی دانش آموز برای تست برش بیست و چهار کاراکتر  ",
            onboardingCompleted = true,
            lastOpenedSectionId = SectionId.LEVEL_17.name,
            lastOpenedLessonId = "frac_1"
        )
        assertEquals(DecimalSeparator.DOT, decoded.decimalSeparator)
        assertFalse(decoded.soundEnabled)
        assertFalse(decoded.hapticsEnabled)
        assertEquals(3, decoded.dailyGoal)
        assertTrue(decoded.largeButtonsMode)
        assertEquals(1, decoded.studentGrade)
        assertTrue(decoded.studentNickname.length <= 24)
        assertTrue(decoded.onboardingCompleted)
        assertEquals(SectionId.LEVEL_17.name, decoded.lastOpenedSectionId)
        assertEquals("frac_1", decoded.lastOpenedLessonId)

        val fallback = SettingsCodec.decode(
            themeKey = null,
            fontKey = null,
            numberKey = null,
            decimalSepKey = "invalid_sep"
        )
        assertEquals(DecimalSeparator.SLASH, fallback.decimalSeparator)
        assertTrue(fallback.soundEnabled)
        assertTrue(fallback.hapticsEnabled)
        assertEquals(2, fallback.dailyGoal)
        assertEquals(4, fallback.studentGrade)
    }

    @Test
    fun numberFormatterFormatsDecimalSeparatorCorrectly() {
        assertEquals("۳/۱۴", NumberFormatter.formatDecimal("3.14", NumberStyle.PERSIAN, DecimalSeparator.SLASH))
        assertEquals("۳.۱۴", NumberFormatter.formatDecimal("3.14", NumberStyle.PERSIAN, DecimalSeparator.DOT))
        assertEquals("3.14", NumberFormatter.formatDecimal("3.14", NumberStyle.ENGLISH, DecimalSeparator.DOT))
        assertEquals("3/14", NumberFormatter.formatDecimal("3.14", NumberStyle.ENGLISH, DecimalSeparator.SLASH))
    }

    @Test
    fun clearAllProgressResetsXpMistakesStudiedLessonsToolUsesAndProgress() = runBlocking {
        val backend = InMemoryPracticeHistoryBackend()
        val sampleQuestion = GeneratedQuestion(
            id = "q_reset_1",
            templateId = "tpl_1",
            moduleKey = LearningModuleId.FRACTIONS.wireId,
            difficulty = DifficultyLevel.EASY,
            skillTag = "fractions_add",
            prompt = "1/2 + 1/2 = ?",
            options = listOf("1", "2", "1/4", "3/2"),
            correctOptionIndex = 0,
            steps = listOf("مخرج‌ها مساوی‌اند."),
            explanation = "صورت‌ها را جمع کنید.",
            semanticFingerprint = "frac_reset_fp_1"
        )

        backend.toggleLessonStudied(LearningModuleId.FRACTIONS.wireId, "frac_l1", true)
        backend.recordToolUse("geometry")
        backend.recordQuestionAnswered(
            moduleKey = LearningModuleId.FRACTIONS.wireId,
            question = sampleQuestion,
            selectedOptionIndex = 1,
            isCorrect = false
        )

        assertTrue(backend.getTotalXp() > 0)
        assertEquals(1, backend.getMistakes().size)
        assertTrue(backend.getStudiedLessonIds(LearningModuleId.FRACTIONS.wireId).isNotEmpty())
        assertTrue(backend.getAllSectionProgress().values.any { it.progressFraction > 0f })

        backend.clearAllProgress()

        assertEquals(0, backend.getTotalXp())
        assertTrue(backend.getMistakes().isEmpty())
        assertTrue(backend.getStudiedLessonIds(LearningModuleId.FRACTIONS.wireId).isEmpty())
        assertTrue(backend.getAllSectionProgress().values.all { it.progressFraction == 0f })
        val stats = backend.getStats(LearningModuleId.FRACTIONS.wireId)
        assertEquals(0, stats.seenCount)
        assertEquals(0, stats.totalAnswered)
        assertEquals(0, stats.toolUseCount)
    }
}
