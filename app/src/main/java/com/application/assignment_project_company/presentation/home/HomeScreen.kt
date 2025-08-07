package com.application.assignment_project_company.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import coil.request.ImageRequest
import coil.size.Size
import com.application.assignment_project_company.data.remote.MovieApi
import com.application.assignment_project_company.domain.model.Movie
import com.application.assignment_project_company.presentation.common.EmptyScreen
import com.application.assignment_project_company.presentation.common.MovieCardShimmerEffect

/**
 * @Author: Umer Dev
 * @Created: 06/08/2025
 * @File: HomeScreen.kt
 */
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    navigateToSearch: () -> Unit,
    navigateToDetails: (Movie) -> Unit
) {
    val state by viewModel.state
    val movieItems = state.movies?.collectAsLazyPagingItems()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // Top App Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(Color.Black)
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "MOVIE",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.align(Alignment.Center)
            )

            Icon(
                imageVector = Icons.Rounded.Search,
                contentDescription = "Search Icon",
                tint = Color.Red,
                modifier = Modifier
                    .size(28.dp)
                    .align(Alignment.CenterEnd)
                    .clickable { navigateToSearch() }
            )
        }

        // Movie List or Progress/Empty/Error
        if (movieItems != null) {
            MovieList(
                movieList = movieItems,
                onClick = navigateToDetails
            )
        } else {
            // Initial loading or error handling fallback
            ShimmerEffect()
        }
    }
}


@Composable
fun MovieList(
    modifier: Modifier = Modifier,
    movieList: LazyPagingItems<Movie>,
    onClick: (Movie) -> Unit
) {
    when {
        movieList.loadState.refresh is LoadState.Loading -> {
            ShimmerEffect()
        }

        movieList.loadState.refresh is LoadState.Error -> {
            val e = movieList.loadState.refresh as LoadState.Error
            EmptyScreen(error = e)
        }

        else -> {
            LazyColumn(
                modifier = modifier.fillMaxSize()
            ) {
                items(
                    count = movieList.itemCount,
                ) { index ->
                    movieList[index]?.let { movie ->
                        MovieCard(movie = movie, onClick = { onClick(movie) })
                    }
                }
            }
        }
    }
}


@Composable
fun MovieCard(modifier: Modifier = Modifier,
              movie: Movie,
              onClick: (() -> Unit)? = null
) {

    val context = LocalContext.current

    Box(modifier = modifier.fillMaxWidth()
        .height(250.dp)
        .clickable { onClick?.invoke() })
    {
        AsyncImage(
            modifier = Modifier
                .fillMaxSize(),
            model = ImageRequest.Builder(context).data(MovieApi.IMAGE_BASE_URL + movie.backdrop_path)
                .size(Size.ORIGINAL)
                .build(),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
    }

}


@Composable
fun handlePagingResult(movies: LazyPagingItems<Movie>): Boolean {
    val loadState = movies.loadState
    val error = when {
        loadState.refresh is LoadState.Error -> loadState.refresh as LoadState.Error
        loadState.prepend is LoadState.Error -> loadState.prepend as LoadState.Error
        loadState.append is LoadState.Error -> loadState.append as LoadState.Error
        else -> null
    }

    return when {
        loadState.refresh is LoadState.Loading -> {
            ShimmerEffect()
            false
        }

        error != null -> {
            EmptyScreen(error = error)
            false
        }

        else -> {
            true
        }
    }
}

@Composable
fun ShimmerEffect() {
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        repeat(10) {
            MovieCardShimmerEffect(
                modifier = Modifier.padding(horizontal = 24.dp)
            )
        }
    }
}