package com.example.ui_home.staff_details_page

import android.util.Log
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.models.Film
import com.example.domain.models.Movie
import com.example.domain.models.Person
import com.example.domain.usecase.GetStaffUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StaffDetailsViewModel @Inject constructor(
    private val getStaffUseCase: GetStaffUseCase,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {
    private val staffId = mutableIntStateOf(0)
    val person = mutableStateOf<Result<Person>?>(null)
    private val _bestMovies = MutableStateFlow<List<Movie>>(emptyList())
    val bestMovies = _bestMovies.asStateFlow()

    private val bestFilmIds = mutableStateListOf<Int>()
    private val filmIds = mutableStateListOf<Int>()
    val getFilmIds get() = filmIds

    init {
        savedStateHandle.get<Int>("staffId")?.let { id ->
            staffId.intValue = id
            Log.d("StaffDetailsViewModel", "Initializing with staffId: $id")

            loadPerson()
        }
    }

    fun loadPerson() = viewModelScope.launch {
        val result = getStaffUseCase.getPersonById(staffId.intValue)
        person.value = result

        result.onSuccess { person ->
            bestFilmIds.clear()
            bestFilmIds.addAll(
                person.films.filterByRatingAndDistinct()
                .sortedByDescending { it.rating }.take(10).map { it.filmId })

            filmIds.clear()
            filmIds.addAll(person.films.distinctBy { it.filmId }.map { it.filmId })
            Log.d("StaffDetailsViewModel", "filmIds: $filmIds")
            loadBestMovies()
        }.onFailure { error ->
            Log.e("StaffDetailsViewModel", "Error loading person: ${error.message}")
        }
    }

    //Загрузка топ 10 фильмов
    private fun loadBestMovies() = viewModelScope.launch {
        getStaffUseCase.getFilmsOfActor(bestFilmIds)
            .collect { movies ->
                _bestMovies.value = movies
            }
    }
}

fun List<Film>.filterByRatingAndDistinct(): List<Film> {
    return filter { it.rating != null }.distinctBy { it.filmId }
}

fun List<Film>.filterByProfessionAndDistinct(profession: String): List<Film> {
    return filter { it.professionKey == profession }.distinctBy { it.filmId }
        .sortedByDescending { it.rating }
}

fun List<Film>.filterByDescriptionAndDistinct(descriptionSubstring: String): List<Film> {
    return filter { it.description?.contains(descriptionSubstring) == true }.distinctBy { it.filmId }
        .sortedByDescending { it.rating }
}