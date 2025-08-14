package com.example.network.remote_repository_api

import androidx.paging.PagingData
import com.example.network.models.ImageDto
import kotlinx.coroutines.flow.Flow

interface IRemoteImagesRepository {
    fun getImages(id: Int, type: String) : Flow<PagingData<ImageDto>>
}