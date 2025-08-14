package com.example.domain.repository

import com.example.domain.models.MovieDetails
import com.example.domain.models.Season
import com.example.domain.models.Similar

interface MovieDetailsRepository {
    suspend fun getMovieById(id: Int): Result<MovieDetails>

    suspend fun getSimilarMovies(id: Int) : List<Similar>

    suspend fun getSeasons(id: Int) : List<Season>
}