package com.example.ui_home.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui_home.R

@Composable
fun RowButtons(
    modifier: Modifier = Modifier,
    iconTint: Color = MaterialTheme.colorScheme.onSurface,
    onButtonClick: (Buttons) -> Unit
) {
    val buttons = Buttons.entries.toTypedArray()

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(bottom = 8.dp)
    ) {
        buttons.forEach { button ->
            IconButton(onClick = { onButtonClick(button) }, modifier = modifier.size(36.dp)) {
                Icon(
                    painter = painterResource(button.icon),
                    contentDescription = button.text,
                    tint = iconTint,
                    modifier = Modifier.alpha(0.6f)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RowButtonsPreview() {
    RowButtons(
        onButtonClick = {}
    )
}

enum class Buttons(val text: String, val icon: Int) {
    LIKE("Like", R.drawable.baseline_favorite_border_24),
    BOOKMARK("Bookmark", R.drawable.baseline_bookmark_border_24),
    VIEWED("Viewed", R.drawable.baseline_visibility_off_24),
    SHARE("Share", R.drawable.baseline_share_24),
    MORE("More button", R.drawable.baseline_more_horiz_24)
}