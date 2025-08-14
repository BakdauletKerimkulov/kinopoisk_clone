package com.example.ui_profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.domain.models.Movie
import com.example.domain.models.UserCollection
import com.example.domain.usecase.GetMovieCollectionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val getMovieCollectionUseCase: GetMovieCollectionUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    val viewedMoviesFlow: Flow<PagingData<Movie>> =
        getMovieCollectionUseCase.getMoviesFromCollectionPaging(3).cachedIn(viewModelScope)

    private val _moviesFlow = MutableStateFlow<PagingData<Movie>>(PagingData.empty())
    val moviesFlow = _moviesFlow.asStateFlow()

    init {
        getAllCollections()
    }

    private fun getAllCollections() = viewModelScope.launch {
        try {
            getMovieCollectionUseCase.getAllCollections()
                .map { collections -> collections.filter { it.id != 3 } }
                .collect { collections ->
                    _uiState.update { it.copy(movieCollections = collections) }
                }
        } catch (e: Exception) {
            _uiState.update { it.copy(error = e.message) }
        }
    }

    fun onDeleteCollection(collectionId: Int) = viewModelScope.launch(Dispatchers.IO) {
        getMovieCollectionUseCase.removeCollection(collectionId)
    }

    fun onDeleteViewedCollection(collectionId: Int = 3) = viewModelScope.launch(Dispatchers.IO) {
        getMovieCollectionUseCase.deleteAllMoviesInCollection(collectionId)
    }

    fun onAddCollection(collectionName: String) = viewModelScope.launch {
        getMovieCollectionUseCase.addCollection(collectionName)
    }

    fun onCollectionClick(collectionId: Int) = viewModelScope.launch {
        getMovieCollectionUseCase.getMoviesFromCollectionPaging(collectionId).cachedIn(viewModelScope)
            .collect { pagingData ->
                _moviesFlow.value = pagingData
            }
    }

    fun onChangeCollectionName(collectionId: Int, newCollectionName: String) =
        viewModelScope.launch(Dispatchers.IO) {
            getMovieCollectionUseCase.updateCollectionName(collectionId, newCollectionName)
        }
}

data class ProfileUiState(
    val movieCollections: List<UserCollection> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)