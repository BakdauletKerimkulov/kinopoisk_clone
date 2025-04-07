package com.example.network.di

import com.example.network.data.RemoteImagesRepositoryImpl
import com.example.network.data.RemoteMovieDetailsRepositoryImpl
import com.example.network.data.RemoteMoviesRepositoryImpl
import com.example.network.data.RemoteStaffRepositoryImpl
import com.example.data.remoterepository.IRemoteImagesRepository
import com.example.data.remoterepository.IRemoteMovieDetailsRepository
import com.example.data.remoterepository.IRemoteMoviesRepository
import com.example.data.remoterepository.IRemoteStaffRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class NetworkBindings {
    @Binds
    abstract fun bindRemoteMoviesRepository(
        impl: RemoteMoviesRepositoryImpl
    ): IRemoteMoviesRepository

    @Binds
    abstract fun bindRemoteMovieDetailsRepository(
        impl: RemoteMovieDetailsRepositoryImpl
    ): IRemoteMovieDetailsRepository

    @Binds
    abstract fun bindRemoteImagesRepository(
        impl: RemoteImagesRepositoryImpl
    ): IRemoteImagesRepository

    @Binds
    abstract fun bindRemoteStaffRepository(
        impl: RemoteStaffRepositoryImpl
    ): IRemoteStaffRepository
}