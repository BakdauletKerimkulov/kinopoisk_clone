package com.example.ui_search.filter_page

import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun FilterRow(
    modifier: Modifier = Modifier,
    text: String,
    value: String,
    onClick: () -> Unit = {},
) {
    val isDarkTheme = isSystemInDarkTheme()
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 32.dp, vertical = 10.dp)
    ) {
        Text(text)
        Spacer(modifier = Modifier.weight(1f))
        Text(
            value,
            modifier = Modifier.alpha(0.8f),
            color = if (isDarkTheme) Color.LightGray else Color.DarkGray
        )
    }
}