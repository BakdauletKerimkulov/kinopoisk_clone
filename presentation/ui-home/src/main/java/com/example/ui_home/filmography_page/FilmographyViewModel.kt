package com.example.ui_home.filmography_page

import android.util.Log
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.models.Movie
import com.example.domain.usecase.GetStaffUseCase
import com.example.ui_home.staff_details_page.filterByDescriptionAndDistinct
import com.example.ui_home.staff_details_page.filterByProfessionAndDistinct
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FilmographyViewModel @Inject constructor(
    private val getStaffUseCase: GetStaffUseCase,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {
    private val staffId = mutableIntStateOf(0)

    private val _allMovies = MutableStateFlow<List<Movie>>(emptyList())

    //Список всех фильмов
    private val _filmIds = mutableStateListOf<Int>()
    private val actorListIds = mutableStateListOf<Int>()
    private val himselfListIds = mutableStateListOf<Int>()
    private val dubbingActorListIds = mutableStateListOf<Int>()
    private val herselfListIds = mutableStateListOf<Int>()

    // Перечисление для чипов
    enum class ChipItem(val label: String) {
        ACTOR("Актер"),
        HIMSELF("Актер: играет себя"),
        HERSELF("Актриса: играет себя"),
        DUBBINGACTOR("Актер дубляжа")
    }

    private val _selectedFilter = MutableStateFlow<ChipItem>(ChipItem.ACTOR)
    val selectedFilter = _selectedFilter.asStateFlow()

    private val _chipCount = MutableStateFlow<Map<ChipItem, Int>>(emptyMap())
    val chipCount = _chipCount.asStateFlow()

    val filteredMovies = combine(_allMovies, selectedFilter) { movies, filter ->
        when (filter) {
            ChipItem.ACTOR -> movies.filter { it.kinopoiskId in actorListIds }
            ChipItem.DUBBINGACTOR -> movies.filter { it.kinopoiskId in dubbingActorListIds }
            ChipItem.HIMSELF -> movies.filter { it.kinopoiskId in himselfListIds }
            ChipItem.HERSELF -> movies.filter { it.kinopoiskId in herselfListIds }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Companion.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    init {
        savedStateHandle.get<Int>("staffId")?.let {
            staffId.intValue = it

            loadPerson()
        }
    }

    private fun loadPerson() {
        viewModelScope.launch {
            val result = getStaffUseCase.getPersonById(staffId.intValue)

            result.onSuccess { person ->
                _filmIds.clear()
                _filmIds.addAll(person.films.distinctBy { it.filmId }.map { it.filmId })

                actorListIds.clear()
                actorListIds.addAll(
                    //Фильтруем айди по professionKey == ACTOR и удаляем те, что содержат "озвучка" в description
                    person.films.filterByProfessionAndDistinct("ACTOR").filter { !it.description.orEmpty().contains("озвучка") }.map { it.filmId })

                himselfListIds.clear()
                himselfListIds.addAll(
                    person.films.filterByProfessionAndDistinct("HIMSELF").map { it.filmId })

                dubbingActorListIds.clear()
                dubbingActorListIds.addAll(
                    person.films.filterByDescriptionAndDistinct("озвучка").map { it.filmId })

                herselfListIds.clear()
                herselfListIds.addAll(
                    person.films.filterByProfessionAndDistinct("HERSELF").map { it.filmId })

                // Обновляем количество для чипов
                _chipCount.value = mapOf(
                    ChipItem.ACTOR to actorListIds.size,
                    ChipItem.HIMSELF to himselfListIds.size,
                    ChipItem.HERSELF to herselfListIds.size,
                    ChipItem.DUBBINGACTOR to dubbingActorListIds.size
                )

                loadAllFilms()

                Log.d("FilmographyViewModel", "Total film IDs: $_filmIds")
                Log.d("FilmographyViewModel", "AllFilterSize: ${actorListIds.size}, ${dubbingActorListIds.size}, ${himselfListIds.size}, ${herselfListIds.size}")
            }.onFailure { error ->
                Log.e("FilmographyViewModel", "Error loading person: ${error.message}")
            }
        }
    }

    //Загрузка всех фильмов
    fun loadAllFilms() = viewModelScope.launch {
        Log.d("FilmographyViewModel", "loadAllMovies() called with filmIds size: ${_filmIds.size}")
        getStaffUseCase.getFilmsOfActor(_filmIds)
            .collect { movies ->
                _allMovies.value = _allMovies.value + movies
                Log.d("FilmographyViewModel", "allMoviesSize: ${_allMovies.value.size}, loaded batch size: ${movies.size}")
            }
    }

    fun setFilter(label: ChipItem) {
        _selectedFilter.value = label
    }
}