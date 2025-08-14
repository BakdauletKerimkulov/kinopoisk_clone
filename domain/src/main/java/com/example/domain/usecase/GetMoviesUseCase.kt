package com.example.domain.usecase

import androidx.paging.PagingData
import com.example.domain.models.Movie
import com.example.domain.repository.MoviesRepository
import com.example.domain.utlis.CollectionType
import com.example.domain.utlis.CustomFilters
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetMoviesUseCase @Inject constructor(
    private val repository: MoviesRepository
) {
    fun isWatched(movieId: Int): Flow<Boolean> {
        return repository.isWatched(movieId)
    }

    fun getPremieres(): Flow<PagingData<Movie>> {
        return repository.getPremieres()
    }

    fun getCollections(type: CollectionType): Flow<PagingData<Movie>> {
        return repository.getCollections(type)
    }

    fun getMoviesByFilters(filters: CustomFilters): Flow<PagingData<Movie>> {
        return repository.getMovieByFilters(filters)
    }
}