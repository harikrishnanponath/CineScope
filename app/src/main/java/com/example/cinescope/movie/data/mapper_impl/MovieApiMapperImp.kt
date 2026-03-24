package com.example.cinescope.movie.data.mapper_impl

import com.example.cinescope.common.data.ApiMapper
import com.example.cinescope.movie.data.remote.model.MovieDto
import com.example.cinescope.movie.domain.model.Movie
import com.example.cinescope.utils.GenreConstants

class MovieApiMapperImp : ApiMapper<List<Movie>, MovieDto> {

    override fun mapToDomain(entity: MovieDto): List<Movie> {
        return entity.results?.map { result ->
            Movie(
                backdropPath = formatEmptyValue(result?.backdropPath),
                genreIds = formateGenre(result?.genreIds),
                id = result?.id ?: 0,
                originalLanguage = formatEmptyValue(result?.originalLanguage, "language"),
                originalTitle = formatEmptyValue(result?.originalTitle, "title"),
                overview = formatEmptyValue(result?.overview, "overview"),
                popularity = result?.popularity ?: 0.0,
                posterPath = formatEmptyValue(result?.posterPath),
                releaseDate = formatEmptyValue(result?.releaseDate, "date"),
                title = formatEmptyValue(result?.title),
                video = result?.video ?: false,
                voteAverage = result?.voteAverage ?: 0.0,
                voteCount = result?.voteCount ?: 0
            )


        } ?: emptyList()
    }

    private fun formatEmptyValue(value: String?, default: String =""): String {
        if (value.isNullOrEmpty()) return "Unknown $default"
        return value
    }

    private fun formateGenre(genreIds: List<Int?>?): List<String> {
        return genreIds?.map { GenreConstants.getGenreNameById(it ?: 0) } ?: emptyList()

    }

}