package com.example.moviehub.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.moviehub.ui.screens.details.MovieDetailsScreen
import com.example.moviehub.ui.screens.home.HomeScreen

object AppDestinations {
    const val HOME_ROUTE = "home"
    const val MOVIE_DETAILS_ROUTE = "movie_details"
    const val MOVIE_ID_ARG = "movieId"
    
    fun movieDetailsRoute(movieId: Int): String {
        return "$MOVIE_DETAILS_ROUTE/$movieId"
    }
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = AppDestinations.HOME_ROUTE
    ) {
        composable(AppDestinations.HOME_ROUTE) {
            HomeScreen(onMovieClick = { movieId ->
                navController.navigate(AppDestinations.movieDetailsRoute(movieId))
            })
        }
        
        composable(
            route = "${AppDestinations.MOVIE_DETAILS_ROUTE}/{${AppDestinations.MOVIE_ID_ARG}}",
            arguments = listOf(
                navArgument(AppDestinations.MOVIE_ID_ARG) {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getInt(AppDestinations.MOVIE_ID_ARG) ?: 0
            MovieDetailsScreen(
                movieId = movieId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}