package com.r.m.f.r

import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.feature.home.SectionCatalog
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.learning.LearningContentRepository
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.practice.Phase8PracticeTemplates
import com.r.m.f.r.feature.notebook.FormulaIndexBuilder
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class Phase7GapFillTest {

    private val markupTagRegex = Regex("""\{(frac|mixed|pow|sub|sqrt|abs|sys):[^}]*\}""")
    private val multiLetterLatinRegex = Regex("""[A-Za-z]{2,}""")

    private fun stripAllowedLatin(text: String): String {
        var cur = text
        val tagPrefix = Regex("""\{(frac|mixed|pow|sub|sqrt|abs|sys):""")
        while (tagPrefix.containsMatchIn(cur)) {
            cur = cur.replace(tagPrefix, " ")
        }
        return cur.replace("}", " ").replace("{", " ")
    }

    private fun findDisallowedLatin(text: String): List<String> =
        multiLetterLatinRegex.findAll(stripAllowedLatin(text))
            .map { it.value }
            .filter {
                it !in setOf("cm", "mm", "km", "kg", "gr", "ml", "sin", "cos", "tan") &&
                    !Regex("""^[A-Z]{2,3}$""").matches(it)
            }
            .toList()

    @Test
    fun versionPolicyAndCurriculumBadgesAreConsistent() {
        assertEquals("5.0", SectionCatalog.CURRENT_RELEASE_VERSION)
        SectionCatalog.allSections.forEach { section ->
            assertTrue(
                "Forbidden 6.0 sinceVersion on ${section.id}",
                section.sinceVersion != "6.0"
            )
        }
        val byId = SectionCatalog.allSections.associateBy { it.id }
        assertNotNull("LEVEL_41 must carry enrichment badge", byId.getValue(SectionId.LEVEL_41).curriculumBadge)
        assertNotNull("LEVEL_57 must carry enrichment badge", byId.getValue(SectionId.LEVEL_57).curriculumBadge)
        assertNotNull("LEVEL_58 must carry enrichment badge", byId.getValue(SectionId.LEVEL_58).curriculumBadge)
        assertEquals(31, SectionCatalog.allSections.count { it.sinceVersion == SectionCatalog.CURRENT_RELEASE_VERSION })
    }

    @Test
    fun gapFillG1ThroughG5ModulesMeetContentAndTemplateStandards() {
        val gapFillIds = listOf(
            LearningModuleId.PRIMARY_FRACTIONS_BEGINNERS,
            LearningModuleId.PRIMARY_VOLUME_UNIT_CUBES,
            LearningModuleId.MIDDLE_PROBLEM_SOLVING_REASONING,
            LearningModuleId.MIDDLE_TRANSFORMATIONS,
            LearningModuleId.MIDDLE_COUNTING_PROB_EXT
        )

        val lowDiversityReport = mutableListOf<String>()
        val rng = Random(20260501L)

        for (modId in gapFillIds) {
            val module = LearningContentRepository.getModule(modId)
            assertTrue("${modId} lessons must be >= 10, got ${module.lessons.size}", module.lessons.size >= 10)
            assertTrue("${modId} worked examples must be >= 6, got ${module.workedExamples.size}", module.workedExamples.size >= 6)

            // Check no disallowed Latin words in lessons and worked examples.
            module.lessons.forEach { lesson ->
                assertTrue("${modId}/${lesson.id} title blank", lesson.title.isNotBlank())
                assertTrue("${modId}/${lesson.id} gradeLabel missing", !lesson.gradeLabel.isNullOrBlank())
                val offenders = findDisallowedLatin(lesson.title + " " + lesson.explanation + " " + lesson.formula.orEmpty())
                assertTrue("Disallowed Latin in ${modId}/${lesson.id}: $offenders", offenders.isEmpty())
            }
            module.workedExamples.forEach { ex ->
                val offenders = findDisallowedLatin(ex.title + " " + ex.problem + " " + ex.finalAnswer)
                assertTrue("Disallowed Latin in example ${modId}/${ex.id}: $offenders", offenders.isEmpty())
            }

            // Verify 40 templates with exact 16 Easy / 14 Medium / 10 Hard balance.
            val templates = Phase8PracticeTemplates.templatesFor(modId)
            assertEquals("$modId template count", 40, templates.size)
            assertEquals("$modId EASY", 16, templates.count { it.difficulty == DifficultyLevel.EASY })
            assertEquals("$modId MEDIUM", 14, templates.count { it.difficulty == DifficultyLevel.MEDIUM })
            assertEquals("$modId HARD", 10, templates.count { it.difficulty == DifficultyLevel.HARD })

            // Generate 200 samples per template and validate options & uniqueness.
            for (t in templates) {
                val uniquePrompts = mutableSetOf<String>()
                repeat(200) {
                    val q = t.generator(rng)
                    assertTrue("${t.id} prompt blank", q.prompt.isNotBlank())
                    assertTrue("${t.id} must have >= 3 options", q.options.size >= 3)
                    assertEquals("${t.id} options must be distinct: ${q.options}", q.options.size, q.options.toSet().size)
                    assertTrue("${t.id} valid answer index", q.correctOptionIndex in q.options.indices)
                    uniquePrompts.add("${q.prompt}|${q.mathExpression.orEmpty()}|${q.semanticFingerprint}")
                }
                if (uniquePrompts.size < 60) {
                    lowDiversityReport.add("${modId.wireId}/${t.id}: ${uniquePrompts.size}/200")
                }
            }
        }

        // Report diversity transparently for build log inspection.
        if (lowDiversityReport.isNotEmpty()) {
            println("LOW_DIVERSITY_TEMPLATES (<60/200): ${lowDiversityReport.joinToString(", ")}")
        }
    }

    @Test
    fun formulaNotebookIndexesEveryLessonFormulaAcrossAll42Modules() {
        val entries = FormulaIndexBuilder.buildAll()
        assertTrue("FormulaNotebook must contain formulas", entries.size > 40)

        val indexedFormulasByLesson = entries
            .filter { it.lessonId != null }
            .map { "${it.sectionId.name}_${it.lessonId}" to it.formula.trim() }
            .toMap()

        val allModules = LearningContentRepository.allModules()
        assertEquals(42, allModules.size)

        for (module in allModules) {
            val sec = SectionCatalog.allSections.firstOrNull {
                SectionCatalog.learningModuleIdFor(it.id) == module.id
            }
            assertNotNull("Section missing for module ${module.id}", sec)
            for (lesson in module.lessons) {
                val rawFormula = lesson.formula?.trim().orEmpty()
                if (rawFormula.isNotBlank()) {
                    val key = "${sec!!.id.name}_${lesson.id}"
                    assertEquals(
                        "Lesson formula missing or mismatched in FormulaNotebook for $key",
                        rawFormula,
                        indexedFormulasByLesson[key]
                    )
                }
            }
        }

        entries.forEach { entry ->
            val offenders = findDisallowedLatin(entry.title + " " + entry.formula)
            assertTrue("Disallowed Latin in FormulaEntry ${entry.id}: $offenders", offenders.isEmpty())
        }
    }
}
