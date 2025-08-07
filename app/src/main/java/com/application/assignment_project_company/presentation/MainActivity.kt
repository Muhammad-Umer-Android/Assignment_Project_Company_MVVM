package com.application.assignment_project_company.presentation

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.paging.compose.collectAsLazyPagingItems
import com.application.assignment_project_company.domain.model.Movie
import com.application.assignment_project_company.presentation.detail.DetailsScreen
import com.application.assignment_project_company.presentation.home.HomeScreen
import com.application.assignment_project_company.presentation.home.HomeViewModel
import com.application.assignment_project_company.presentation.ui.theme.Assignment_Project_CompanyTheme
import com.application.assignment_project_company.presentation.navgraph.Route
import com.application.assignment_project_company.presentation.search.SearchScreen
import com.google.gson.Gson
import dagger.hilt.android.AndroidEntryPoint
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assignment_Project_CompanyTheme {
                val navController = rememberNavController()

                Scaffold(
                    modifier = Modifier
                        .fillMaxSize()
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Route.Home.route,
                        modifier = Modifier
                            .padding(innerPadding) // ✅ Only here
                    ) {
                        composable(Route.Home.route) {

                            HomeScreen(
                                navigateToSearch = {
                                    navController.navigate(Route.Search.route)
                                },
                                navigateToDetails = { movie ->
                                    val movieJson = Gson().toJson(movie)
                                    val encodedMovie = URLEncoder.encode(
                                        movieJson,
                                        StandardCharsets.UTF_8.toString()
                                    )
                                    navController.navigate("${Route.Details.route}/$encodedMovie")
                                }
                            )
                        }
                        composable(Route.Search.route) {
                            SearchScreen(
                                onMovieClick = { movie ->
                                    val movieJson = Gson().toJson(movie)
                                    val encodedMovie = URLEncoder.encode(
                                        movieJson,
                                        StandardCharsets.UTF_8.toString()
                                    )
                                    navController.navigate("${Route.Details.route}/$encodedMovie")
                                }
                            )
                        }
                        composable(
                            route = "${Route.Details.route}/{movie}",
                            arguments = listOf(navArgument("movie") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val encodedMovie = backStackEntry.arguments?.getString("movie")
                            val movieJson = URLDecoder.decode(encodedMovie, StandardCharsets.UTF_8.toString())
                            val movie = Gson().fromJson(movieJson, Movie::class.java)

                            DetailsScreen(movie = movie)
                        }
                    }
                }
            }

        }
    }
}