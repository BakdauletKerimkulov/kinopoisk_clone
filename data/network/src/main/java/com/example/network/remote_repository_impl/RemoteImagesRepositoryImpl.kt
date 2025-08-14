package com.example.network.remote_repository_impl

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.network.apiservice.KinopoiskFilmApi
import com.example.network.models.ImageDto
import com.example.network.paging.ImagesPagingSource
import com.example.network.remote_repository_api.IRemoteImagesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RemoteImagesRepositoryImpl @Inject constructor(
    private val api: KinopoiskFilmApi
) : IRemoteImagesRepository {
    override fun getImages(id: Int, type: String): Flow<PagingData<ImageDto>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { ImagesPagingSource(api, id, type) }
        ).flow
    }
}