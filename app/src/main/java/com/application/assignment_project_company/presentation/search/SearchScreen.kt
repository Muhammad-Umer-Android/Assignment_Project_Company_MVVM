package com.application.assignment_project_company.presentation.search

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.application.assignment_project_company.domain.model.Movie
import com.application.assignment_project_company.presentation.home.MovieCard
import java.time.format.TextStyle

/**
 * @Author: Umer Dev
 * @Created: 06/08/2025
 * @File: SearchScreen.kt
 */
@Composable
fun SearchScreen(
    viewModel: SearchViewModel = hiltViewModel(),
    onMovieClick: (Movie) -> Unit
) {
    val state by viewModel.state.collectAsState()
    val moviesState = state.movies?.collectAsLazyPagingItems()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp)
    ) {
        // Search Bar
        OutlinedTextField(
            value = state.query,
            onValueChange = { viewModel.onAction(SearchAction.OnQueryChange(it)) },
            placeholder = { Text("Search movies...", color = Color.Gray) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            textStyle = androidx.compose.ui.text.TextStyle(color = Color.White)
        )

        Spacer(Modifier.height(16.dp))

        moviesState?.let { movies ->
            val loadState = movies.loadState

            when {
                loadState.refresh is LoadState.Loading -> {
                    // Show loading when first loading
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Color.Red)
                    }
                }

                loadState.refresh is LoadState.Error -> {
                    val e = loadState.refresh as LoadState.Error
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Error: ${e.error.localizedMessage}",
                            color = Color.Red
                        )
                    }
                }

                else -> {
                    // Show list
                    LazyColumn {
                        items(movies.itemCount) { index ->
                            movies[index]?.let { movie ->
                                MovieCard(movie = movie) { onMovieClick(movie) }
                            }
                        }

                        // Append loading indicator
                        if (loadState.append is LoadState.Loading) {
                            item {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    CircularProgressIndicator(color = Color.Red)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
