package com.r.m.f.r.feature.learning

enum class EducationalLevel(val labelFa: String) {
    PRIMARY("دبستان"),
    LOWER_SECONDARY("متوسطه اول"),
    ELEMENTARY_AND_LOWER_SECONDARY("دبستان و متوسطه اول")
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
    SETS_NUMBER_SYSTEMS("sets_number_systems"),
    PRIMARY_COUNTING_100("primary_counting_100"),
    PRIMARY_ADD_SUB("primary_add_sub"),
    PRIMARY_MULT_DIV("primary_mult_div"),
    PRIMARY_CLOCK_TIME_CALENDAR("primary_clock_time_calendar"),
    PRIMARY_MONEY_SHOPPING("primary_money_shopping"),
    PRIMARY_SHAPES_SYMMETRY("primary_shapes_symmetry"),
    PRIMARY_MEASUREMENT_UNITS("primary_measurement_units"),
    PRIMARY_PERIMETER_AREA_VOLUME("primary_perimeter_area_volume"),
    PRIMARY_ROUNDING_ESTIMATION("primary_rounding_estimation"),
    PRIMARY_CHARTS_DATA("primary_charts_data"),
    PRIMARY_PATTERNS("primary_patterns"),
    PRIMARY_PROBLEM_SOLVING("primary_problem_solving"),
    MIDDLE_VECTORS("middle_vectors"),
    MIDDLE_CONGRUENCE_SIMILARITY("middle_congruence_similarity"),
    MIDDLE_POLYGONS_ANGLES("middle_polygons_angles"),
    MIDDLE_CIRCLE_ANGLES("middle_circle_angles"),
    MIDDLE_SOLID_VOLUME_SURFACE("middle_solid_volume_surface"),
    MIDDLE_ALGEBRA_IDENTITIES("middle_algebra_identities"),
    MIDDLE_ALGEBRAIC_FRACTIONS("middle_algebraic_fractions"),
    MIDDLE_INEQUALITIES_INTERVALS("middle_inequalities_intervals"),
    MIDDLE_LINEAR_SYSTEMS("middle_linear_systems"),
    MIDDLE_ROOTS_RATIONAL_POWERS("middle_roots_rational_powers"),
    MIDDLE_IRRATIONAL_REALS("middle_irrational_reals"),
    MIDDLE_GEOMETRIC_PROOF("middle_geometric_proof"),
    MIDDLE_FUNCTIONS_GRAPHS("middle_functions_graphs"),
    PRIMARY_FRACTIONS_BEGINNERS("primary_fractions_beginners"),
    PRIMARY_VOLUME_UNIT_CUBES("primary_volume_unit_cubes"),
    MIDDLE_PROBLEM_SOLVING_REASONING("middle_problem_solving_reasoning"),
    MIDDLE_TRANSFORMATIONS("middle_transformations"),
    MIDDLE_COUNTING_PROB_EXT("middle_counting_prob_ext");

    val isPhase8Module: Boolean
        get() = ordinal >= POWERS_ROOTS.ordinal

    val isPrimaryKidsModule: Boolean
        get() = this in PRIMARY_KIDS_MODULES

    val isPhase6V6Module: Boolean
        get() = ordinal >= PRIMARY_COUNTING_100.ordinal

