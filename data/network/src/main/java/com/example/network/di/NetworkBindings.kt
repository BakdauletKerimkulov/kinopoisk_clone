package com.example.network.di

import com.example.network.remote_repository_impl.RemoteImagesRepositoryImpl
import com.example.network.remote_repository_impl.RemoteMovieDetailsRepositoryImpl
import com.example.network.remote_repository_impl.RemoteMoviesRepositoryImpl
import com.example.network.remote_repository_impl.RemoteStaffRepositoryImpl
import com.example.network.remote_repository_impl.RemoteSearchRepositoryImpl
import com.example.network.remote_repository_api.IRemoteImagesRepository
import com.example.network.remote_repository_api.IRemoteMovieDetailsRepository
import com.example.network.remote_repository_api.IRemoteMoviesRepository
import com.example.network.remote_repository_api.IRemoteSearchRepository
import com.example.network.remote_repository_api.IRemoteStaffRepository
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

    @Binds
    abstract fun bindRemoteSearchRepository(
        impl: RemoteSearchRepositoryImpl
    ): IRemoteSearchRepository
}