package com.example.network.paging

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.network.apiservice.KinopoiskFilmApi
import com.example.network.models.MovieDto
import javax.inject.Inject

class FilterMoviesPagingSource @Inject constructor(
    private val api: KinopoiskFilmApi,
    private val countries: Int?,
    private val genres: Int?,
    private val order: String,
    private val type: String,
    private val ratingFrom: Int,
    private val ratingTo: Int,
    private val yearFrom: Int,
    private val yearTo: Int,
    private val imdbId: String?,
    private val keyword: String?
) : PagingSource<Int, MovieDto>() {
    override fun getRefreshKey(state: PagingState<Int, MovieDto>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, MovieDto> {
        val page = params.key ?: 1

        return try {
            val response = api.getMoviesByFilters(
                countries = countries,
                genres = genres,
                order = order,
                type = type,
                ratingFrom = ratingFrom,
                ratingTo = ratingTo,
                yearFrom = yearFrom,
                yearTo = yearTo,
                imdbId = imdbId,
                keyword = keyword,
                page = page
            )
            Log.d("FilterRequest", "Response code = ${response.code()}")

            if (response.isSuccessful) {
                val data = response.body()?.items ?: emptyList()

                LoadResult.Page(
                    data = data,
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (page == response.body()?.totalPages || data.isEmpty()) null else page + 1
                )
            } else {
                val errorMessage = response.errorBody()?.string() ?: "Unknown error"
                LoadResult.Error(Exception("Error ${response.code()}: $errorMessage"))
            }
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}