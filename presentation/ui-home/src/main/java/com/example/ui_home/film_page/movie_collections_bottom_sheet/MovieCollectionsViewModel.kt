package com.example.ui_home.film_page.movie_collections_bottom_sheet

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.models.Movie
import com.example.domain.models.UserCollection
import com.example.domain.usecase.GetMovieCollectionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieCollectionsViewModel @Inject constructor(
    private val movieCollectionUseCase: GetMovieCollectionUseCase
) : ViewModel() {

    private val _movieCollections = MutableStateFlow<List<UserCollection>>(emptyList())
    val movieCollections: StateFlow<List<UserCollection>> = _movieCollections

    init {
        getAllCollections()
    }

    private fun getAllCollections() = viewModelScope.launch {
        movieCollectionUseCase.getAllCollections().collect { collection ->
            _movieCollections.value = collection
        }
    }

    fun addCollection(collectionName: String) = viewModelScope.launch {
        movieCollectionUseCase.addCollection(collectionName)
    }

    fun deleteCollection(collectionId: Int) = viewModelScope.launch {
        movieCollectionUseCase.removeCollection(collectionId)
    }

    fun updateCollection(collectionId: Int, newCollectionName: String) = viewModelScope.launch {
        movieCollectionUseCase.updateCollectionName(collectionId, newCollectionName)
    }

    fun addMovieToCollection(movieId: Int, collectionId: Int, movie: Movie) = viewModelScope.launch {

        if (!movieCollectionUseCase.isMovieExists(movieId)) {
            movieCollectionUseCase.addMovie(movie)
        }

        movieCollectionUseCase.addMovieToCollection(movieId = movieId, collectionId = collectionId)
    }

    //Удалить фильм из коллекции(удаляет айди)
    fun removeMovieFromCollection(movieId: Int, collectionId: Int) = viewModelScope.launch {
        movieCollectionUseCase.removeMovieFromCollection(movieId = movieId, collectionId = collectionId)
    }

    fun movieInCollection(collectionId: Int, movieId: Int) : Flow<Boolean> {
        return movieCollectionUseCase.isMovieInCollection(collectionId, movieId)
    }
}