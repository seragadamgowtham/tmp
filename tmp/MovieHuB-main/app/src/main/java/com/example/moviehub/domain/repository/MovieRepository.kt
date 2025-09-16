package com.example.moviehub.domain.repository

import com.example.moviehub.data.model.Movie
import com.example.moviehub.data.model.MovieResponse

interface MovieRepository {
    suspend fun searchMovies(query: String, page: Int = 1): Result<List<Movie>>
    suspend fun getPopularMovies(page: Int = 1): Result<List<Movie>>
    suspend fun getMovieDetails(movieId: Int): Result<Movie>
}