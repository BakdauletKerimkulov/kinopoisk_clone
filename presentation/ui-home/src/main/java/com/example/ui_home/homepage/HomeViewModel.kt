package com.example.ui_home.homepage

import androidx.collection.LruCache
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.filter
import com.example.domain.models.Movie
import com.example.domain.usecase.GetMoviesUseCase
import com.example.domain.utlis.CollectionType
import com.example.domain.utlis.CustomFilters
import com.example.domain.utlis.MovieType
import com.example.ui_home.utils.countries
import com.example.ui_home.utils.genres
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MovieCollectionConfig(
    val name: String,
    val dataSource: () -> Flow<PagingData<Movie>>
)

//MVI state
data class HomeState(
    val collections: Map<String, Flow<PagingData<Movie>>> = emptyMap(),
    val isRefreshing: Boolean = false,
    val error: HomeError? = null,
    val isLoading: Boolean = false
)

enum class HomeError {
    NETWORK,
    SERVER,
    GENERIC
}

//MVI Actions
sealed class HomeAction {
    object Refresh : HomeAction()
    object Retry : HomeAction()
    object LoadCollections : HomeAction()
}

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getMoviesUseCase: GetMoviesUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()

    private val isWatchedCache = LruCache<Int, StateFlow<Boolean>>(maxSize = 100)

    private val collectionsConfig = listOf(
        MovieCollectionConfig("Премьеры") { getPremieres() },
        MovieCollectionConfig("Популярное") { getCollections(CollectionType.TOP_POPULAR_MOVIES) },
        createRandomFilterCollection(),
        MovieCollectionConfig("Топ 250") { getCollections(CollectionType.TOP_250_MOVIES) },
        createRandomFilterCollection(),
        MovieCollectionConfig("Сериалы") {
            getMoviesByFilter(CustomFilters(type = MovieType.TV_SERIES))
        }
    )

    init {
        dispatch(HomeAction.LoadCollections)
    }

    fun dispatch(action: HomeAction) {
        when (action) {
            is HomeAction.LoadCollections -> loadCollections()
            is HomeAction.Refresh -> refresh()
            is HomeAction.Retry -> retry()
        }
    }

    private fun loadCollections() {
        _state.update { it.copy(isLoading = true, error = null) }
        val collections = collectionsConfig.associate { config ->
            config.name to config.dataSource().map { pagingData ->
                pagingData.filter { movie ->
                    when (config.name) {
                        "Премьеры" -> true
                        "Популярное" -> true
                        "Топ 250" -> true
                        "Сериалы" -> true
                        else -> {
                            val (genre, country) = parseRandomCollectionName(config.name)
                            movie.genres.firstOrNull()?.genre == genre &&
                                    movie.countries.firstOrNull()?.country == country
                        }
                    }
                }
            }.cachedIn(viewModelScope)
        }
        _state.update {
            it.copy(
                isLoading = false,
                collections = collections,
                error = null
            )
        }
    }

    private fun refresh() {
        _state.update { it.copy(isRefreshing = true) }
        viewModelScope.launch {
            delay(1000)
            loadCollections()
            _state.update { it.copy(isRefreshing = false) }
        }
    }

    private fun retry() {
        _state.update { it.copy(isLoading = true, error = null) }
        viewModelScope.launch {
            loadCollections()
            _state.update { it.copy(isLoading = false, error = null) }
        }
    }

    private fun getPremieres() = getMoviesUseCase.getPremieres()

    private fun getCollections(type: CollectionType = CollectionType.TOP_POPULAR_ALL) =
        getMoviesUseCase.getCollections(type)

    private fun getMoviesByFilter(customFilters: CustomFilters) =
        getMoviesUseCase.getMoviesByFilters(customFilters)

    private fun createRandomFilterCollection(): MovieCollectionConfig {
        val randomGenre = genres.random()
        val randomCountry = countries.random()
        val filter = CustomFilters(genres = randomGenre.id, countries = randomCountry.id)
        val name = "${randomGenre.genre} ${randomCountry.country}"
        val data = getMoviesByFilter(filter)
        return MovieCollectionConfig(name) { data }
    }

    private fun parseRandomCollectionName(name: String): Pair<String, String> {
        val parts = name.split(" ")
        return if (parts.size >= 2) {
            val genre = parts[0]
            val country = parts.drop(1).joinToString(" ")
            genre to country
        } else {
            "" to ""
        }
    }

    fun getMovieFlowByName(name: String): Flow<PagingData<Movie>>? = state.value.collections[name]

    fun isWatchedFlow(movieId: Int): StateFlow<Boolean> {
        var flow = isWatchedCache[movieId]
        if (flow == null) {
            flow = getMoviesUseCase.isWatched(movieId)
                .distinctUntilChanged()
                .flowOn(Dispatchers.IO)
                .stateIn(viewModelScope, SharingStarted.Lazily, false)
            isWatchedCache.put(movieId, flow)
        }
        return flow
    }
}