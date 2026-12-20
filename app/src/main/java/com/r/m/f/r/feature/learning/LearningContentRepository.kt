package com.r.m.f.r.feature.learning

import com.r.m.f.r.feature.learning.content.DecimalsContent
import com.r.m.f.r.feature.learning.content.FractionsContent
import com.r.m.f.r.feature.learning.content.PercentageContent
import com.r.m.f.r.feature.learning.content.RatioContent

object LearningContentRepository {

    private val modulesById: Map<LearningModuleId, EducationalModule> = mapOf(
        LearningModuleId.FRACTIONS to FractionsContent.module,
        LearningModuleId.DECIMALS to DecimalsContent.module,
        LearningModuleId.RATIO to RatioContent.module,
        LearningModuleId.PERCENTAGE to PercentageContent.module
    )

    fun getModule(id: LearningModuleId): EducationalModule =
        modulesById.getValue(id)

    fun allModules(): List<EducationalModule> = listOf(
        FractionsContent.module,
        DecimalsContent.module,
        RatioContent.module,
        PercentageContent.module
    )
}
