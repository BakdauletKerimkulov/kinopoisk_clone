package com.example.local.local_data_source

import android.database.sqlite.SQLiteConstraintException
import androidx.paging.PagingSource
import com.example.local.dao.CollectionDao
import com.example.local.dao.MoviesDao
import com.example.local.entity.MovieEntity
import com.example.local.entity.UserCollectionEntity
import com.example.local.entity.UserCollectionMoviesEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class LocalMoviesDataSourceImpl @Inject constructor(
    private val moviesDao: MoviesDao,
    private val collectionsDao: CollectionDao
) : ILocalMovieDataSource {

    override suspend fun addMovieToCollection(
        movieId: Int,
        collectionId: Int
    ) {
        if (!collectionsDao.collectionExists(collectionId)) {
            throw Exception("Collection with ID $collectionId does not exist")
        }

        val movie = UserCollectionMoviesEntity(collectionId = collectionId, movieId = movieId)
        collectionsDao.addMovieToCollection(movie)
    }

    override fun isInCollectionByCollectionName(
        movieId: Int,
        collectionName: String
    ): Flow<Boolean> =
        flow {
            val collectionId = collectionsDao.getCollectionByName(collectionName)?.collectionId
            if (collectionId != null) {
                emitAll(collectionsDao.isMovieInCollection(collectionId, movieId))
            } else {
                throw Exception("Collection with name $collectionName does not exist")
            }
        }

    override suspend fun removeMovieFromCollection(movieId: Int, collectionId: Int) {
        if (!collectionsDao.collectionExists(collectionId)) {
            throw Exception("Collection with ID $collectionId does not exist")
        }

        val movie = UserCollectionMoviesEntity(collectionId = collectionId, movieId = movieId)
        collectionsDao.deleteMovieFromCollection(movie)
    }

    //Добавление коллекции
    override suspend fun addCollection(collectionName: String) {
        if (collectionName.isBlank()) {
            throw Exception("Collection name cannot be blank")
        }
        try {
            val collection = UserCollectionEntity(collectionName = collectionName)
            collectionsDao.addCollection(collection)
        } catch (e: SQLiteConstraintException) {
            throw e
        }
    }

    //Удаление коллекции
    override suspend fun removeCollection(collectionId: Int) {
        val rowsAffected = collectionsDao.deleteCollection(collectionId)
        if (rowsAffected == 0) {
            if (collectionsDao.collectionExists(collectionId)) {
                throw Exception("Нельзя удалить эту коллекцию")
            } else {
                throw Exception("Коллекция не найдена")
            }
        }
    }

    //Переименование коллекции
    override suspend fun renameCollection(collectionId: Int, newName: String) {
        if (collectionsDao.collectionExists(collectionId)) {
            collectionsDao.updateCollectionName(collectionId, newName)
        } else {
            throw Exception("Коллекция не найдена")
        }
    }

    //Получение всех коллекций
    override fun getCollections(): Flow<List<UserCollectionEntity>> {
        return collectionsDao.getAllCollections()
    }

    //Получение всех коллекции с количеством фильмов
    override fun getCollectionsWithMovieCount(): Flow<List<CollectionDao.CollectionWithCountDao>> {
        return collectionsDao.getCollectionsWithMovieCount()
    }

    override fun getMoviesInCollection(collectionId: Int): Flow<List<MovieEntity>> {
        return collectionsDao.getMoviesFromCollection(collectionId)
    }

    override fun isMovieInCollection(
        collectionId: Int,
        movieId: Int,
    ): Flow<Boolean> {
        return collectionsDao.isMovieInCollection(collectionId = collectionId, movieId = movieId)
    }

    override suspend fun getMovieById(movieId: Int): MovieEntity? {
        return moviesDao.getMovieById(movieId)
    }

    override suspend fun insertMovie(movie: MovieEntity) {
        moviesDao.insertMovie(movie)
    }

    override suspend fun deleteMovie(movieId: Int) {
        moviesDao.deleteMovie(movieId)
    }

    override suspend fun isMovieExists(movieId: Int): Boolean {
        return moviesDao.isMovieExists(movieId)
    }

    override suspend fun getCollectionByName(collectionName: String): Int? {
        return collectionsDao.getCollectionByName(collectionName)?.collectionId
    }

    override fun getMoviesInCollectionPaging(collectionId: Int): PagingSource<Int, MovieEntity> {
        return collectionsDao.getMoviesInCollectionPaging(collectionId)
    }

    override fun getAllMovieIdsFromCollectionByName(collectionName: String): Flow<Set<Int>> {
        return flow {
            val collectionId = collectionsDao.getCollectionByName(collectionName)?.collectionId
            if (collectionId != null) {
                emit(
                    collectionsDao.getMoviesFromCollection(collectionId).first()
                        .map { it.kinopoiskId }.toSet()
                )
            }
        }
    }

    override suspend fun deleteAllMoviesInCollection(collectionId: Int) {
        collectionsDao.deleteAllMoviesInCollection(collectionId)
    }
}