package com.example.ui_home.utils

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui_home.filmography_page.FilmographyViewModel

@Composable
fun SingleSelectedChipGroupWithIndex(
    chipLabels: List<FilmographyViewModel.ChipItem>,
    selectedFilter: FilmographyViewModel.ChipItem,
    chipCounts: Map<FilmographyViewModel.ChipItem, Int>,
    onChipClick: (FilmographyViewModel.ChipItem) -> Unit
) {
    LazyRow(
        modifier = Modifier.padding(bottom = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
       itemsIndexed(chipLabels, key = { index, _ -> index }) { _, label ->
           FilterChip(
               shape = RoundedCornerShape(16.dp),
               selected = selectedFilter == label,
               onClick = { onChipClick(label) },
               label = {
                   TextIntoChip(
                       label = label.label,
                       count = chipCounts[label] ?: 0
                   )
               }
           )
       }
    }
}

@Composable
fun TextIntoChip(
    label: String,
    count: Int
) {
    Row {
        Text(text = label)
        Spacer(modifier = Modifier.width(4.dp))
        Text(text = count.toString(), color = Color.LightGray)
    }
}

@Preview(showBackground = true)
@Composable
fun TextIntoChipPreview() {
    TextIntoChip(label = "Фильмография", count = 10)
}