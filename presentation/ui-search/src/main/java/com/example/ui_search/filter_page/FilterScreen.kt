package com.example.ui_search.filter_page

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.SavedStateHandle
import com.example.common.BackButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.Dp
import com.example.domain.models.Country
import com.example.domain.models.Genre
import com.example.ui_search.search_page.SearchViewModel
import com.example.ui_search.genre_and_country_choose_page.UiCountry
import com.example.ui_search.genre_and_country_choose_page.UiGenre
import com.example.ui_search.genre_and_country_choose_page.UiSelectableItem
import com.example.ui_search.mappers.toUiCustomFilters
import com.example.ui_search.parcelizemodel.UiCustomFilters
import kotlinx.coroutines.launch
import java.time.Year

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterScreen(
    modifier: Modifier = Modifier,
    viewModel: SearchViewModel = hiltViewModel(),
    savedStateHandle: SavedStateHandle,
    onBackClick: () -> Unit = {},
    onFiltersClick: (String) -> Unit = {},
    onApplyClick: (UiCustomFilters) -> Unit = {}
) {
    val filtersState = viewModel.filters.value

    var genreName = viewModel.selectedGenre.value
    var countryName = viewModel.selectedCountry.value

    val currentYear = Year.now().value

    val years = (1895..currentYear + 5).toList()

    var showBottomSheet by remember { mutableStateOf(false) }

    val selectedItem by savedStateHandle.getStateFlow<UiSelectableItem?>("selectedItem", null)
        .collectAsState()

    LaunchedEffect(selectedItem) {
        selectedItem?.let { item ->
            when (item) {
                is UiGenre -> viewModel.setGenre(Genre(item.id, item.name))
                is UiCountry -> viewModel.setCountry(Country(item.id, item.name))
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Настройки поиска") },
                navigationIcon = {
                    BackButton(onBackClick = onBackClick)
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier.padding(innerPadding)
        ) {

            CustomSingleChoiceSegmentedButtonRow(
                headText = "Показывать", options = listOf("Все", "Фильмы", "Сериалы")
            ) { movieType ->
                viewModel.setMovieType(movieType)
            }

            FilterRow(
                text = "Жанр",
                value = genreName ?: ""
            ) {
                onFiltersClick("genres")
            }

            HorizontalDivider()

            FilterRow(
                text = "Страна",
                value = countryName ?: ""
            ) {
                onFiltersClick("countries")
            }

            HorizontalDivider()

            FilterRow(
                text = "Год",
                value = "с ${filtersState.yearFrom.coerceIn(years.first(), years.last())} " +
                        "до ${filtersState.yearTo.coerceIn(years.first(), years.last())}"
            ) {
                showBottomSheet = true
            }

            HorizontalDivider()

            Column(
                modifier = Modifier.padding(vertical = 10.dp)
            ) {
                FilterRow(
                    text = "Рейтинг",
                    value = if (filtersState.ratingTo == 10 && filtersState.ratingFrom == 0)
                        "любой"
                    else if (filtersState.ratingFrom == filtersState.ratingTo)
                        "${filtersState.ratingFrom}+"
                    else
                        "с ${filtersState.ratingFrom} до ${filtersState.ratingTo}",
                    modifier = Modifier.clickable(enabled = false, onClick = {})
                )

                //Ползунок
                RangeSlider(
                    modifier = Modifier.padding(horizontal = 32.dp),
                    value = filtersState.ratingFrom.toFloat()..filtersState.ratingTo.toFloat(),
                    onValueChange = { range -> viewModel.updateRatingRange(range) },
                    valueRange = 0f..10f,
                    steps = 9,
                    startThumb = {
                        DefaultThumbShape()
                    },
                    endThumb = {
                        DefaultThumbShape()
                    },
                    track = { rangeSliderState ->
                        val activeTrackColor = MaterialTheme.colorScheme.primary

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(4.dp)
                                .background(MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                val start = rangeSliderState.activeRangeStart
                                val end = rangeSliderState.activeRangeEnd
                                val width = size.width
                                val height = size.height

                                val startPx =
                                    start / rangeSliderState.valueRange.endInclusive * width
                                val endPx = end / rangeSliderState.valueRange.endInclusive * width

                                drawRect(
                                    color = activeTrackColor,
                                    topLeft = Offset(startPx, 0f),
                                    size = Size(endPx - startPx, height)
                                )
                            }
                        }
                    }
                )
            }

            HorizontalDivider()

            CustomSingleChoiceSegmentedButtonRow(
                modifier = Modifier.padding(vertical = 16.dp),
                headText = "Сортировать по", options = listOf("Дата", "Популярность", "Рейтинг")
            ) { sortType ->
                viewModel.setSortType(sortType)
            }

            Button(
                onClick = {
                    onApplyClick(filtersState.toUiCustomFilters())
                    Log.d("FilterScreen", "Applying filters: ${filtersState.toUiCustomFilters()}")
                },
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 32.dp)
            ) {
                Text("Применить")
            }

            if (showBottomSheet) {
                YearRangeBottomSheet(
                    onDismiss = { showBottomSheet = false },
                    onConfirm = { newStartYear, newEndYear ->
                        viewModel.setYearsRange(newStartYear, newEndYear)
                        viewModel.setYearsRange(newStartYear, newEndYear)
                        showBottomSheet = false
                    },
                    startYear = years.first(),
                    endYear = years.last(),
                    years = years
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun YearRangeBottomSheet(
    startYear: Int,
    endYear: Int,
    years: List<Int>,
    onDismiss: () -> Unit,
    onConfirm: (startYear: Int, endYear: Int) -> Unit
) {
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()

    // Ограничиваем начальные значения диапазоном years
    var selectedStartYear by remember { mutableIntStateOf(startYear.coerceIn(years.first(), years.last())) }
    var selectedEndYear by remember { mutableIntStateOf(endYear.coerceIn(years.first(), years.last())) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Выберите период",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Row(
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                SetYearRow(
                    label = "От",
                    selectedYear = selectedStartYear,
                    onYearChange = { selectedStartYear = it },
                    years = years,
                    modifier = Modifier.padding(bottom = 8.dp),
                    filterYears = { it.filter { year -> year <= selectedEndYear } },
                    onYearSelected = {
                        if (selectedStartYear > selectedEndYear) {
                            selectedEndYear = selectedStartYear
                        }
                    },
                )

                Spacer(Modifier.padding(16.dp))

                SetYearRow(
                    label = "До",
                    selectedYear = selectedEndYear,
                    onYearChange = { selectedEndYear = it },
                    years = years,
                    modifier = Modifier.padding(bottom = 8.dp),
                    filterYears = { it.filter { year -> year >= selectedStartYear } },
                    onYearSelected = {
                        if (selectedEndYear < selectedStartYear) {
                            selectedStartYear = selectedEndYear
                        }
                    }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                TextButton(onClick = {
                    scope.launch { sheetState.hide() }.invokeOnCompletion { onDismiss() }
                }) {
                    Text("Отмена")
                }
                Button(onClick = {
                    onConfirm(selectedStartYear, selectedEndYear)
                    scope.launch { sheetState.hide() }.invokeOnCompletion { onDismiss() }
                }) {
                    Text("Подтвердить")
                }
            }
        }
    }
}

@Composable
fun SetYearRow(
    label: String,
    selectedYear: Int,
    onYearChange: (Int) -> Unit,
    years: List<Int>,
    modifier: Modifier = Modifier,
    filterYears: (List<Int>) -> List<Int> = { it }, //Функция фильтрации годов
    onYearSelected: () -> Unit,
    dropdownHeight: Dp = 300.dp
) {

    var expanded by remember { mutableStateOf(false) }
    val filteredYears = filterYears(years)
    val dropdownItemHeight = 48.dp
    val menuHeight = minOf((filteredYears.size * dropdownItemHeight.value).dp, dropdownHeight)
    val scrollState = rememberScrollState()

    LaunchedEffect(expanded) {
        if (expanded && filteredYears.isNotEmpty()) {
            scrollState.scrollTo(scrollState.maxValue)
        }
    }

    Row(
        modifier = modifier.padding(bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "$label: ", style = MaterialTheme.typography.bodyLarge)
        Box {
            OutlinedButton(onClick = { expanded = true }) {
                Text(text = selectedYear.toString())
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier
                    .systemBarsPadding()
                    .height(menuHeight),
                scrollState = scrollState
            ) {
                if (filteredYears.isEmpty()) {
                    DropdownMenuItem(
                        text = { Text("Нет доступных годов") },
                        onClick = { }
                    )
                } else {
                    filteredYears.forEach { year ->
                        DropdownMenuItem(
                            text = { Text(year.toString()) },
                            onClick = {
                                onYearChange(year)
                                expanded = false
                                onYearSelected()
                            }
                        )
                    }
                }
            }
        }
    }
}