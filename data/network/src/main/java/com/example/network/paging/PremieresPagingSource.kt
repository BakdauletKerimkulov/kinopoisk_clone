package com.example.network.paging

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.network.mappers.toMovie
import com.example.domain.models.Movie
import com.example.network.models.MovieDto
import com.example.network.apiservice.KinopoiskFilmApi
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale
import javax.inject.Inject

class PremieresPagingSource @Inject constructor(
    private val api: KinopoiskFilmApi
) : PagingSource<Int, Movie>() {
    override fun getRefreshKey(state: PagingState<Int, Movie>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Movie> {
        val page = params.key ?: 1
        val currentDate = LocalDate.now()
        val endDate = LocalDate.now().plusWeeks(2)

        val currentYear = currentDate.year
        val currentMonth = currentDate.month.getDisplayName(TextStyle.FULL, Locale.getDefault())
        val endYear = endDate.year
        val endMonth = endDate.month.getDisplayName(TextStyle.FULL, Locale.getDefault())

        return try {
            val response = api.getPremieres(currentYear, currentMonth)
            if (!response.isSuccessful) {
                return LoadResult.Error(Exception("Error: ${response.code()}"))
            }

            val currentPremieres = mutableListOf<MovieDto>()
            val movies = response.body()?.items ?: emptyList()
            currentPremieres.addAll(movies)

            if (currentYear != endYear || currentMonth != endMonth) {
                val newResponse = api.getPremieres(endYear, endMonth)
                if (!newResponse.isSuccessful) {
                    return LoadResult.Error(Exception("Error: ${newResponse.code()}"))
                } else {
                    val newMovies = newResponse.body()?.items ?: emptyList()
                    currentPremieres.addAll(newMovies)
                }
            }

            val filteredPremieres = currentPremieres.filter { movie ->
                val movieDate = LocalDate.parse(movie.premiereRu)
                movieDate in currentDate..endDate
            }.map { it.toMovie() }

            // Разделяем на страницы (предполагаем 20 элементов на страницу)
            val pageSize = 20
            val totalItems = filteredPremieres.size
            val startIndex = (page - 1) * pageSize
            val endIndex = minOf(startIndex + pageSize, totalItems)
            val pageData = filteredPremieres.subList(startIndex.coerceAtLeast(0), endIndex)

            LoadResult.Page(
                data = pageData,
                prevKey = if (page > 1) page - 1 else null,
                nextKey = if (endIndex < totalItems) page + 1 else null
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}