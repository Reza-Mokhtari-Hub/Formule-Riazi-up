package com.r.m.f.r.feature.learning

import com.r.m.f.r.feature.learning.content.AlgebraContent
import com.r.m.f.r.feature.learning.content.CoordinateGraphsContent
import com.r.m.f.r.feature.learning.content.DecimalsContent
import com.r.m.f.r.feature.learning.content.FractionsContent
import com.r.m.f.r.feature.learning.content.LinesAnglesTrianglesContent
import com.r.m.f.r.feature.learning.content.MiddleM1ToM6Content
import com.r.m.f.r.feature.learning.content.MiddleM7ToFnContent
import com.r.m.f.r.feature.learning.content.PatternsContent
import com.r.m.f.r.feature.learning.content.PercentageContent
import com.r.m.f.r.feature.learning.content.Phase8ContentPart1
import com.r.m.f.r.feature.learning.content.PrimaryP1CountingContent
import com.r.m.f.r.feature.learning.content.PrimaryP2AddSubContent
import com.r.m.f.r.feature.learning.content.PrimaryP3MultDivContent
import com.r.m.f.r.feature.learning.content.PrimaryP4ToP6Content
import com.r.m.f.r.feature.learning.content.PrimaryP7ToP12Content
import com.r.m.f.r.feature.learning.content.RatioContent
import com.r.m.f.r.feature.learning.content.SetsNumberSystemsContent
import com.r.m.f.r.feature.learning.content.StatisticsProbabilityContent
import com.r.m.f.r.feature.learning.content.GapFillG1ToG3Content
import com.r.m.f.r.feature.learning.content.GapFillG4G5Content

object LearningContentRepository {

    private val modulesById: Map<LearningModuleId, EducationalModule> = mapOf(
        LearningModuleId.FRACTIONS to FractionsContent.module,
        LearningModuleId.DECIMALS to DecimalsContent.module,
        LearningModuleId.RATIO to RatioContent.module,
        LearningModuleId.PERCENTAGE to PercentageContent.module,
        LearningModuleId.POWERS_ROOTS to Phase8ContentPart1.powersAndRoots,
        LearningModuleId.INTEGERS_RATIONALS to Phase8ContentPart1.integersAndRationals,
        LearningModuleId.ALGEBRA_EQUATIONS to AlgebraContent.module,
        LearningModuleId.PATTERNS_SEQUENCES to PatternsContent.module,
        LearningModuleId.LINES_ANGLES_TRIANGLES to LinesAnglesTrianglesContent.module,
        LearningModuleId.COORDINATE_GRAPHS to CoordinateGraphsContent.module,
        LearningModuleId.STATISTICS_PROBABILITY to StatisticsProbabilityContent.module,
        LearningModuleId.SETS_NUMBER_SYSTEMS to SetsNumberSystemsContent.module,
        LearningModuleId.PRIMARY_COUNTING_100 to PrimaryP1CountingContent.module,
        LearningModuleId.PRIMARY_ADD_SUB to PrimaryP2AddSubContent.module,
        LearningModuleId.PRIMARY_MULT_DIV to PrimaryP3MultDivContent.module,
        LearningModuleId.PRIMARY_CLOCK_TIME_CALENDAR to PrimaryP4ToP6Content.clockTimeCalendar,
        LearningModuleId.PRIMARY_MONEY_SHOPPING to PrimaryP4ToP6Content.moneyShopping,
        LearningModuleId.PRIMARY_SHAPES_SYMMETRY to PrimaryP4ToP6Content.shapesSymmetry,
        LearningModuleId.PRIMARY_MEASUREMENT_UNITS to PrimaryP7ToP12Content.measurementUnits,
        LearningModuleId.PRIMARY_PERIMETER_AREA_VOLUME to PrimaryP7ToP12Content.perimeterAreaVolume,
        LearningModuleId.PRIMARY_ROUNDING_ESTIMATION to PrimaryP7ToP12Content.roundingEstimation,
        LearningModuleId.PRIMARY_CHARTS_DATA to PrimaryP7ToP12Content.chartsData,
        LearningModuleId.PRIMARY_PATTERNS to PrimaryP7ToP12Content.patterns,
        LearningModuleId.PRIMARY_PROBLEM_SOLVING to PrimaryP7ToP12Content.problemSolving,
        LearningModuleId.MIDDLE_VECTORS to MiddleM1ToM6Content.vectors,
        LearningModuleId.MIDDLE_CONGRUENCE_SIMILARITY to MiddleM1ToM6Content.congruenceSimilarity,
        LearningModuleId.MIDDLE_POLYGONS_ANGLES to MiddleM1ToM6Content.polygonsAngles,
        LearningModuleId.MIDDLE_CIRCLE_ANGLES to MiddleM1ToM6Content.circleAngles,
        LearningModuleId.MIDDLE_SOLID_VOLUME_SURFACE to MiddleM1ToM6Content.solidVolumeSurface,
        LearningModuleId.MIDDLE_ALGEBRA_IDENTITIES to MiddleM1ToM6Content.algebraIdentities,
        LearningModuleId.MIDDLE_ALGEBRAIC_FRACTIONS to MiddleM7ToFnContent.algebraicFractions,
        LearningModuleId.MIDDLE_INEQUALITIES_INTERVALS to MiddleM7ToFnContent.inequalitiesIntervals,
        LearningModuleId.MIDDLE_LINEAR_SYSTEMS to MiddleM7ToFnContent.linearSystems,
        LearningModuleId.MIDDLE_ROOTS_RATIONAL_POWERS to MiddleM7ToFnContent.rootsRationalPowers,
        LearningModuleId.MIDDLE_IRRATIONAL_REALS to MiddleM7ToFnContent.irrationalReals,
        LearningModuleId.MIDDLE_GEOMETRIC_PROOF to MiddleM7ToFnContent.geometricProof,
        LearningModuleId.MIDDLE_FUNCTIONS_GRAPHS to MiddleM7ToFnContent.functionsGraphs,
        LearningModuleId.PRIMARY_FRACTIONS_BEGINNERS to GapFillG1ToG3Content.fractionsBeginners,
        LearningModuleId.PRIMARY_VOLUME_UNIT_CUBES to GapFillG1ToG3Content.volumeUnitCubes,
        LearningModuleId.MIDDLE_PROBLEM_SOLVING_REASONING to GapFillG1ToG3Content.problemSolvingReasoning,
        LearningModuleId.MIDDLE_TRANSFORMATIONS to GapFillG4G5Content.transformations,
        LearningModuleId.MIDDLE_COUNTING_PROB_EXT to GapFillG4G5Content.countingProbExt
    )

