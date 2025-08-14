package com.example.local.local_data_source

import androidx.paging.PagingSource
import com.example.local.dao.CollectionDao
import com.example.local.entity.MovieEntity
import com.example.local.entity.UserCollectionEntity
import kotlinx.coroutines.flow.Flow

interface ILocalMovieDataSource {

    suspend fun addMovieToCollection(movieId: Int, collectionId: Int)

    suspend fun removeMovieFromCollection(movieId: Int, collectionId: Int)

    suspend fun addCollection(collectionName: String)

    suspend fun removeCollection(collectionId: Int)

    suspend fun renameCollection(collectionId: Int, newName: String)

    fun getCollections(): Flow<List<UserCollectionEntity>>

    fun getCollectionsWithMovieCount(): Flow<List<CollectionDao.CollectionWithCountDao>>

    fun getMoviesInCollection(collectionId: Int): Flow<List<MovieEntity>>

    fun isMovieInCollection(movieId: Int, collectionId: Int): Flow<Boolean>

    suspend fun getMovieById(movieId: Int): MovieEntity?

    suspend fun insertMovie(movie: MovieEntity)

    suspend fun deleteMovie(movieId: Int)

    suspend fun isMovieExists(movieId: Int): Boolean

    suspend fun getCollectionByName(collectionName: String): Int?

    fun isInCollectionByCollectionName(movieId: Int, collectionName: String) : Flow<Boolean>

    fun getMoviesInCollectionPaging(collectionId: Int): PagingSource<Int, MovieEntity>

    fun getAllMovieIdsFromCollectionByName(collectionName: String): Flow<Set<Int>>

    suspend fun deleteAllMoviesInCollection(collectionId: Int)
}