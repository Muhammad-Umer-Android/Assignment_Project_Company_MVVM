package com.application.assignment_project_company.presentation.home

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.application.assignment_project_company.domain.usecases.GetMovie
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * @Author: Umer Dev
 * @Created: 06/08/2025
 * @File: HomeViewModel.kt
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getMovieUseCase: GetMovie
): ViewModel() {

    var state = mutableStateOf(HomeState())
        private set

    init {
        loadMovies("popular")
    }

//    fun onAction(action: HomeAction) {
//        when (action) {
//            is HomeAction.SelectCategory -> {
//                loadMovies(action.category)
//            }
//            is HomeAction.Refresh -> {
//                loadMovies(state.value.category)
//            }
//        }
//    }

    private fun loadMovies(category: String) {
        state.value = state.value.copy(
            category = category,
            isLoading = true,
            movies = getMovieUseCase(category).cachedIn(viewModelScope)
        )
    }
}