    companion object {
        private val PRIMARY_KIDS_MODULES: Set<LearningModuleId> = setOf(
            PRIMARY_COUNTING_100,
            PRIMARY_ADD_SUB,
            PRIMARY_MULT_DIV,
            PRIMARY_CLOCK_TIME_CALENDAR,
            PRIMARY_MONEY_SHOPPING,
            PRIMARY_SHAPES_SYMMETRY,
            PRIMARY_MEASUREMENT_UNITS,
            PRIMARY_PERIMETER_AREA_VOLUME,
            PRIMARY_ROUNDING_ESTIMATION,
            PRIMARY_CHARTS_DATA,
            PRIMARY_PATTERNS,
            PRIMARY_PROBLEM_SOLVING,
            PRIMARY_FRACTIONS_BEGINNERS,
            PRIMARY_VOLUME_UNIT_CUBES
        )

        fun fromWireId(id: String?): LearningModuleId? =
            entries.firstOrNull { it.wireId == id }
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

    data class FractionNumberLineSpec(
        val numerator: Int,
        val denominator: Int,
        val maxWhole: Int = 2,
        val label: String = ""
    ) : VisualSpec

    data class FractionOfAmountSpec(
        val numerator: Int,
        val denominator: Int,
        val totalAmount: Int,
        val label: String = ""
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

    data class DecimalRoundingSpec(
        val original: String,
        val rounded: String,
        val targetPlaceLabel: String,
        val decidingDigit: Int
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

    data class InverseProportionBarSpec(
        val workers1: Int,
        val days1: Int,
        val workers2: Int,
        val days2: Int,
        val label: String = ""
    ) : VisualSpec

    data class ScaleMapDiagramSpec(
        val mapCm: Int,
        val realMeters: Int,
        val scalePerCm: Int,
        val label: String = ""
    ) : VisualSpec

    data class PercentageGridSpec(
        val percent: Int,
        val label: String
    ) : VisualSpec

    data class PercentPieChartSpec(
        val slices: List<Pair<String, Int>>,
        val label: String = ""
    ) : VisualSpec

    data class PercentChangeBarSpec(
        val oldValue: Int,
        val newValue: Int,
        val label: String = ""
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

    data class AlgebraTilesSpec(
        val xCount: Int,
        val unitCount: Int,
        val negXCount: Int = 0,
        val negUnitCount: Int = 0,
        val label: String = ""
    ) : VisualSpec

    data class EquationStepsSpec(
        val steps: List<Pair<String, String>>,
        val label: String = ""
    ) : VisualSpec

    data class FiguralPatternSpec(
        val stageCounts: List<Int>,
        val shapeKind: String,
        val label: String = ""
    ) : VisualSpec

    data class SequenceDifferenceSpec(
        val terms: List<Int>,
        val differences: List<Int>,
        val isGeometric: Boolean = false,
        val label: String = ""
    ) : VisualSpec

    data class AngleDiagramSpec(
        val degrees: Int,
        val label: String
    ) : VisualSpec

    data class CoordinatePointSpec(
        val points: List<Pair<Int, Int>>,
        val label: String
    ) : VisualSpec

    data class ParallelTransversalSpec(
        val acuteDegrees: Int,
        val label: String = ""
    ) : VisualSpec

    data class TriangleDiagramSpec(
        val angleA: Int,
        val angleB: Int,
        val angleC: Int,
        val showExterior: Boolean = false,
        val label: String = ""
    ) : VisualSpec

    data class RightTrianglePythagorasSpec(
        val legA: Int,
        val legB: Int,
        val hypLabel: String,
        val label: String = ""
    ) : VisualSpec

    data class LinearGraphSpec(
        val slopeNum: Int,
        val slopeDen: Int,
        val intercept: Int,
        val highlightPoints: List<Pair<Int, Int>> = emptyList(),
        val label: String = ""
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

    data class FrequencyTableSpec(
        val rows: List<Triple<String, Int, Int>>,
        val label: String = ""
    ) : VisualSpec

    data class ProbabilitySpinnerSpec(
        val sectors: List<Pair<String, Int>>,
        val label: String = ""
    ) : VisualSpec

    data class NumberSystemNestedSpec(
        val highlightValue: String,
        val highlightSystem: String,
        val label: String = ""
    ) : VisualSpec

    data class SetOperationVennSpec(
        val onlyA: List<String>,
        val both: List<String>,
        val onlyB: List<String>,
        val operation: String,
        val label: String = ""
    ) : VisualSpec

    data class ObjectGroupCountSpec(
        val count: Int,
        val groupSize: Int = 10,
        val itemKind: String = "star",
        val label: String = ""
    ) : VisualSpec

    data class TenBlocksSpec(
        val hundreds: Int = 0,
        val tens: Int,
        val ones: Int,
        val label: String = ""
    ) : VisualSpec

    data class FrogHopLineSpec(
        val start: Int,
        val step: Int,
        val hops: Int,
        val maxVal: Int = 30,
        val label: String = ""
    ) : VisualSpec

    data class ColumnArithmeticSpec(
        val top: Int,
        val bottom: Int,
        val operator: String,
        val showCarryBorrow: Boolean = true,
        val label: String = ""
    ) : VisualSpec

    data class DotArraySpec(
        val rows: Int,
        val cols: Int,
        val highlightGroups: Boolean = false,
        val label: String = ""
    ) : VisualSpec

    data class EqualSharingSpec(
        val total: Int,
        val groups: Int,
        val label: String = ""
    ) : VisualSpec

    data class AnalogClockSpec(
        val hour: Int,
        val minute: Int,
        val label: String = ""
    ) : VisualSpec

    data class CoinBagSpec(
        val amounts: List<Int>,
        val label: String = ""
    ) : VisualSpec

    data class ShapeSymmetrySpec(
        val shapeKind: String,
        val symmetryLines: Int = 1,
        val label: String = ""
    ) : VisualSpec

    data class RulerMeasureSpec(
        val valueCm: Double,
        val maxCm: Int = 12,
        val label: String = ""
    ) : VisualSpec

    data class RectangleGridAreaSpec(
        val width: Int,
        val height: Int,
        val showPerimeter: Boolean = true,
        val label: String = ""
    ) : VisualSpec

    data class VectorArrowSpec(
        val dx: Int,
        val dy: Int,
        val startX: Int = 0,
        val startY: Int = 0,
        val label: String = ""
    ) : VisualSpec

    data class CircleArcAngleSpec(
        val centralDegrees: Int,
        val showInscribed: Boolean = true,
        val label: String = ""
    ) : VisualSpec

    data class IntervalLineSpec(
        val minBound: Int,
        val maxBound: Int,
        val includeMin: Boolean = true,
        val includeMax: Boolean = false,
        val label: String = ""
    ) : VisualSpec

    data class SolidShapeSpec(
        val solidKind: String,
        val dimA: Int,
        val dimB: Int,
        val dimC: Int = 0,
        val label: String = ""
    ) : VisualSpec

    data class DualLineSystemSpec(
        val a1: Int,
        val b1: Int,
        val c1: Int,
        val a2: Int,
        val b2: Int,
        val c2: Int,
        val intersectX: Int,
        val intersectY: Int,
        val label: String = ""
    ) : VisualSpec

    data class PizzaFractionSpec(
        val slices: Int,
        val shaded: Int,
        val isBar: Boolean = false,
        val label: String = ""
    ) : VisualSpec

    data class UnitCubeCuboidSpec(
        val length: Int,
        val width: Int,
        val height: Int,
        val label: String = ""
    ) : VisualSpec

    data class TransformPlaneSpec(
        val transformKind: String,
        val px: Int,
        val py: Int,
        val qx: Int,
        val qy: Int,
        val label: String = ""
    ) : VisualSpec

    data class TreeDiagramSpec(
        val branchA: Int,
        val branchB: Int,
        val labelA: String = "مرحله ۱",
        val labelB: String = "مرحله ۲",
        val caption: String = ""
    ) : VisualSpec
}

data class LessonMiniCheck(
    val id: String,
    val prompt: String,
    val mathExpression: String? = null,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanation: String
)

data class LessonItem(
    val id: String,
    val title: String,
    val explanation: String,
    val formula: String? = null,
    val visual: VisualSpec? = null,
    val keyPoint: String? = null,
    val gradeLabel: String? = null,
    val commonMistake: String? = null,
    val realLifeUse: String? = null,
    val miniChecks: List<LessonMiniCheck> = emptyList()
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
    val questions: List<PracticeQuestion>
)
