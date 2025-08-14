package com.example.ui_search.filter_page

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun MyFilterChip(
    modifier: Modifier = Modifier,
    categories: List<Category> = listOfCategories,
) {
    val selectedCategory = remember { mutableStateListOf<Category>() }

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        categories.forEachIndexed { index, category ->
            val shape = when (index) {
                0 -> RoundedCornerShape(topStart = 35.dp, bottomStart = 35.dp)
                categories.lastIndex -> RoundedCornerShape(topEnd = 35.dp, bottomEnd = 35.dp)
                else -> RoundedCornerShape(0.dp)
            }

            FilterChip(
                selected = selectedCategory.contains(category),
                onClick = {
                    if (selectedCategory.contains(category)) {
                        selectedCategory.remove(category)
                    } else {
                        selectedCategory.add(category)
                    }
                },
                label = { Text(category.name) },
                modifier = Modifier.padding(0.dp),
                shape = shape,
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color.Blue,
                    selectedLabelColor = Color.White
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MyFilterChip()
}

data class Category(val id: Int, val name: String)

val listOfCategories = listOf(
    Category(1, "Category 1"),
    Category(2, "Category 2"),
    Category(3, "Category 3")
)


@Preview(showBackground = true)
@Composable
fun MyFilterChipPreview() {
    val category = remember { mutableStateOf("Вино") }

    FilterChip(
        selected = category.value == "Вино",
        onClick = { category.value = "Вино" },
        label = { Text("Вино") },
        shape = RoundedCornerShape(24.dp)
    )
}

@Composable
fun SegmentedControl(
    options: List<String>,
    selectedIndex: Int,
    onOptionSelected: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .background(Color.Black, shape = RoundedCornerShape(50))
            .border(1.dp, Color.Black, RoundedCornerShape(50)),
        horizontalArrangement = Arrangement.spacedBy(1.dp)
    ) {
        options.forEachIndexed { index, option ->
            val shape = when (index) {
                0 -> RoundedCornerShape(topStart = 50.dp, bottomStart = 50.dp)
                options.lastIndex -> RoundedCornerShape(topEnd = 50.dp, bottomEnd = 50.dp)
                else -> RoundedCornerShape(0.dp)
            }

            val isSelected = index == selectedIndex
            val backgroundColor by animateColorAsState(
                if (isSelected) Color(0xFF3B4EFF) else Color.White,
                label = "segment_bg"
            )

            val contentColor by animateColorAsState(
                if (isSelected) Color.White else Color.Black,
                label = "segment_text"
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(shape)
                    .background(backgroundColor)
                    .clickable { onOptionSelected(index) }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = option,
                    color = contentColor,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SegmenterdControlPreview() {
    SegmentedControl(
        options = listOf("Все", "Фильмы", "Сериалы"),
        selectedIndex = 0,
        onOptionSelected = {}
    )
}