    fun getModule(id: LearningModuleId): EducationalModule =
        modulesById.getValue(id)

    fun allModules(): List<EducationalModule> = listOf(
        FractionsContent.module,
        DecimalsContent.module,
        RatioContent.module,
        PercentageContent.module,
        Phase8ContentPart1.powersAndRoots,
        Phase8ContentPart1.integersAndRationals,
        AlgebraContent.module,
        PatternsContent.module,
        LinesAnglesTrianglesContent.module,
        CoordinateGraphsContent.module,
        StatisticsProbabilityContent.module,
        SetsNumberSystemsContent.module,
        PrimaryP1CountingContent.module,
        PrimaryP2AddSubContent.module,
        PrimaryP3MultDivContent.module,
        PrimaryP4ToP6Content.clockTimeCalendar,
        PrimaryP4ToP6Content.moneyShopping,
        PrimaryP4ToP6Content.shapesSymmetry,
        PrimaryP7ToP12Content.measurementUnits,
        PrimaryP7ToP12Content.perimeterAreaVolume,
        PrimaryP7ToP12Content.roundingEstimation,
        PrimaryP7ToP12Content.chartsData,
        PrimaryP7ToP12Content.patterns,
        PrimaryP7ToP12Content.problemSolving,
        MiddleM1ToM6Content.vectors,
        MiddleM1ToM6Content.congruenceSimilarity,
        MiddleM1ToM6Content.polygonsAngles,
        MiddleM1ToM6Content.circleAngles,
        MiddleM1ToM6Content.solidVolumeSurface,
        MiddleM1ToM6Content.algebraIdentities,
        MiddleM7ToFnContent.algebraicFractions,
        MiddleM7ToFnContent.inequalitiesIntervals,
        MiddleM7ToFnContent.linearSystems,
        MiddleM7ToFnContent.rootsRationalPowers,
        MiddleM7ToFnContent.irrationalReals,
        MiddleM7ToFnContent.geometricProof,
        MiddleM7ToFnContent.functionsGraphs,
        GapFillG1ToG3Content.fractionsBeginners,
        GapFillG1ToG3Content.volumeUnitCubes,
        GapFillG1ToG3Content.problemSolvingReasoning,
        GapFillG4G5Content.transformations,
        GapFillG4G5Content.countingProbExt
    )
}
