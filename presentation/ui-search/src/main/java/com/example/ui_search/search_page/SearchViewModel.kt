package com.example.ui_search.search_page

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.domain.models.Country
import com.example.domain.models.Genre
import com.example.domain.models.Movie
import com.example.domain.usecase.GetSearchMoviesUseCase
import com.example.domain.utlis.CustomFilters
import com.example.domain.utlis.MovieType
import com.example.domain.utlis.SortType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchMoviesUseCase: GetSearchMoviesUseCase
) : ViewModel() {
    private val _movies = MutableStateFlow<PagingData<Movie>>(PagingData.empty())
    val movies = _movies.asStateFlow()

    val selectedGenre = mutableStateOf<String?>(null)
    val selectedCountry = mutableStateOf<String?>(null)

    //Сохранение и восстановление текста поиска
    var text by mutableStateOf("")
        private set

    val filters = mutableStateOf(CustomFilters())

    fun updateRatingRange(range: ClosedFloatingPointRange<Float>) {
        val newFilters = filters.value.copy(
            ratingFrom = range.start.toInt(),
            ratingTo = range.endInclusive.toInt()
        )
        filters.value = newFilters
    }

    fun setCountry(country: Country) {
        filters.value = filters.value.copy(countries = country.id)
        selectedCountry.value = country.name
    }

    fun setGenre(genre: Genre) {
        filters.value = filters.value.copy(genres = genre.id)
        selectedGenre.value = genre.name
    }

    fun setMovieType(movieType: String) {
        when (movieType) {
            MovieType.ALL.nameValue -> filters.value = filters.value.copy(type = MovieType.ALL)
            MovieType.TV_SHOW.nameValue -> filters.value = filters.value.copy(type = MovieType.TV_SERIES)
            MovieType.FILM.nameValue -> filters.value = filters.value.copy(type = MovieType.FILM)
        }
        Log.d("SearchViewModel", "method was called, movieType = $movieType, filters = ${filters.value}")
    }

    fun setSortType(sortType: String) {
        when (sortType) {
            SortType.RATING.nameValue -> filters.value = filters.value.copy(order = SortType.RATING)
            SortType.NUM_VOTE.nameValue -> filters.value = filters.value.copy(order = SortType.NUM_VOTE)
            SortType.YEAR.nameValue -> filters.value = filters.value.copy(order = SortType.YEAR)
        }
        Log.d("SearchViewModel", "method was called, sortType = $sortType, filters = ${filters.value}")
    }

    fun setYearsRange(startYear: Int, endYear: Int) {
        filters.value = filters.value.copy(
            yearFrom = startYear,
            yearTo = endYear
        )
    }

    @OptIn(FlowPreview::class)
    fun onTextChange(newText: String) {
        text = newText

        viewModelScope.launch {
            flowOf(newText)
                .debounce(500)
                .collect { query ->
                    if (query.isNotBlank() && query.length >= 3) {
                        searchMovies(query).collect { pagingData ->
                            _movies.value = pagingData
                        }
                    } else {
                        _movies.value = PagingData.empty()
                    }
                }
        }
    }

    //Поиск фильмов через поисковую строку
    private fun searchMovies(query: String) : Flow<PagingData<Movie>> {
        return searchMoviesUseCase(query, page = 1).cachedIn(viewModelScope)
    }
}