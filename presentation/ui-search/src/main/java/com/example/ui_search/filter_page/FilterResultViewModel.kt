package com.example.ui_search.filter_page

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.domain.models.Movie
import com.example.domain.usecase.GetMoviesUseCase
import com.example.domain.utlis.CustomFilters
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FilterResultViewModel @Inject constructor(
    private val moviesUseCase: GetMoviesUseCase
) : ViewModel() {
    private val _movies = MutableStateFlow<PagingData<Movie>>(PagingData.empty())
    val movies = _movies.asStateFlow()

    val filters = mutableStateOf(CustomFilters())

    fun getMoviesByFilters() {
        viewModelScope.launch {
            val result = moviesUseCase.getMoviesByFilters(filters.value).cachedIn(viewModelScope)
            result.collect { pagingData ->
                _movies.value = pagingData
            }
        }
    }
}