package com.example.ui_home.gallery_list_page

import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.domain.models.Image
import com.example.domain.usecase.GetImagesUseCase
import com.example.domain.utlis.ImagesType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GalleryListViewModel @Inject constructor(
    private val getImagesUseCase: GetImagesUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val movieId = mutableIntStateOf(0)

    private val _selectedFilterImages = MutableStateFlow<ImagesType>(ImagesType.STILL)
    val selectedFilterImages = _selectedFilterImages.asStateFlow()

    private val _images = MutableStateFlow<PagingData<Image>>(PagingData.empty())
    val images = _images.asStateFlow()

    init {
        savedStateHandle.get<Int>("movieId")?.let {
            movieId.intValue = it

            loadImages()
        }
    }

    fun setFilterImages(filter: ImagesType) {
        _selectedFilterImages.value = filter
        loadImages()
    }

    private fun loadImages() = viewModelScope.launch {
        getImagesUseCase(movieId.intValue, _selectedFilterImages.value)
            .cachedIn(viewModelScope)
            .collectLatest { pagingData ->
                _images.value = pagingData
            }
    }
}