package com.example.network.remote_repository_api

import com.example.network.models.MovieDetailsDto
import com.example.network.models.SeasonDto
import com.example.network.models.SimilarDto

interface IRemoteMovieDetailsRepository {
    suspend fun getMovieById(id: Int) : Result<MovieDetailsDto>

    suspend fun getSimilarMovies(id: Int) : List<SimilarDto>

    suspend fun getSeasons(id: Int) : List<SeasonDto>
}