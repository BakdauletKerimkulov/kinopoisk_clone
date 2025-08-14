package com.example.domain.repository

import androidx.paging.PagingData
import com.example.domain.models.Movie
import kotlinx.coroutines.flow.Flow

interface SearchRepository {
    fun getMoviesByKeyword(keyword: String, page: Int): Flow<PagingData<Movie>>
}