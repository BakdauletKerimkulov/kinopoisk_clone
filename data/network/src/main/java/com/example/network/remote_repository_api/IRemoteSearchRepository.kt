package com.example.network.remote_repository_api

import androidx.paging.PagingData
import com.example.network.models.SearchMovieDto
import kotlinx.coroutines.flow.Flow

interface IRemoteSearchRepository {
    fun getMoviesByKeyword(keyword: String, page: Int = 1) : Flow<PagingData<SearchMovieDto>>
}