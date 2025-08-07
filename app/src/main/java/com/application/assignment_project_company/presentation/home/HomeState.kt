package com.application.assignment_project_company.presentation.home

import androidx.paging.PagingData
import com.application.assignment_project_company.domain.model.Movie
import kotlinx.coroutines.flow.Flow

/**
 * @Author: Umer Dev
 * @Created: 06/08/2025
 * @File: HomeState.kt
 */
data class HomeState(
    val category: String = "",
    val isLoading: Boolean = false,
    val movies: Flow<PagingData<Movie>>? = null
)