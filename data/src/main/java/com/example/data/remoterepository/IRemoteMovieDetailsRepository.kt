package com.example.data.remoterepository

import com.example.domain.models.MovieDetails
import com.example.domain.models.Season
import com.example.domain.models.Similar

interface IRemoteMovieDetailsRepository {
    suspend fun getMovieById(id: Int) : Result<MovieDetails>

    suspend fun getSimilarMovies(id: Int) : List<Similar>

    suspend fun getSeasons(id: Int) : List<Season>
}