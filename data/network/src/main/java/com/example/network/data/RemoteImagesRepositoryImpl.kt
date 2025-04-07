package com.example.network.data

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.network.apiservice.KinopoiskFilmApi
import com.example.data.remoterepository.IRemoteImagesRepository
import com.example.domain.models.Image
import com.example.network.paging.ImagesPagingSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RemoteImagesRepositoryImpl @Inject constructor(
    private val api: KinopoiskFilmApi
) : IRemoteImagesRepository {
    override fun getImages(id: Int, type: String): Flow<PagingData<Image>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { ImagesPagingSource(api, id, type) }
        ).flow
    }
}