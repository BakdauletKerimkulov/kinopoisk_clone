package com.example.data.remoterepository

import androidx.paging.PagingData
import com.example.domain.models.Image
import kotlinx.coroutines.flow.Flow

interface IRemoteImagesRepository {
    fun getImages(id: Int, type: String) : Flow<PagingData<Image>>
}