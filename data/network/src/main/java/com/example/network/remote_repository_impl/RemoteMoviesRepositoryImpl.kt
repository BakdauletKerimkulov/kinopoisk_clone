package com.example.network.remote_repository_impl

import android.util.Log
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.network.apiservice.KinopoiskFilmApi
import com.example.network.models.FiltersResponseDto
import com.example.network.models.MovieDto
import com.example.network.paging.CollectionsPagingSource
import com.example.network.paging.FilterMoviesPagingSource
import com.example.network.paging.PremieresPagingSource
import com.example.network.remote_repository_api.IRemoteMoviesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RemoteMoviesRepositoryImpl @Inject constructor(
    private val api: KinopoiskFilmApi
) : IRemoteMoviesRepository {
    override fun getPremieres(): Flow<PagingData<MovieDto>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { PremieresPagingSource(api) }
        ).flow
    }

    override fun getCollections(type: String, page: Int): Flow<PagingData<MovieDto>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { CollectionsPagingSource(api, type) }
        ).flow
    }

    override fun getMovieByFilers(
        countries: Int?,
        genres: Int?,
        order: String,
        type: String,
        ratingFrom: Int,
        ratingTo: Int,
        yearFrom: Int,
        yearTo: Int,
        imdbId: String?,
        keyword: String?
    ): Flow<PagingData<MovieDto>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                FilterMoviesPagingSource(
                    api,
                    countries,
                    genres,
                    order,
                    type,
                    ratingFrom,
                    ratingTo,
                    yearFrom,
                    yearTo,
                    imdbId,
                    keyword
                )
            }
        ).flow
    }

    override suspend fun getFilters(): FiltersResponseDto {
        return try {
            val response = api.getFilters()
            if (response.isSuccessful) {
                response.body() ?: FiltersResponseDto(emptyList(), emptyList())
            } else {
                FiltersResponseDto(emptyList(), emptyList())
            }
        } catch (e: Exception) {
            Log.e("RemoteMoviesRepositoryImpl", "getFilters: ${e.message}")
            FiltersResponseDto(emptyList(), emptyList())
        }
    }
}