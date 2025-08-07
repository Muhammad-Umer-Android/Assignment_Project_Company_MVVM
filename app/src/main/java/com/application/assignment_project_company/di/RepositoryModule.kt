package com.application.assignment_project_company.di

import com.application.assignment_project_company.data.repository.MovieListRepositoryImpl
import com.application.assignment_project_company.domain.repository.MovieListRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * @Author: Umer Dev
 * @Created: 06/08/2025
 * @File: RepositoryModule.kt
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindMovieListRepository(
        movieListRepositoryImpl: MovieListRepositoryImpl
    ): MovieListRepository

}