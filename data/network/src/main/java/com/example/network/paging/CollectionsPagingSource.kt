package com.example.network.paging

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.domain.models.Movie
import com.example.network.mappers.toMovie
import com.example.network.apiservice.KinopoiskFilmApi
import javax.inject.Inject

class CollectionsPagingSource @Inject constructor(
    private val api: KinopoiskFilmApi,
    private val type: String
) : PagingSource<Int, Movie>() {
    override fun getRefreshKey(state: PagingState<Int, Movie>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Movie> {
        val page = params.key ?: 1

        return try {
            val response = api.getCollections(type = type, page = page)

            if (response.isSuccessful) {
                val data = response.body()?.items ?: emptyList()

                Log.d("CollectionsPagingSource", "load: $data")

                LoadResult.Page(
                    data = data.map { it.toMovie() },
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (page == response.body()?.totalPages || data.isEmpty()) null else page + 1
                )
            } else {
                return LoadResult.Error(Exception("Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

}