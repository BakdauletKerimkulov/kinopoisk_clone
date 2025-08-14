package com.example.ui_home.film_page.modules

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.common.GlideImageWithPreview
import com.example.domain.models.Staff

@Composable
fun StaffModule(
    modifier: Modifier = Modifier,
    headText: String,
    staff: List<Staff>,
    onItemClick: (Int) -> Unit,
    onMoreClick: (String) -> Unit
) {
    val displayStaffCount = minOf(staff.size, 20) // Ограничиваем до 20
    val showMoreButton = staff.size > 20 // Флаг для показа ">"

    val gridCells = if (staff.isNotEmpty()) minOf(staff.size, 4) else 1

    val staffCardHeight = 120.dp

    Column(modifier = Modifier.height(staffCardHeight * gridCells + 24.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier.padding(bottom = 16.dp)
        ) {
            Text(text = headText, fontSize = 24.sp, fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.weight(1f))

            if (showMoreButton) {
                TextButton(onClick = { onMoreClick(headText) }) {
                    Text(text = "${staff.size} >")
                }
            }
        }

        LazyHorizontalGrid(
            rows = GridCells.Fixed(gridCells),
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(displayStaffCount) { index ->
                StaffCard(
                    staff = staff[index],
                    modifier = Modifier
                        .height(staffCardHeight)
                        .width(80.dp),
                    onItemClick = onItemClick
                )
            }
        }
    }
}

@Composable
fun StaffCard(
    modifier: Modifier = Modifier,
    staff: Staff,
    onItemClick: (Int) -> Unit = {}
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .width(260.dp)
            .clickable(onClick = { onItemClick(staff.staffId) })
    ) {
        GlideImageWithPreview(
            imageLink = staff.posterUrl,
            contentScale = ContentScale.Crop,
            modifier = modifier
                .clip(RoundedCornerShape(8.dp))
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = staff.nameRu ?: staff.nameEn ?: "Неизвестно",
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = staff.description ?: staff.professionText,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun StaffModulePreview() {
    val staff = listOf(
        Staff(
            staffId = 0,
            nameRu = "Имя",
            nameEn = "Name",
            description = null,
            posterUrl = "https://via.placeholder.com/300x450.png?text=Poster",
            professionText = "Актер",
            professionKey = "ACTOR"
        ),
        Staff(
            staffId = 6,
            nameRu = "Имя",
            nameEn = "Name",
            description = "Описание",
            posterUrl = "https://via.placeholder.com/300x450.png?text=Poster",
            professionText = "Актер",
            professionKey = "ACTOR"
        ),
        Staff(
            staffId = 7,
            nameRu = "Имя",
            nameEn = "Name",
            description = "Описание",
            posterUrl = "https://via.placeholder.com/300x450.png?text=Poster",
            professionText = "Актер",
            professionKey = "ACTOR"
        )
    )
    StaffModule(staff = staff, headText = "В фильме снимались", onItemClick = {}, onMoreClick = {})
}