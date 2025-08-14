package com.example.local.di

import com.example.local.dao.CollectionDao
import com.example.local.dao.MoviesDao
import com.example.local.local_data_source.ILocalMovieDataSource
import com.example.local.local_data_source.LocalMoviesDataSourceImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object LocalDataModule {
    @Provides
    fun provideLocalDataSource(
        moviesDao: MoviesDao,
        collectionsDao: CollectionDao
    ): ILocalMovieDataSource {
        return LocalMoviesDataSourceImpl(moviesDao, collectionsDao)
    }
}