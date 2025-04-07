package com.example.ui_home.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.domain.models.Movie
import com.example.domain.usecase.GetMoviesUseCase
import com.example.domain.utlis.CollectionType
import com.example.domain.utlis.CustomFilters
import com.example.domain.utlis.MovieType
import com.example.domain.utlis.OrderFilterType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getMoviesUseCase: GetMoviesUseCase
) : ViewModel() {
    private val _collections = MutableStateFlow<Map<String, Flow<PagingData<Movie>>>>(emptyMap())
    val collection = _collections.asStateFlow()

    private fun loadCollections() {
        val list = listOf(
            MovieCollection("Премьеры", getPremieres()),
            MovieCollection("Популярное", getCollections(CollectionType.TOP_POPULAR_MOVIES)),
            MovieCollection("Топ 250", getCollections(CollectionType.TOP_250_MOVIES)),
            MovieCollection("Сериалы", getMoviesByFilter(setFilterOnMovies(type = MovieType.TV_SERIES))),
            MovieCollection("Фильмы", getCollections()),
        ).associateBy { it.name }

        Log.d("HomeViewModel", "loadCollections: $list")

        _collections.value = list.mapValues { it.value.data }
    }

    init {
        loadCollections()
    }

    private fun getPremieres() = getMoviesUseCase.getPremieres().cachedIn(viewModelScope)

    private fun getCollections(type: CollectionType = CollectionType.TOP_POPULAR_ALL) =
        getMoviesUseCase.getCollections(type).cachedIn(viewModelScope)

    private fun getMoviesByFilter(customFilters: CustomFilters) =
        getMoviesUseCase.getMoviesByFilters(customFilters).cachedIn(viewModelScope)

    private fun setFilterOnMovies(
        genres: Int? = null,
        countries: Int? = null,
        order: OrderFilterType = OrderFilterType.RATING,
        type: MovieType = MovieType.ALL,
        ratingFrom: Double = 0.0,
        ratingTo: Double = 10.0,
        yearFrom: Int = 1000,
        yearTo: Int = 3000,
        imdbId: String? = null,
        keyword: String? = null
    ) : CustomFilters {
        return CustomFilters(genres, countries, order, type, ratingFrom, ratingTo, yearFrom, yearTo, imdbId, keyword)
    }
}

data class MovieCollection(
    val name: String,
    val data: Flow<PagingData<Movie>>
)