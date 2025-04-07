package com.example.data.repository

import androidx.paging.PagingData
import com.example.domain.models.Movie
import com.example.domain.repository.MoviesRepository
import com.example.domain.utlis.CollectionType
import com.example.domain.utlis.CustomFilters
import com.example.data.remoterepository.IRemoteMoviesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MoviesRepositoryImpl @Inject constructor(
    private val repository: IRemoteMoviesRepository
) : MoviesRepository {

    override fun getPremieres(): Flow<PagingData<Movie>> {
        return repository.getPremieres()
    }

    override fun getCollections(type: CollectionType): Flow<PagingData<Movie>> {
        return repository.getCollections(type.name)
    }

    override fun getMovieByFilters(customFilters: CustomFilters): Flow<PagingData<Movie>> {
        return repository.getMovieByFilers(customFilters)
    }
}
