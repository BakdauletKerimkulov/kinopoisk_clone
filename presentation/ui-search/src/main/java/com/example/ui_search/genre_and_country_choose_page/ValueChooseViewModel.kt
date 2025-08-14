package com.example.ui_search.genre_and_country_choose_page

import android.os.Parcelable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.usecase.GetGenresAndCountriesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.parcelize.Parcelize
import java.lang.Exception
import javax.inject.Inject

@HiltViewModel
class ValueChooseViewModel @Inject constructor(
    private val getGenresAndCountriesUseCase: GetGenresAndCountriesUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val _uiState = MutableStateFlow(ValueChooseUiState())
    val uiState: StateFlow<ValueChooseUiState> = _uiState.asStateFlow()

    var argument by mutableStateOf("")
        private set

    private var searchQuery = ""

    init {
        savedStateHandle.get<String>("argument")?.let {
            argument = it
            loadData()
        }
    }

    fun onSearchQueryChange(query: String) {
        searchQuery = query
        viewModelScope.launch {
            delay(300)
            updateFilteredItems()
        }
    }

    private fun loadData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                val result = getGenresAndCountriesUseCase()

                val items = when (argument) {
                    "genres" -> result.genres.filter { it.genre != "" }.map { UiGenre(it.id, it.genre) }
                    "countries" -> result.countries.map { UiCountry(it.id, it.country) }
                    else -> emptyList()
                }

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        items = items,
                        filteredItems = items
                    )
                }

            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Не удалось загрузить данные"
                    )
                }
            }
        }
    }

    private fun updateFilteredItems() {
        val query = searchQuery.trim()
        _uiState.update {
            it.copy(
                filteredItems = if (query.isEmpty()) it.items
                else it.items.filter { item -> item.name.contains(query, ignoreCase = true) }
            )
        }
    }
}

data class ValueChooseUiState(
    val isLoading: Boolean = false,
    val items: List<UiSelectableItem> = emptyList(),
    val filteredItems: List<UiSelectableItem> = emptyList(),
    val error: String? = null
)

interface UiSelectableItem : Parcelable {
    val id: Int?
    val name: String
}

@Parcelize
data class UiGenre(override val id: Int?, val genre: String) : UiSelectableItem {
    override val name: String get() = genre
}

@Parcelize
data class UiCountry(override val id: Int?, val country: String) : UiSelectableItem {
    override val name: String get() = country
}