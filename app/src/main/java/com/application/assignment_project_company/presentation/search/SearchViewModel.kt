package com.application.assignment_project_company.presentation.search

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import androidx.paging.compose.collectAsLazyPagingItems
import com.application.assignment_project_company.domain.usecases.GetMovie
import com.application.assignment_project_company.domain.usecases.GetSearchMovie
import com.application.assignment_project_company.presentation.home.HomeState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * @Author: Umer Dev
 * @Created: 07/08/2025
 * @File: SearchViewModel.kt
 */
@HiltViewModel
class SearchViewModel @Inject constructor(
    private val getSearchMovieUseCase: GetSearchMovie
) : ViewModel() {

    private val _state = MutableStateFlow(SearchState())
    val state: StateFlow<SearchState> = _state

    private var searchJob: Job? = null

    fun onAction(action: SearchAction) {
        when (action) {
            is SearchAction.OnQueryChange -> {
                _state.update { it.copy(query = action.query) }

                // Debounce search
                searchJob?.cancel()
                searchJob = viewModelScope.launch {
                    delay(500) // 0.5 second debounce
                    if (action.query.isNotBlank()) {
                        searchMovies(action.query)
                    }
                }
            }

            SearchAction.Search -> {
                if (_state.value.query.isNotBlank()) {
                    searchMovies(_state.value.query)
                }
            }
        }
    }

    private fun searchMovies(query: String) {
        _state.update { it.copy(isLoading = true) }

        val pagingFlow = getSearchMovieUseCase(query)
            .cachedIn(viewModelScope)

        _state.update {
            it.copy(
                isLoading = false,
                movies = pagingFlow // Store Flow<PagingData<Movie>> here
            )
        }
    }
}

