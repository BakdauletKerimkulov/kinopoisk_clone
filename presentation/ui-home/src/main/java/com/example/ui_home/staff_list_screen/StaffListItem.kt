package com.example.ui_home.staff_list_screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.common.FullScreenImageDialog
import com.example.common.GlideImageWithPreview
import com.example.domain.models.Staff

@Composable
fun StaffListItem(
    modifier: Modifier = Modifier,
    person: Staff,
    onStaffClick: (Int) -> Unit
) {
    var showPersonImage by remember { mutableStateOf(false) }

    if (showPersonImage) {
        FullScreenImageDialog(
            imageLink = person.posterUrl,
            onDismiss = { showPersonImage = false }
        )
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .clickable(onClick = { onStaffClick(person.staffId) })
            .clip(RoundedCornerShape(8.dp))
    ) {
        GlideImageWithPreview(
            imageLink = person.posterUrl,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(height = 130.dp, width = 100.dp)
                .clickable(onClick = { showPersonImage = true })
                .clip(RoundedCornerShape(topEnd = 8.dp, bottomEnd = 8.dp))
        )

        Column(
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.CenterVertically)
        ) {
            Text(
                person.nameRu ?: person.nameEn ?: "Неизвестно",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                person.description ?: person.professionText,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
            )
        }
    }
}