package com.example.moviehub.data.repository

import com.example.moviehub.data.model.Movie
import com.example.moviehub.data.remote.ApiConstants
import com.example.moviehub.data.remote.MovieApiService
import com.example.moviehub.domain.repository.MovieRepository
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val apiService: MovieApiService
) : MovieRepository {
    
    override suspend fun searchMovies(query: String, page: Int): Result<List<Movie>> {
        return try {
            val response = apiService.searchMovies(ApiConstants.API_KEY, query, page)
            Result.success(response.movies)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getPopularMovies(page: Int): Result<List<Movie>> {
        return try {
            val response = apiService.getPopularMovies(ApiConstants.API_KEY, page)
            Result.success(response.movies)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getMovieDetails(movieId: Int): Result<Movie> {
        return try {
            val movie = apiService.getMovieDetails(movieId, ApiConstants.API_KEY)
            Result.success(movie)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}