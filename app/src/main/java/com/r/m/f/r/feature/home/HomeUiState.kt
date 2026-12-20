package com.r.m.f.r.feature.home

data class HomeUiState(
    val searchQuery: String = "",
    val sections: List<MathSection> = SectionCatalog.allSections,
    val isAboutVisible: Boolean = false,
    val isExitDialogVisible: Boolean = false
) {
    val isSearching: Boolean
        get() = searchQuery.isNotBlank()

    val isEmptyResult: Boolean
        get() = sections.isEmpty()
}
