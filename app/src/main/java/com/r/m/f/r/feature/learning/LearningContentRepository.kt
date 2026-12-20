package com.r.m.f.r.feature.learning

import com.r.m.f.r.feature.learning.content.DecimalsContent
import com.r.m.f.r.feature.learning.content.FractionsContent
import com.r.m.f.r.feature.learning.content.PercentageContent
import com.r.m.f.r.feature.learning.content.Phase8ContentPart1
import com.r.m.f.r.feature.learning.content.Phase8ContentPart2
import com.r.m.f.r.feature.learning.content.RatioContent

object LearningContentRepository {

    private val modulesById: Map<LearningModuleId, EducationalModule> = mapOf(
        LearningModuleId.FRACTIONS to FractionsContent.module,
        LearningModuleId.DECIMALS to DecimalsContent.module,
        LearningModuleId.RATIO to RatioContent.module,
        LearningModuleId.PERCENTAGE to PercentageContent.module,
        LearningModuleId.POWERS_ROOTS to Phase8ContentPart1.powersAndRoots,
        LearningModuleId.INTEGERS_RATIONALS to Phase8ContentPart1.integersAndRationals,
        LearningModuleId.ALGEBRA_EQUATIONS to Phase8ContentPart1.algebraAndEquations,
        LearningModuleId.PATTERNS_SEQUENCES to Phase8ContentPart1.patternsAndSequences,
        LearningModuleId.LINES_ANGLES_TRIANGLES to Phase8ContentPart2.linesAnglesTriangles,
        LearningModuleId.COORDINATE_GRAPHS to Phase8ContentPart2.coordinateGraphs,
        LearningModuleId.STATISTICS_PROBABILITY to Phase8ContentPart2.statisticsProbability,
        LearningModuleId.SETS_NUMBER_SYSTEMS to Phase8ContentPart2.setsNumberSystems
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
        Phase8ContentPart1.algebraAndEquations,
        Phase8ContentPart1.patternsAndSequences,
        Phase8ContentPart2.linesAnglesTriangles,
        Phase8ContentPart2.coordinateGraphs,
        Phase8ContentPart2.statisticsProbability,
        Phase8ContentPart2.setsNumberSystems
    )
}
