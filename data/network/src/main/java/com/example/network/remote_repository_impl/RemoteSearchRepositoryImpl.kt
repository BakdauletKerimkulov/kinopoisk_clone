package com.example.network.remote_repository_impl

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.network.apiservice.KinopoiskFilmApi
import com.example.network.models.SearchMovieDto
import com.example.network.paging.SearchPagingSource
import com.example.network.remote_repository_api.IRemoteSearchRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RemoteSearchRepositoryImpl @Inject constructor(
    private val api: KinopoiskFilmApi
) : IRemoteSearchRepository {
    override fun getMoviesByKeyword(
        keyword: String,
        page: Int
    ): Flow<PagingData<SearchMovieDto>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { SearchPagingSource(api, keyword) }
        ).flow
    }
}