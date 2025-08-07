package com.application.assignment_project_company.presentation.search

import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import com.application.assignment_project_company.domain.model.Movie
import kotlinx.coroutines.flow.Flow

/**
 * @Author: Umer Dev
 * @Created: 07/08/2025
 * @File: SearchState.kt
 */
data class SearchState(
    val query: String = "",
    val isLoading: Boolean = false,
    val movies: Flow<PagingData<Movie>>? = null
)

