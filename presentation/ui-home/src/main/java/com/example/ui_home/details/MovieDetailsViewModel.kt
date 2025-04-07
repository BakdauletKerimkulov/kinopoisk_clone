package com.example.ui_home.details

import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.domain.models.MovieDetails
import com.example.domain.models.Season
import com.example.domain.models.Similar
import com.example.domain.usecase.GetImagesUseCase
import com.example.domain.usecase.GetMovieDetailsUseCase
import com.example.domain.usecase.GetSeasonUseCase
import com.example.domain.usecase.GetSimilarsUseCase
import com.example.domain.usecase.GetStaffUseCase
import com.example.domain.utlis.ImagesType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDetailsViewModel @Inject constructor(
    private val getMovieDetailsUseCase: GetMovieDetailsUseCase,
    private val getSimilarsUseCase: GetSimilarsUseCase,
    private val getImagesUseCase: GetImagesUseCase,
    private val getSeasonUseCase: GetSeasonUseCase,
    private val getStaffUseCase: GetStaffUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val movieId = mutableIntStateOf(0)

    private val _movieDetails = MutableStateFlow<Result<MovieDetails>?>(null)
    val movieDetails = _movieDetails.asStateFlow()

    val season = mutableStateOf<List<Season>>(emptyList())

    val similars = mutableStateOf<List<Similar>>(emptyList())

    init {
        savedStateHandle.get<Int>("movieId")?.let { id ->
            movieId.intValue = id
            loadMovieDetails()
        }
    }

    private fun loadMovieDetails() = viewModelScope.launch {
        val result = getMovieDetailsUseCase(movieId.intValue)
        result.onSuccess { details ->
            _movieDetails.value = Result.success(details)
            if (details.serial == true) {
                loadSeason()
                loadSimilars()
            }
        }
        result.onFailure { error ->
            _movieDetails.value = Result.failure(error)
        }
    }

    fun loadImages() = getImagesUseCase(movieId.intValue, ImagesType.STILL).cachedIn(viewModelScope)

    private fun loadSeason() = viewModelScope.launch {
        season.value = getSeasonUseCase(movieId.intValue)
    }

    private fun loadSimilars() = viewModelScope.launch {
        similars.value = getSimilarsUseCase(movieId.intValue)
    }
}