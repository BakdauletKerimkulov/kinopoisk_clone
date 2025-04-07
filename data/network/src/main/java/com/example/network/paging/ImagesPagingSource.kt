package com.example.network.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.domain.models.Image
import com.example.network.apiservice.KinopoiskFilmApi
import com.example.network.mappers.toImage
import javax.inject.Inject

class ImagesPagingSource @Inject constructor(
    private val api: KinopoiskFilmApi,
    private val id: Int,
    private val type: String
) : PagingSource<Int, Image>() {
    override fun getRefreshKey(state: PagingState<Int, Image>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Image> {
        val page = params.key ?: 1

        return try {
            val response = api.getImages(id, type, page)

            if (response.isSuccessful) {
                val data = response.body()?.items ?: emptyList()

                LoadResult.Page(
                    data = data.map { it.toImage() },
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (page == response.body()?.totalPages || data.isEmpty()) null else page + 1
                )
            } else {
                LoadResult.Error(Exception("Error: ${response.code()}: ${response.message()}"))
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}