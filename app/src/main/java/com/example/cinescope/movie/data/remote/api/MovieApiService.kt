package com.example.cinescope.movie.data.remote.api

import com.example.cinescope.BuildConfig
import com.example.cinescope.movie.data.remote.model.MovieDto
import com.example.cinescope.utils.MainConstants
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApiService {

    @GET(MainConstants.MOVIE_ENDPOINT)
    suspend fun fetchDiscoverMovies(
        @Query("api_key") apiKey: String = BuildConfig.apiKey,
        @Query("include_adult") includeAdult: Boolean = false
    ): MovieDto

    @GET(MainConstants.TRENDING_MOVIE_ENDPOINT)
    suspend fun fetchTrendingMovies(
        @Query("api_key") apiKey: String = BuildConfig.apiKey,
        @Query("include_adult") includeAdult: Boolean = false
    ): MovieDto
}