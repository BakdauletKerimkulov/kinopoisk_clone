package com.example.ui_search.filter_page

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun ChipPreview() {
    val options = listOf("Все", "Фильмы", "Сериалы")
    CustomSingleChoiceSegmentedButtonRow(headText = "хуй", options = options)
}

@Composable
fun CustomSingleChoiceSegmentedButtonRow(
    modifier: Modifier = Modifier,
    headText: String,
    options: List<String>,
    onOptionSelected: (String) -> Unit = {}
) {
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = modifier.fillMaxWidth().padding(horizontal = 32.dp)
    ) {
        Text(headText, modifier = Modifier.alpha(0.8f).padding(bottom = 16.dp))

        SingleChoiceSegmentedButtonRow(
            modifier = modifier.fillMaxWidth()
        ) {
            options.forEachIndexed { index, label ->
                SegmentedButton(
                    shape = SegmentedButtonDefaults.itemShape(
                        index = index,
                        count = options.size
                    ),
                    onClick = {
                        selectedIndex = index
                        onOptionSelected(label)
                    },
                    selected = index == selectedIndex,
                    label = { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    colors = SegmentedButtonDefaults.colors(
                        activeContentColor = MaterialTheme.colorScheme.onPrimary,
                        activeContainerColor = MaterialTheme.colorScheme.primary
                    )
                )
            }
        }
    }
}