package com.example.data.repository

import androidx.paging.PagingData
import androidx.paging.map
import com.example.data.mappers.toFilters
import com.example.data.mappers.toMovie
import com.example.domain.models.Movie
import com.example.domain.repository.MoviesRepository
import com.example.domain.utlis.CollectionType
import com.example.domain.utlis.CustomFilters
import com.example.network.remote_repository_api.IRemoteMoviesRepository
import com.example.domain.models.GenresAndCountries
import com.example.domain.utlis.mapAsync
import com.example.local.local_data_source.ILocalMovieDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MoviesRepositoryImpl @Inject constructor(
    private val remoteRepository: IRemoteMoviesRepository,
    private val localRepository: ILocalMovieDataSource
) : MoviesRepository {

    private val watchedCollectionName = "Просмотрено"

    override fun isWatched(movieId: Int): Flow<Boolean> {
        return localRepository.isInCollectionByCollectionName(movieId, watchedCollectionName)
    }

    override fun getPremieres(): Flow<PagingData<Movie>> {
        return remoteRepository.getPremieres().map { pagingData ->
            pagingData.mapAsync { movieDto ->
                movieDto.toMovie()
            }
        }
    }

    override fun getCollections(type: CollectionType): Flow<PagingData<Movie>> {
        return remoteRepository.getCollections(type.name).map { pagingData ->
            pagingData.map { movieDto ->
                movieDto.toMovie()
            }
        }
    }

    override fun getMovieByFilters(customFilters: CustomFilters): Flow<PagingData<Movie>> {
        return remoteRepository.getMovieByFilers(
            customFilters.countries,
            customFilters.genres,
            customFilters.order.name,
            customFilters.type.name,
            customFilters.ratingFrom,
            customFilters.ratingTo,
            customFilters.yearFrom,
            customFilters.yearTo,
            customFilters.keyword
        ).map { pagingData ->
            pagingData.map { movieDto ->
                movieDto.toMovie()
            }
        }
    }

    override suspend fun getFilters(): GenresAndCountries {
        return remoteRepository.getFilters().toFilters()
    }
}