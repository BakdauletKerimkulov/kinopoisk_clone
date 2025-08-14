package com.example.network.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.network.apiservice.KinopoiskFilmApi
import com.example.network.models.SearchMovieDto
import javax.inject.Inject

class SearchPagingSource @Inject constructor(
    private val api: KinopoiskFilmApi,
    private val query: String
) : PagingSource<Int, SearchMovieDto>()  {
    override fun getRefreshKey(state: PagingState<Int, SearchMovieDto>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, SearchMovieDto> {
        val page = params.key ?: 1

        return try {
            val response = api.searchMovies(query, page)

            if (response.isSuccessful) {
                val data = response.body()?.films ?: emptyList()

                LoadResult.Page(
                    data = data,
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (page == response.body()?.pagesCount || data.isEmpty()) null else page + 1
                )
            } else {
                val error = response.errorBody()?.string() ?: "Unknown error"
                LoadResult.Error(Exception("Error ${response.code()}: $error"))
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}