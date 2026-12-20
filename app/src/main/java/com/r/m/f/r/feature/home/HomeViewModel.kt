package com.r.m.f.r.feature.home

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(newQuery: String) {
        val filtered = SectionCatalog.filterSections(newQuery)
        _uiState.update { state ->
            state.copy(
                searchQuery = newQuery,
                sections = filtered
            )
        }
    }

    fun clearSearch() {
        onSearchQueryChange("")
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
