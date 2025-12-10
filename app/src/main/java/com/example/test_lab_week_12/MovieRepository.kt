package com.example.test_lab_week_12

import com.example.test_lab_week_12.api.MovieService
import com.example.test_lab_week_12.model.Movie
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class MovieRepository(private val movieService: MovieService) {

    private val apiKey = "42c797a62a55b21bc698c2a922b620f9"

    fun fetchMovies(): Flow<List<Movie>> = flow {
        emit(movieService.getPopularMovies(apiKey).results)
    }
}
