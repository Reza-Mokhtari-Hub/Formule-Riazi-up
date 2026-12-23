package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.learning.LearningModuleId

object Phase8PracticeTemplates {
    fun templatesFor(moduleId: LearningModuleId): List<QuestionTemplate> = when (moduleId) {
        LearningModuleId.FRACTIONS -> Phase4TemplatesPart1.fractionsTemplates + Phase4ExtraTemplatesPart1.extraFractionsTemplates
        LearningModuleId.DECIMALS -> Phase4TemplatesPart1.decimalsTemplates + Phase4ExtraTemplatesPart1.extraDecimalsTemplates
        LearningModuleId.RATIO -> Phase4TemplatesPart2.ratioTemplates + Phase4ExtraTemplatesPart2.extraRatioTemplates
        LearningModuleId.PERCENTAGE -> Phase4TemplatesPart2.percentageTemplates + Phase4ExtraTemplatesPart2.extraPercentageTemplates
        LearningModuleId.POWERS_ROOTS -> Phase8TemplatesM21M22.powersRootsTemplates
        LearningModuleId.INTEGERS_RATIONALS -> Phase8TemplatesM21M22.integersRationalsTemplates
        LearningModuleId.ALGEBRA_EQUATIONS -> Phase8TemplatesM23M24.algebraEquationsTemplates + Phase4ExtraTemplatesPart3.extraAlgebraTemplates
        LearningModuleId.PATTERNS_SEQUENCES -> Phase8TemplatesM23M24.patternsSequencesTemplates + Phase4ExtraTemplatesPart3.extraPatternsTemplates
        LearningModuleId.LINES_ANGLES_TRIANGLES -> Phase8TemplatesM25M26.linesAnglesTrianglesTemplates + Phase4ExtraTemplatesPart4.extraLinesAnglesTrianglesTemplates
        LearningModuleId.COORDINATE_GRAPHS -> Phase8TemplatesM25M26.coordinateGraphsTemplates + Phase4ExtraTemplatesPart4.extraCoordinateGraphsTemplates
        LearningModuleId.STATISTICS_PROBABILITY -> Phase8TemplatesM27M28.statisticsProbabilityTemplates + Phase4ExtraTemplatesPart5.extraStatisticsProbabilityTemplates
        LearningModuleId.SETS_NUMBER_SYSTEMS -> Phase8TemplatesM27M28.setsNumberSystemsTemplates + Phase4ExtraTemplatesPart5.extraSetsNumberSystemsTemplates
        LearningModuleId.PRIMARY_COUNTING_100 -> PrimaryP1CountingTemplates.templates
        LearningModuleId.PRIMARY_ADD_SUB -> PrimaryP2AddSubTemplates.templates
        LearningModuleId.PRIMARY_MULT_DIV -> PrimaryP3MultDivTemplates.templates
        LearningModuleId.PRIMARY_CLOCK_TIME_CALENDAR -> PrimaryP4ToP6Templates.p4Templates
        LearningModuleId.PRIMARY_MONEY_SHOPPING -> PrimaryP4ToP6Templates.p5Templates
        LearningModuleId.PRIMARY_SHAPES_SYMMETRY -> PrimaryP4ToP6Templates.p6Templates
        LearningModuleId.PRIMARY_MEASUREMENT_UNITS -> PrimaryP7ToP9Templates.p7Templates
        LearningModuleId.PRIMARY_PERIMETER_AREA_VOLUME -> PrimaryP7ToP9Templates.p8Templates
        LearningModuleId.PRIMARY_ROUNDING_ESTIMATION -> PrimaryP7ToP9Templates.p9Templates
        LearningModuleId.PRIMARY_CHARTS_DATA -> PrimaryP10ToP12Templates.p10Templates
        LearningModuleId.PRIMARY_PATTERNS -> PrimaryP10ToP12Templates.p11Templates
        LearningModuleId.PRIMARY_PROBLEM_SOLVING -> PrimaryP10ToP12Templates.p12Templates
        LearningModuleId.MIDDLE_VECTORS -> MiddleM1ToM4Templates.m1Templates
        LearningModuleId.MIDDLE_CONGRUENCE_SIMILARITY -> MiddleM1ToM4Templates.m2Templates
        LearningModuleId.MIDDLE_POLYGONS_ANGLES -> MiddleM1ToM4Templates.m3Templates
        LearningModuleId.MIDDLE_CIRCLE_ANGLES -> MiddleM1ToM4Templates.m4Templates
        LearningModuleId.MIDDLE_SOLID_VOLUME_SURFACE -> MiddleM5ToM8Templates.m5Templates
        LearningModuleId.MIDDLE_ALGEBRA_IDENTITIES -> MiddleM5ToM8Templates.m6Templates
        LearningModuleId.MIDDLE_ALGEBRAIC_FRACTIONS -> MiddleM5ToM8Templates.m7Templates
        LearningModuleId.MIDDLE_INEQUALITIES_INTERVALS -> MiddleM5ToM8Templates.m8Templates
        LearningModuleId.MIDDLE_LINEAR_SYSTEMS -> MiddleM9ToM11Templates.m9Templates
        LearningModuleId.MIDDLE_ROOTS_RATIONAL_POWERS -> MiddleM9ToM11Templates.m10Templates
        LearningModuleId.MIDDLE_IRRATIONAL_REALS -> MiddleM9ToM11Templates.m11Templates
        LearningModuleId.MIDDLE_GEOMETRIC_PROOF -> MiddleM12ToFnTemplates.m12Templates
        LearningModuleId.MIDDLE_FUNCTIONS_GRAPHS -> MiddleM12ToFnTemplates.fnTemplates
        LearningModuleId.PRIMARY_FRACTIONS_BEGINNERS -> GapFillG1ToG3Templates.g1FractionsBeginnersTemplates
        LearningModuleId.PRIMARY_VOLUME_UNIT_CUBES -> GapFillG1ToG3Templates.g2VolumeUnitCubesTemplates
        LearningModuleId.MIDDLE_PROBLEM_SOLVING_REASONING -> GapFillG1ToG3Templates.g3ReasoningTemplates
        LearningModuleId.MIDDLE_TRANSFORMATIONS -> GapFillG4G5Templates.g4TransformationsTemplates
        LearningModuleId.MIDDLE_COUNTING_PROB_EXT -> GapFillG4G5Templates.g5CountingProbTemplates
    }
}
