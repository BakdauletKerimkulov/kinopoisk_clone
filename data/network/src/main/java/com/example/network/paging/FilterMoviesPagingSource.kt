package com.example.network.paging

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.network.mappers.toMovie
import com.example.domain.models.Movie
import com.example.domain.utlis.CustomFilters
import com.example.network.apiservice.KinopoiskFilmApi
import javax.inject.Inject

class FilterMoviesPagingSource @Inject constructor(
    private val api: KinopoiskFilmApi,
    private val filters: CustomFilters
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
            Log.d("FilterRequest", "filters = $filters, page = $page")
            val response = api.getMoviesByFilters(
                countries = filters.countries,
                genres = filters.genres,
                order = filters.order.name,
                type = filters.type.name,
                ratingFrom = filters.ratingFrom,
                ratingTo = filters.ratingTo,
                yearFrom = filters.yearFrom,
                yearTo = filters.yearTo,
                imdbId = filters.imdbId,
                keyword = filters.keyword,
                page = page
            )
            Log.d("FilterRequest", "Response code = ${response.code()}")

            if (response.isSuccessful) {
                val data = response.body()?.items ?: emptyList()

                LoadResult.Page(
                    data = data.map { it.toMovie() },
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