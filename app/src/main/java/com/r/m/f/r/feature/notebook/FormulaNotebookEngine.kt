package com.r.m.f.r.feature.notebook

import android.content.Context
import com.r.m.f.r.feature.home.SearchNormalizer
import com.r.m.f.r.feature.home.SectionCatalog
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.learning.LearningContentRepository
import com.r.m.f.r.feature.learning.LearningModuleId

data class FormulaEntry(
    val id: String,
    val title: String,
    val formula: String,
    val example: String,
    val category: String,
    val gradeLabel: String,
    val gradeBand: String,
    val sectionId: SectionId,
    val sectionTitle: String,
    val lessonId: String? = null
)

object FormulaIndexBuilder {

    private fun gradeBandOf(gradeLabel: String): String = when {
        gradeLabel.contains("اول") || gradeLabel.contains("دوم") || gradeLabel.contains("سوم") -> "۱ تا ۳"
        gradeLabel.contains("چهارم") || gradeLabel.contains("پنجم") || gradeLabel.contains("ششم") -> "۴ تا ۶"
        gradeLabel.contains("هفتم") || gradeLabel.contains("هشتم") || gradeLabel.contains("نهم") -> "۷ تا ۹"
        else -> "عمومی"
    }

    private fun sectionIdForModule(moduleId: LearningModuleId): SectionId? =
        SectionCatalog.allSections.firstOrNull { SectionCatalog.learningModuleIdFor(it.id) == moduleId }?.id

    /**
     * Dynamically builds the unified Formula Notebook from every non-blank LessonItem.formula
     * across ALL learning modules plus key formulas from the reference sections.
     */
    fun buildAll(): List<FormulaEntry> {
        val out = mutableListOf<FormulaEntry>()
        for (module in LearningContentRepository.allModules()) {
            val secId = sectionIdForModule(module.id) ?: continue
            val secTitle = SectionCatalog.sectionById(secId)?.title ?: module.title
            for (lesson in module.lessons) {
                val f = lesson.formula?.trim().orEmpty()
                if (f.isBlank()) continue
                val gLabel = lesson.gradeLabel?.takeIf { it.isNotBlank() } ?: module.educationalLevel.labelFa
                val shortExample = lesson.miniChecks.firstOrNull()?.let { mc ->
                    mc.mathExpression?.takeIf { it.isNotBlank() } ?: mc.prompt
                } ?: lesson.keyPoint ?: lesson.explanation.take(72)
                out.add(
                    FormulaEntry(
                        id = "lesson_${module.id.wireId}_${lesson.id}",
                        title = lesson.title,
                        formula = f,
                        example = shortExample,
                        category = module.topicCategory,
                        gradeLabel = gLabel,
                        gradeBand = gradeBandOf(gLabel),
                        sectionId = secId,
                        sectionTitle = secTitle,
                        lessonId = lesson.id
                    )
                )
            }
        }
        // Key formulas from reference/tool sections (dynamically linked to their sections).
        out.addAll(referenceFormulas())
        return out
    }

