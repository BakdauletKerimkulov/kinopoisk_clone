package com.example.network.data

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.network.apiservice.KinopoiskFilmApi
import com.example.data.remoterepository.IRemoteMoviesRepository
import com.example.domain.models.Movie
import com.example.domain.utlis.CustomFilters
import com.example.network.paging.CollectionsPagingSource
import com.example.network.paging.FilterMoviesPagingSource
import com.example.network.paging.PremieresPagingSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RemoteMoviesRepositoryImpl @Inject constructor(
    private val api: KinopoiskFilmApi
) : IRemoteMoviesRepository {
    override fun getPremieres(): Flow<PagingData<Movie>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { PremieresPagingSource(api) }
        ).flow
    }

    override fun getCollections(type: String, page: Int): Flow<PagingData<Movie>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { CollectionsPagingSource(api, type) }
        ).flow
    }

    override fun getMovieByFilers(
        filters: CustomFilters
    ): Flow<PagingData<Movie>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { FilterMoviesPagingSource(api, filters) }
        ).flow
    }
}