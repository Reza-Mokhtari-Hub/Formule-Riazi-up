package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.learning.LearningModuleId

object Phase8PracticeTemplates {
    fun templatesFor(moduleId: LearningModuleId): List<QuestionTemplate> = when (moduleId) {
        LearningModuleId.FRACTIONS -> Phase4TemplatesPart1.fractionsTemplates
        LearningModuleId.DECIMALS -> Phase4TemplatesPart1.decimalsTemplates
        LearningModuleId.RATIO -> Phase4TemplatesPart2.ratioTemplates
        LearningModuleId.PERCENTAGE -> Phase4TemplatesPart2.percentageTemplates
        LearningModuleId.POWERS_ROOTS -> Phase8TemplatesM21M22.powersRootsTemplates
        LearningModuleId.INTEGERS_RATIONALS -> Phase8TemplatesM21M22.integersRationalsTemplates
        LearningModuleId.ALGEBRA_EQUATIONS -> Phase8TemplatesM23M24.algebraEquationsTemplates
        LearningModuleId.PATTERNS_SEQUENCES -> Phase8TemplatesM23M24.patternsSequencesTemplates
        LearningModuleId.LINES_ANGLES_TRIANGLES -> Phase8TemplatesM25M26.linesAnglesTrianglesTemplates
        LearningModuleId.COORDINATE_GRAPHS -> Phase8TemplatesM25M26.coordinateGraphsTemplates
        LearningModuleId.STATISTICS_PROBABILITY -> Phase8TemplatesM27M28.statisticsProbabilityTemplates
        LearningModuleId.SETS_NUMBER_SYSTEMS -> Phase8TemplatesM27M28.setsNumberSystemsTemplates
    }
}
