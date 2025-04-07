package com.example.data.repository

import com.example.domain.models.MovieDetails
import com.example.domain.models.Season
import com.example.domain.models.Similar
import com.example.domain.repository.MovieDetailsRepository
import com.example.data.remoterepository.IRemoteMovieDetailsRepository
import javax.inject.Inject

class MovieDetailsRepositoryImpl @Inject constructor(
    private val repository: IRemoteMovieDetailsRepository
) : MovieDetailsRepository {
    override suspend fun getMovieById(id: Int): Result<MovieDetails> {
        return repository.getMovieById(id)
    }

    override suspend fun getSimilarMovies(id: Int): List<Similar> {
        return repository.getSimilarMovies(id)
    }

    override suspend fun getSeasons(id: Int): List<Season> {
        return repository.getSeasons(id)
    }
}