    private fun referenceFormulas(): List<FormulaEntry> = listOf(
        FormulaEntry("ref_geo_rect_p", "محیط مستطیل", "2 × (طول + عرض)", "مستطیل ۵ و ۳ ← محیط ۱۶", "هندسه و اندازه‌گیری", "پایه چهارم تا نهم", "۴ تا ۶", SectionId.LEVEL_1, "فرمول انواع شکل"),
        FormulaEntry("ref_geo_rect_a", "مساحت مستطیل", "طول × عرض", "مستطیل ۵ و ۳ ← مساحت ۱۵", "هندسه و اندازه‌گیری", "پایه چهارم تا نهم", "۴ تا ۶", SectionId.LEVEL_1, "فرمول انواع شکل"),
        FormulaEntry("ref_geo_tri_a", "مساحت مثلث", "{frac:قاعده × ارتفاع|2}", "قاعده ۶ و ارتفاع ۴ ← مساحت ۱۲", "هندسه و اندازه‌گیری", "پایه پنجم تا نهم", "۴ تا ۶", SectionId.LEVEL_1, "فرمول انواع شکل"),
        FormulaEntry("ref_geo_cir_p", "محیط دایره", "2πr  یا  πd", "شعاع ۳ با π≈۳ ← محیط ۱۸", "هندسه و اندازه‌گیری", "پایه ششم تا نهم", "۴ تا ۶", SectionId.LEVEL_1, "فرمول انواع شکل"),
        FormulaEntry("ref_geo_cir_a", "مساحت دایره", "π{pow:r|2}", "شعاع ۳ با π≈۳ ← مساحت ۲۷", "هندسه و اندازه‌گیری", "پایه ششم تا نهم", "۴ تا ۶", SectionId.LEVEL_1, "فرمول انواع شکل"),
        FormulaEntry("ref_div_3", "بخش‌پذیری بر ۳ و ۹", "جمع رقم‌ها مضرب 3 (یا 9)", "عدد ۲۴۳: ۲+۴+۳=۹ ← بخش‌پذیر", "عدد و عملیات", "پایه چهارم تا هفتم", "۴ تا ۶", SectionId.LEVEL_2, "قانون بخش‌پذیری"),
        FormulaEntry("ref_units_len", "تبدیل طول", "1 کیلومتر = 1000 متر = 100000 سانتی‌متر", "۲ متر = ۲۰۰ سانتی‌متر", "هندسه و اندازه‌گیری", "پایه سوم تا هشتم", "۴ تا ۶", SectionId.LEVEL_3, "واحدهای اندازه‌گیری"),
        FormulaEntry("ref_abs_val", "تعریف قدرمطلق", "|x| = فاصله تا صفر", "|−۷| = ۷  و  |۵| = ۵", "عدد و عملیات", "پایه هفتم تا نهم", "۷ تا ۹", SectionId.LEVEL_4, "قدرمطلق"),
        FormulaEntry("ref_poly_sum", "مجموع زوایای داخلی چندضلعی", "(n − 2) × 180°", "پنج‌ضلعی: ۳×۱۸۰ = ۵۴۰°", "هندسه و اندازه‌گیری", "پایه هفتم و هشتم", "۷ تا ۹", SectionId.LEVEL_11, "خواص چندضلعی‌ها"),
        FormulaEntry("ref_sci_not", "نماد علمی", "a × {pow:10|n}  (1 ≤ a < 10)", "۳۵۰۰ = ۳٫۵ × {pow:10|3}", "عدد و عملیات", "پایه هشتم و نهم", "۷ تا ۹", SectionId.LEVEL_15, "نماد علمی")
    )

    fun filter(
        entries: List<FormulaEntry>,
        query: String,
        selectedCategory: String?,
        selectedGradeBand: String?,
        onlyFavorites: Boolean,
        favorites: Set<String>
    ): List<FormulaEntry> = entries.filter { item ->
        if (onlyFavorites && item.id !in favorites) return@filter false
        if (selectedCategory != null && item.category != selectedCategory) return@filter false
        if (selectedGradeBand != null && item.gradeBand != selectedGradeBand) return@filter false
        if (query.isBlank()) return@filter true
        SearchNormalizer.matches(
            query,
            listOf(item.title, item.formula, item.example, item.category, item.sectionTitle, item.gradeLabel)
        )
    }
}

class FormulaFavoritesStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): Set<String> = prefs.getStringSet(KEY_FAVORITES, emptySet()).orEmpty().toSet()

    fun toggle(id: String): Set<String> {
        val current = load().toMutableSet()
        if (!current.add(id)) current.remove(id)
        prefs.edit().putStringSet(KEY_FAVORITES, current).apply()
        return current
    }

    companion object {
        private const val PREFS_NAME = "formula_notebook_prefs"
        private const val KEY_FAVORITES = "favorite_formula_ids"
    }
}
