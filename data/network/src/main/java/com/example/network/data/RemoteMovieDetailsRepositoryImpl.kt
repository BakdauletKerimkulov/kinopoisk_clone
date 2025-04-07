package com.example.network.data

import android.util.Log
import com.example.network.apiservice.KinopoiskFilmApi
import com.example.domain.models.MovieDetails
import com.example.domain.models.Season
import com.example.domain.models.Similar
import com.example.data.remoterepository.IRemoteMovieDetailsRepository
import com.example.network.mappers.toMovieDetails
import com.example.network.mappers.toSeason
import com.example.network.mappers.toSimilar
import javax.inject.Inject

class RemoteMovieDetailsRepositoryImpl @Inject constructor(
    private val api: KinopoiskFilmApi
) : IRemoteMovieDetailsRepository {
    override suspend fun getMovieById(id: Int): Result<MovieDetails> = runCatching {
        val response = api.getMovieById(id)
        if (response.isSuccessful) {
            response.body()?.let { dto ->
                return@runCatching dto.toMovieDetails()
            } ?: throw when (response.code()) {
                404 -> Exception("Movie not found")
                else -> Exception("Error ${response.code()}: ${response.message()}")
            }
        } else {
            throw Exception("Error ${response.code()}: ${response.message()}")
        }
    }

    override suspend fun getSimilarMovies(id: Int): List<Similar> {
        return try {
            val response = api.getSimilarMovies(id)
            if (response.isSuccessful) {
                response.body()?.items?.map { it.toSimilar() } ?: emptyList()
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            Log.d(TAG, "getSimilarMovies: ${e.message}")
            emptyList()
        }
    }

    override suspend fun getSeasons(id: Int): List<Season> {
        return try {
            val response = api.getSeasons(id)
            if (response.isSuccessful) {
                response.body()?.items?.map { it.toSeason() } ?: emptyList()
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            Log.d(TAG, "getSeasons: ${e.message}")
            emptyList()
        }
    }

    private companion object {
        private const val TAG = "RemoteMovieDetailsRepositoryImpl"
    }
}