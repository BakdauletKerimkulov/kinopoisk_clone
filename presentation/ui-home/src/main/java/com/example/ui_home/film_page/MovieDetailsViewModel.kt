package com.example.ui_home.film_page

import android.util.Log
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.domain.models.Image
import com.example.domain.models.Movie
import com.example.domain.models.MovieDetails
import com.example.domain.models.Season
import com.example.domain.models.Similar
import com.example.domain.models.Staff
import com.example.domain.usecase.GetImagesUseCase
import com.example.domain.usecase.GetMovieDetailsUseCase
import com.example.domain.usecase.GetSeasonUseCase
import com.example.domain.usecase.GetSimilarsUseCase
import com.example.domain.usecase.GetStaffUseCase
import com.example.domain.utlis.ImagesType
import com.example.domain.usecase.GetMovieCollectionUseCase
import com.example.ui_home.film_page.modules.Button
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDetailsViewModel @Inject constructor(
    private val getMovieDetailsUseCase: GetMovieDetailsUseCase,
    private val getSimilarUseCase: GetSimilarsUseCase,
    private val getImagesUseCase: GetImagesUseCase,
    private val getSeasonUseCase: GetSeasonUseCase,
    private val getStaffUseCase: GetStaffUseCase,
    private val getMovieCollectionUseCase: GetMovieCollectionUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val movieId = mutableIntStateOf(0)

    private val _movieDetails = MutableStateFlow<Result<MovieDetails>?>(null)
    val movieDetails = _movieDetails.asStateFlow()

    private val _images = MutableStateFlow<PagingData<Image>>(PagingData.empty())
    val images = _images.asStateFlow()

    private val _buttonState = MutableStateFlow<Map<Button, Boolean>>(emptyMap())
    val buttonState = _buttonState.asStateFlow()

    private val commonStaff = mutableStateOf<List<Staff>>(emptyList())
    val similar = mutableStateOf<List<Similar>>(emptyList())
    val isCollectionBottomSheetOpen = mutableStateOf(false)

    private val _seasonFlow = MutableStateFlow<List<Season>>(emptyList())
    val seasonCount = _seasonFlow.map { it.size }

    private val _selectedSeason = MutableStateFlow(1)
    val selectedSeason = _selectedSeason.asStateFlow()

    val filteredSeasonFlow = combine(_seasonFlow, _selectedSeason) { seasons, selectedSeason ->
        seasons.firstOrNull { it.number == selectedSeason }?.episodes ?: emptyList()
    }
    val episodeCount = _seasonFlow.map { seasons -> seasons.sumOf { it.episodes.size } }

    private val _actors = MutableStateFlow<List<Staff>>(emptyList())
    val actors = _actors.asStateFlow()

    private val _staff = MutableStateFlow<List<Staff>>(emptyList())
    val staff = _staff.asStateFlow()

    init {
        Log.d("MovieDetailsViewModel", "MovieDetailsViewModel initialized")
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
            }
            loadSimilars()
            loadStaff()
            loadImages()
            loadCollectionStates()
        }

        result.onFailure { error ->
            _movieDetails.value = Result.failure(error)
        }
    }

    private fun loadCollectionStates() = viewModelScope.launch {
        val buttons = listOf(Button.LIKE, Button.BOOKMARK, Button.VIEWED)

        val flows = buttons.mapNotNull { button ->
            val collectionName = when (button) {
                Button.LIKE -> "Любимые"
                Button.BOOKMARK -> "Хочу посмотреть"
                Button.VIEWED -> "Просмотрено"
                else -> return@mapNotNull null
            }

            val collectionId = getMovieCollectionUseCase.getCollectionByName(collectionName)
            collectionId?.let {
                getMovieCollectionUseCase.isMovieInCollection(collectionId, movieId.intValue)
                    .map { inCollection -> button to inCollection }
            }
        }

        combine(flows) { states ->
            val map = mutableMapOf<Button, Boolean>()
            states.forEach { (button, inCollection) ->
                map[button] = inCollection
            }
            map.toMap()
        }.collect { map ->
            _buttonState.value = map
            Log.d("MovieDetailsViewModel", "Button state updated: $map")
        }
    }

    private fun loadSeason() = viewModelScope.launch {
        _seasonFlow.value = getSeasonUseCase(movieId.intValue)
    }

    private fun loadImages() = viewModelScope.launch {
        getImagesUseCase(movieId.intValue, ImagesType.STILL).cachedIn(viewModelScope)
            .collect { pagingData ->
                _images.value = pagingData
            }
    }

    fun setSeason(season: Int) = viewModelScope.launch {
        _selectedSeason.value = season
    }

    private fun loadSimilars() = viewModelScope.launch {
        similar.value = getSimilarUseCase(movieId.intValue)
    }

    fun loadStaff() = viewModelScope.launch {
        val loadStaff = getStaffUseCase(movieId.intValue)
        commonStaff.value = loadStaff
        _actors.value = loadStaff.filter { it.professionKey == "ACTOR" }
        _staff.value = loadStaff.filter { it.professionKey != "ACTOR" }
    }

    fun onRowButtonClick(button: Button, movie: Movie) = viewModelScope.launch {
        val collectionName = when (button) {
            Button.LIKE -> "Любимые"
            Button.BOOKMARK -> "Хочу посмотреть"
            Button.VIEWED -> "Просмотрено"
            else -> return@launch
        }

        val collectionId = getMovieCollectionUseCase.getCollectionByName(collectionName)
            ?: return@launch

        if (!getMovieCollectionUseCase.isMovieExists(movie.kinopoiskId)) {
            getMovieCollectionUseCase.addMovie(movie)
        }

        if (buttonState.value[button] == true) {
            getMovieCollectionUseCase.removeMovieFromCollection(movie.kinopoiskId, collectionId)
        } else {
            getMovieCollectionUseCase.addMovieToCollection(movie.kinopoiskId, collectionId)
        }

        loadCollectionStates()
    }

    fun retryLoadMovie() {
        loadMovieDetails()
    }
}