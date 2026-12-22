package com.r.m.f.r.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.r.m.f.r.core.practice.PracticeHistoryBackend
import com.r.m.f.r.core.settings.AppSettings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun syncProfile(settings: AppSettings) {
        _uiState.update { state ->
            val lastId = SectionId.fromWireName(settings.lastOpenedSectionId)
            val filtered = SectionCatalog.filterSections(
                query = state.searchQuery,
                gradeFilter = state.selectedGradeFilter,
                studentGrade = settings.studentGrade,
                categoryFilter = state.selectedCategory
            )
            state.copy(
                studentGrade = settings.studentGrade,
                studentNickname = settings.studentNickname,
                lastOpenedSectionId = lastId,
                lastOpenedLessonId = settings.lastOpenedLessonId,
                sections = filtered,
                suggestedSection = SectionCatalog.suggestTodaySection(
                    settings.studentGrade,
                    state.sectionProgress
                )
            )
        }
    }

    fun onSearchQueryChange(newQuery: String) {
        _uiState.update { state ->
            state.copy(
                searchQuery = newQuery,
                sections = SectionCatalog.filterSections(
                    query = newQuery,
                    gradeFilter = state.selectedGradeFilter,
                    studentGrade = state.studentGrade,
                    categoryFilter = state.selectedCategory
                ),
                lessonHits = SectionCatalog.searchLessons(newQuery)
            )
        }
    }

    fun clearSearch() {
        onSearchQueryChange("")
    }

    fun onGradeFilterChange(filter: GradeFilter) {
        _uiState.update { state ->
            state.copy(
                selectedGradeFilter = filter,
                sections = SectionCatalog.filterSections(
                    query = state.searchQuery,
                    gradeFilter = filter,
                    studentGrade = state.studentGrade,
                    categoryFilter = state.selectedCategory
                )
            )
        }
    }

    fun onCategoryFilterChange(category: SectionCategory?) {
        _uiState.update { state ->
            state.copy(
                selectedCategory = category,
                sections = SectionCatalog.filterSections(
                    query = state.searchQuery,
                    gradeFilter = state.selectedGradeFilter,
                    studentGrade = state.studentGrade,
                    categoryFilter = category
                )
            )
        }
    }

    fun clearAllFilters() {
        _uiState.update { state ->
            state.copy(
                searchQuery = "",
                selectedGradeFilter = GradeFilter.All,
                selectedCategory = null,
                sections = SectionCatalog.allSections,
                lessonHits = emptyList()
            )
        }
    }

    fun refreshProgressSummary(history: PracticeHistoryBackend) {
        viewModelScope.launch {
            val mistakes = history.getMistakes().size
            val xp = history.getTotalXp()
            val snapshots = history.getAllSectionProgress()
            val progressMap = snapshots.mapValues { (_, snap) -> snap.progressFraction }
            _uiState.update { state ->
                state.copy(
                    mistakeCount = mistakes,
                    totalXp = xp,
                    sectionProgress = progressMap,
                    suggestedSection = SectionCatalog.suggestTodaySection(
                        state.studentGrade,
                        progressMap
                    )
                )
            }
        }
    }

    fun showAbout() {
        _uiState.update { it.copy(isAboutVisible = true) }
    }

    fun hideAbout() {
        _uiState.update { it.copy(isAboutVisible = false) }
    }

    fun showExitDialog() {
        _uiState.update { it.copy(isExitDialogVisible = true) }
    }

    fun hideExitDialog() {
        _uiState.update { it.copy(isExitDialogVisible = false) }
    }
}
