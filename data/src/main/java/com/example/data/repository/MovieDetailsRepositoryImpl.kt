package com.example.data.repository

import com.example.data.mappers.toMovieDetails
import com.example.data.mappers.toSeason
import com.example.data.mappers.toSimilar
import com.example.domain.models.MovieDetails
import com.example.domain.models.Season
import com.example.domain.models.Similar
import com.example.domain.repository.MovieDetailsRepository
import com.example.network.remote_repository_api.IRemoteMovieDetailsRepository
import javax.inject.Inject

class MovieDetailsRepositoryImpl @Inject constructor(
    private val repository: IRemoteMovieDetailsRepository
) : MovieDetailsRepository {
    override suspend fun getMovieById(id: Int): Result<MovieDetails> {
        return repository.getMovieById(id).map { it.toMovieDetails() }
    }

    override suspend fun getSimilarMovies(id: Int): List<Similar> {
        return repository.getSimilarMovies(id).map { it.toSimilar() }
    }

    override suspend fun getSeasons(id: Int): List<Season> {
        return repository.getSeasons(id).map { it.toSeason() }
    }
}