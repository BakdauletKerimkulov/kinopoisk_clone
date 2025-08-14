package com.example.ui_home.film_page.modules

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

@Composable
fun DescriptionModule(
    modifier: Modifier = Modifier,
    shortDescription: String?,
    description: String?
) {
    var isExpanded by remember { mutableStateOf(false) }

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        shortDescription?.let { Text(it) } ?: ""
        description?.let {
            val isExpandable = it.length > 200

            Text(
                text = it,
                maxLines = if (isExpandable && !isExpanded) 4 else Int.MAX_VALUE,
                fontWeight = FontWeight.SemiBold,
                overflow = TextOverflow.Ellipsis,
                modifier = if (isExpandable) {
                    Modifier
                        .animateContentSize()
                        .clickable { isExpanded = !isExpanded }
                } else Modifier
            )
        } ?: ""
    }
}