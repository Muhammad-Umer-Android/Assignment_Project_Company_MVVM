package com.application.assignment_project_company.data.remote

import androidx.paging.PagingSource
import androidx.paging.PagingState
import androidx.paging.PagingSource.LoadParams
import androidx.paging.PagingSource.LoadResult
import com.application.assignment_project_company.data.mappers.toMovie
import com.application.assignment_project_company.domain.model.Movie

/**
 * @Author: Umer Dev
 * @Created: 06/08/2025
 * @File: MoviePagingSource.kt
 */
class MoviePagingSource(
    private val movieApi: MovieApi,
    private val category: String? = null,
    private val query: String? = null
) : PagingSource<Int, Movie>() {

    private var totalMoviesCount = 0

    override fun getRefreshKey(state: PagingState<Int, Movie>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.let { page ->
                page.prevKey?.plus(1) ?: page.nextKey?.minus(1)
            }
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Movie> {
        val page = params.key ?: 1
        return try {
            val response = if (!query.isNullOrEmpty()) {
                // Search API
                movieApi.searchMovies(query = query, page = page)
            } else {
                // Normal category listing API
                movieApi.getMoviesList(category = category ?: "popular", page = page)
            }

            val dtoList = response.results
            val mappedMovies = dtoList.map { it.toMovie(category ?: query ?: "") }

            totalMoviesCount += mappedMovies.size

            LoadResult.Page(
                data = mappedMovies,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (mappedMovies.isEmpty() || totalMoviesCount >= (response.total_results ?: 0)) null else page + 1
            )

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}







/*
class MoviePagingSource(
    private val movieApi: MovieApi,
    private val category: String
) : PagingSource<Int, Movie>() {

    private var totalNewsCount = 0

    override fun getRefreshKey(state: PagingState<Int, Movie>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.let { page ->
                page.prevKey?.plus(1) ?: page.nextKey?.minus(1)
            }
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Movie> {
        val page = params.key ?: 1
        return try {
            val response = movieApi.getMoviesList(category = category, page = page)
            val dtoList = response.results
            val mappedArticles = dtoList.map { it.toMovie(category) }

            totalNewsCount += mappedArticles.size

            LoadResult.Page(
                data = mappedArticles,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (mappedArticles.isEmpty() || totalNewsCount >= (response.total_results ?: 0)) null else page + 1
            )

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}*/
