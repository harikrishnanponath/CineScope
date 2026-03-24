package com.example.cinescope.common.data

import com.example.cinescope.movie.domain.model.Movie

interface ApiMapper<Domain, Entity> {

    fun mapToDomain(entity: Entity): List<Movie>

}


