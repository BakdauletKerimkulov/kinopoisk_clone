package com.example.data.repository

import androidx.paging.PagingData
import androidx.paging.map
import com.example.data.mappers.toMovie
import com.example.network.remote_repository_api.IRemoteSearchRepository
import com.example.domain.models.Movie
import com.example.domain.repository.SearchRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SearchRepositoryImpl @Inject constructor(
    private val repository: IRemoteSearchRepository
) : SearchRepository {
    override fun getMoviesByKeyword(
        keyword: String,
        page: Int
    ): Flow<PagingData<Movie>> {
        return repository.getMoviesByKeyword(keyword, page).map { pagingData ->
            pagingData.map { movieDto ->
                movieDto.toMovie()
            }
        }
    }
}