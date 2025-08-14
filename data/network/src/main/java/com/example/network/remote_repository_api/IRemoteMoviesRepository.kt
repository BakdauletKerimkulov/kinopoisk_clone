package com.example.network.remote_repository_api

import androidx.paging.PagingData
import com.example.network.models.FiltersResponseDto
import com.example.network.models.MovieDto
import kotlinx.coroutines.flow.Flow

interface IRemoteMoviesRepository {
    fun getPremieres() : Flow<PagingData<MovieDto>>

    fun getCollections(type: String, page: Int = 1) : Flow<PagingData<MovieDto>>

    fun getMovieByFilers(
        countries: Int? = null,
        genres: Int? = null,
        order: String,
        type: String,
        ratingFrom: Int,
        ratingTo: Int,
        yearFrom: Int,
        yearTo: Int,
        imdbId: String? = null,
        keyword: String? = null
    ) : Flow<PagingData<MovieDto>>

    suspend fun getFilters() : FiltersResponseDto
}