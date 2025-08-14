package com.example.data.repository


import androidx.paging.PagingData
import androidx.paging.map
import com.example.data.mappers.toImage
import com.example.domain.models.Image
import com.example.domain.repository.ImageRepository
import com.example.network.remote_repository_api.IRemoteImagesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ImageRepositoryImpl @Inject constructor(
    private val repository: IRemoteImagesRepository
) : ImageRepository {
    override fun getImagesByMovieId(movieId: Int, type: String): Flow<PagingData<Image>> {
        return repository.getImages(movieId, type).map { pagingData ->
            pagingData.map { imageDto ->
                imageDto.toImage()
            }
        }
    }
}