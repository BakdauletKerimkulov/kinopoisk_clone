package com.example.domain.repository

import androidx.paging.PagingData
import com.example.domain.models.Movie
import com.example.domain.utlis.CollectionType
import com.example.domain.utlis.CustomFilters
import kotlinx.coroutines.flow.Flow

interface MoviesRepository {
    fun getPremieres() : Flow<PagingData<Movie>>

    fun getCollections(type: CollectionType) : Flow<PagingData<Movie>>

    fun getMovieByFilters(customFilters: CustomFilters) : Flow<PagingData<Movie>>
}