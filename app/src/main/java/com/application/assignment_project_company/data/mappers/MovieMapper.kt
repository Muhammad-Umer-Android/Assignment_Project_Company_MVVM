package com.application.assignment_project_company.data.mappers

import com.application.assignment_project_company.data.remote.response.MovieDto
import com.application.assignment_project_company.domain.model.Movie
import kotlin.text.split

/**
 * @Author: Umer Dev
 * @Created: 06/08/2025
 * @File: MovieMapper.kt
 */
fun MovieDto.toMovie(category: String): Movie {
    return Movie(
        adult = adult ?: false,
        backdrop_path = backdrop_path.orEmpty(),
        genre_ids = genre_ids ?: emptyList(),
        id = id ?: 0,
        original_language = original_language.orEmpty(),
        original_title = original_title.orEmpty(),
        overview = overview.orEmpty(),
        popularity = popularity ?: 0.0,
        poster_path = poster_path.orEmpty(),
        release_date = release_date.orEmpty(),
        title = title.orEmpty(),
        video = video ?: false,
        vote_average = vote_average ?: 0.0,
        vote_count = vote_count ?: 0,
        category = category
    )
}

