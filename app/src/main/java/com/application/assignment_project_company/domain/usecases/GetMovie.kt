package com.application.assignment_project_company.domain.usecases

import androidx.paging.PagingData
import com.application.assignment_project_company.domain.model.Movie
import com.application.assignment_project_company.domain.repository.MovieListRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * @Author: Umer Dev
 * @Created: 06/08/2025
 * @File: GetMovie.kt
 */
class GetMovie @Inject constructor(
    private val movieListRepository: MovieListRepository
){
    operator fun invoke(category: String) : Flow<PagingData<Movie>> {
        return movieListRepository.getMovieList(category = category)
    }
}