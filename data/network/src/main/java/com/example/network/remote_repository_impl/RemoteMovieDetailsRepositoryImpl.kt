package com.example.network.remote_repository_impl

import android.util.Log
import com.example.network.ApiException
import com.example.network.apiservice.KinopoiskFilmApi
import com.example.network.models.MovieDetailsDto
import com.example.network.models.SeasonDto
import com.example.network.models.SimilarDto
import com.example.network.remote_repository_api.IRemoteMovieDetailsRepository
import javax.inject.Inject

class RemoteMovieDetailsRepositoryImpl @Inject constructor(
    private val api: KinopoiskFilmApi
) : IRemoteMovieDetailsRepository {

    override suspend fun getMovieById(id: Int): Result<MovieDetailsDto> {
        return try {
            val response = api.getMovieById(id)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Result.success(body)
                } else {
                    Result.failure(ApiException.MovieNotFound)
                }
            } else {
                val error = when (response.code()) {
                    404 -> ApiException.MovieNotFound
                    402 -> ApiException.RequestLimitExceeded
                    else -> ApiException.Generic(response.message(), response.code())
                }

                Result.failure(error)
            }
        } catch (e: Exception) {
            Result.failure(ApiException.Network(e))
        }
    }

    override suspend fun getSimilarMovies(id: Int): List<SimilarDto> {
        return try {
            val response = api.getSimilarMovies(id)
            if (response.isSuccessful) {
                response.body()?.items ?: emptyList()
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            Log.d(TAG, "getSimilarMovies: ${e.message}")
            emptyList()
        }
    }

    override suspend fun getSeasons(id: Int): List<SeasonDto> {
        return try {
            val response = api.getSeasons(id)
            if (response.isSuccessful) {
                response.body()?.items ?: emptyList()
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