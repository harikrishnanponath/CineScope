package com.example.cinescope.movie.domain.repository

import com.example.cinescope.movie.domain.model.Movie
import com.example.cinescope.utils.Response
import kotlinx.coroutines.flow.Flow


interface MovieRepository {
    fun fetchDiscoverMovies(): Flow<Response<List<Movie>>>
    fun fetchTrendingMovies(): Flow<Response<List<Movie>>>
}