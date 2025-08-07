package com.application.assignment_project_company.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.application.assignment_project_company.data.remote.MovieApi
import com.application.assignment_project_company.data.remote.MoviePagingSource
import com.application.assignment_project_company.domain.model.Movie
import com.application.assignment_project_company.domain.repository.MovieListRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * @Author: Umer Dev
 * @Created: 06/08/2025
 * @File: MovieListRepositoryImpl.kt
 */
class MovieListRepositoryImpl @Inject constructor(
    private val movieApi: MovieApi
): MovieListRepository {

    override fun getMovieList(category: String) : Flow<PagingData<Movie>> {
        return Pager(
            config = PagingConfig(pageSize = 20)
            , pagingSourceFactory = {
                MoviePagingSource(movieApi = movieApi, category = category)
            }
        ).flow
    }

    override fun getSearchMovieList(query: String): Flow<PagingData<Movie>> {
        return Pager(
            config = PagingConfig(pageSize = 20)
            , pagingSourceFactory = {
                MoviePagingSource(movieApi = movieApi, query = query)
            }
        ).flow
    }

}