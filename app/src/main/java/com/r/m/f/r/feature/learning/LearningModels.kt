package com.r.m.f.r.feature.learning

enum class EducationalLevel(val labelFa: String) {
    ELEMENTARY("دبستان"),
    LOWER_SECONDARY("متوسطه اول"),
    ELEMENTARY_AND_LOWER_SECONDARY("دبستان و متوسطه اول")
}

enum class ReviewStatus {
    VERIFIED_WITH_DOMAIN_ENGINE
}

enum class LearningModuleId(val wireId: String) {
    FRACTIONS("fractions"),
    DECIMALS("decimals"),
    RATIO("ratio"),
    PERCENTAGE("percentage"),
    POWERS_ROOTS("powers_roots"),
    INTEGERS_RATIONALS("integers_rationals"),
    ALGEBRA_EQUATIONS("algebra_equations"),
    PATTERNS_SEQUENCES("patterns_sequences"),
    LINES_ANGLES_TRIANGLES("lines_angles_triangles"),
    COORDINATE_GRAPHS("coordinate_graphs"),
    STATISTICS_PROBABILITY("statistics_probability"),
    SETS_NUMBER_SYSTEMS("sets_number_systems");

    val isPhase8Module: Boolean
        get() = ordinal >= POWERS_ROOTS.ordinal

    companion object {
        fun fromWireId(id: String?): LearningModuleId =
            entries.firstOrNull { it.wireId == id } ?: FRACTIONS
    }
}

sealed interface VisualSpec {
    data class FractionBarSpec(
        val numerator: Int,
        val denominator: Int,
        val label: String
    ) : VisualSpec

    data class FractionCompareSpec(
        val leftNum: Int,
        val leftDen: Int,
        val rightNum: Int,
        val rightDen: Int,
        val operator: String
    ) : VisualSpec

    data class DecimalPlaceSpec(
        val number: String,
        val highlightZeroNote: Boolean = false
    ) : VisualSpec

    data class DecimalNumberLineSpec(
        val value: Double,
        val start: Int = 0,
        val end: Int = 2
    ) : VisualSpec

    data class RatioBarSpec(
        val left: Int,
        val right: Int,
        val leftLabel: String,
        val rightLabel: String
    ) : VisualSpec

    data class ProportionTableSpec(
        val topHeader: String,
        val bottomHeader: String,
        val columns: List<Pair<String, String>>
    ) : VisualSpec

    data class PercentageGridSpec(
        val percent: Int,
        val label: String
    ) : VisualSpec

    data class SquareRootBracketSpec(
        val radicand: Long,
        val lowerRoot: Long,
        val upperRoot: Long
    ) : VisualSpec

    data class IntegerNumberLineSpec(
        val value: Int,
        val highlightOpposite: Boolean = true
    ) : VisualSpec

    data class BalanceEquationSpec(
        val leftLabel: String,
        val rightLabel: String,
        val isBalanced: Boolean = true
    ) : VisualSpec

    data class PatternSequenceSpec(
        val counts: List<Int>,
        val label: String
    ) : VisualSpec

    data class AngleDiagramSpec(
        val degrees: Int,
        val label: String
    ) : VisualSpec

    data class CoordinatePointSpec(
        val points: List<Pair<Int, Int>>,
        val label: String
    ) : VisualSpec

    data class BarChartSpec(
        val bars: List<Pair<String, Int>>,
        val label: String
    ) : VisualSpec

    data class VennDiagramSpec(
        val onlyA: List<String>,
        val both: List<String>,
        val onlyB: List<String>,
        val label: String
    ) : VisualSpec
}

data class LessonItem(
    val id: String,
    val title: String,
    val explanation: String,
    val formula: String? = null,
    val visual: VisualSpec? = null,
    val keyPoint: String? = null
)

data class WorkedExample(
    val id: String,
    val title: String,
    val problem: String,
    val steps: List<String>,
    val finalAnswer: String,
    val visual: VisualSpec? = null
)

data class PracticeQuestion(
    val id: String,
    val prompt: String,
    val mathExpression: String? = null,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanation: String,
    val visual: VisualSpec? = null
)

data class EducationalModule(
    val id: LearningModuleId,
    val title: String,
    val description: String,
    val topicCategory: String,
    val educationalLevel: EducationalLevel,
    val curriculumNote: String,
    val keywords: List<String>,
    val learningObjectives: List<String>,
    val rememberNotes: List<String>,
    val lessons: List<LessonItem>,
    val workedExamples: List<WorkedExample>,
    val questions: List<PracticeQuestion>,
    val reviewStatus: ReviewStatus = ReviewStatus.VERIFIED_WITH_DOMAIN_ENGINE
)
