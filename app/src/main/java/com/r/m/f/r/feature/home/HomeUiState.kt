package com.r.m.f.r.feature.home

data class HomeUiState(
    val searchQuery: String = "",
    val selectedGradeFilter: GradeFilter = GradeFilter.All,
    val selectedCategory: SectionCategory? = null,
    val studentGrade: Int = 4,
    val studentNickname: String = "",
    val lastOpenedSectionId: SectionId? = null,
    val lastOpenedLessonId: String? = null,
    val sections: List<MathSection> = SectionCatalog.allSections,
    val lessonHits: List<LessonSearchHit> = emptyList(),
    val isAboutVisible: Boolean = false,
    val isExitDialogVisible: Boolean = false,
    val mistakeCount: Int = 0,
    val totalXp: Int = 0,
    val sectionProgress: Map<SectionId, Float> = emptyMap(),
    val suggestedSection: MathSection? = SectionCatalog.suggestTodaySection(4, emptyMap())
) {
    val isSearching: Boolean
        get() = searchQuery.isNotBlank()

    val hasActiveFilter: Boolean
        get() = selectedGradeFilter != GradeFilter.All || selectedCategory != null

    val isEmptyResult: Boolean
        get() = sections.isEmpty() && lessonHits.isEmpty()

    val lastOpenedSection: MathSection?
        get() = lastOpenedSectionId?.let { SectionCatalog.sectionById(it) }
}
