package com.application.assignment_project_company.domain.repository

import androidx.paging.PagingData
import com.application.assignment_project_company.domain.model.Movie
import com.application.assignment_project_company.utils.Resource
import kotlinx.coroutines.flow.Flow

/**
 * @Author: Umer Dev
 * @Created: 06/08/2025
 * @File: MovieListRepository.kt
 */
interface MovieListRepository {

    fun getMovieList(category: String): Flow<PagingData<Movie>>
    fun getSearchMovieList(query: String): Flow<PagingData<Movie>>
}