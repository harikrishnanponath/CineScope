package com.example.cinescope.di

import com.example.cinescope.common.data.ApiMapper
import com.example.cinescope.movie.data.mapper_impl.MovieApiMapperImp
import com.example.cinescope.movie.data.remote.api.MovieApiService
import com.example.cinescope.movie.data.remote.model.MovieDto
import com.example.cinescope.movie.data.repository_impl.MovieRepositoryImpl
import com.example.cinescope.movie.domain.model.Movie
import com.example.cinescope.movie.domain.repository.MovieRepository
import com.example.cinescope.utils.MainConstants
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MovieModule {

    private val json = Json{
        coerceInputValues = true
        ignoreUnknownKeys = true
    }

    @Provides
    @Singleton
    fun provideMovieRepository(
        movieApiService: MovieApiService,
        apiMapper: ApiMapper<List<Movie>, MovieDto>
    ): MovieRepository = MovieRepositoryImpl(
        movieApiService, apiMapper
    )

    @Provides
    @Singleton
    fun provideApiMapper(): ApiMapper<List<Movie>, MovieDto> = MovieApiMapperImp()

    @Provides
    @Singleton
    fun provideMovieApiService() : MovieApiService{
        val contentType = "application/json".toMediaType()
        return Retrofit.Builder()
            .baseUrl(MainConstants.BASE_URL)
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
            .create(MovieApiService::class.java)



    }
}




