package com.example.data.di

import com.example.data.repository.ImageRepositoryImpl
import com.example.data.repository.MovieDetailsRepositoryImpl
import com.example.data.repository.MoviesRepositoryImpl
import com.example.data.repository.StaffRepositoryImpl
import com.example.domain.repository.ImageRepository
import com.example.domain.repository.MovieDetailsRepository
import com.example.domain.repository.MoviesRepository
import com.example.domain.repository.StaffRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindMoviesRepository(impl: MoviesRepositoryImpl): MoviesRepository

    @Binds
    abstract fun bindMovieDetailsRepository(impl: MovieDetailsRepositoryImpl): MovieDetailsRepository

    @Binds
    abstract fun bindImagesRepository(impl: ImageRepositoryImpl): ImageRepository

    @Binds
    abstract fun bindStaffRepository(impl: StaffRepositoryImpl): StaffRepository
}