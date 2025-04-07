package com.example.data.remoterepository

import androidx.paging.PagingData
import com.example.domain.models.Movie
import com.example.domain.utlis.CustomFilters
import kotlinx.coroutines.flow.Flow

interface IRemoteMoviesRepository {
    fun getPremieres() : Flow<PagingData<Movie>>

    fun getCollections(type: String, page: Int = 1) : Flow<PagingData<Movie>>

    fun getMovieByFilers(filters: CustomFilters) : Flow<PagingData<Movie>>
}