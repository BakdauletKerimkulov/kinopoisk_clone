package com.example.ui_home.film_page.modules

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.palette.graphics.Palette
import com.example.common.MyCoilImage
import com.example.common.R
import com.example.common.movieDetails
import com.example.domain.models.MovieDetails
import com.example.ui_home.film_page.MovieDetailsViewModel
import com.example.ui_home.film_page.movie_collections_bottom_sheet.toMovie

@Composable
fun PosterModule(
    movie: MovieDetails,
    modifier: Modifier = Modifier,
    viewModel: MovieDetailsViewModel,
    onImageClick: (String) -> Unit = {},
    onBottomShitClick: (Boolean) -> Unit
) {
    val isDarkTheme = isSystemInDarkTheme()
    val colorPalette = remember { mutableStateOf<Palette?>(null) }
    val context = LocalContext.current

    var showShareDialog by remember { mutableStateOf(false) }
    val buttonState = viewModel.buttonState.collectAsState().value

    val vibrantColor = when (isDarkTheme) {
        true -> colorPalette.value?.darkVibrantSwatch?.rgb?.let { Color(it) } ?: Color.LightGray
        false -> colorPalette.value?.lightVibrantSwatch?.rgb?.let { Color(it) } ?: Color.LightGray
    }

    val mutedColor = when (isDarkTheme) {
        true -> colorPalette.value?.darkMutedSwatch?.rgb?.let { Color(it) } ?: Color.DarkGray
        false -> colorPalette.value?.lightMutedSwatch?.rgb?.let { Color(it) } ?: Color.DarkGray
    }

    val titleColor = when (isDarkTheme) {
        true -> colorPalette.value?.darkMutedSwatch?.bodyTextColor?.let { Color(it) }
            ?: Color.LightGray

        false -> colorPalette.value?.lightMutedSwatch?.bodyTextColor?.let { Color(it) }
            ?: Color.Black
    }

    val gradient = Brush.verticalGradient(listOf(vibrantColor, mutedColor))

    val movieDescription = mainInfo(movie)

    if (showShareDialog) {
        Dialog(
            onDismissRequest = { showShareDialog = false }
        ) {
            Surface(
                modifier = Modifier
                    .widthIn(max = 300.dp)
                    .padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.background
            ) {
                Text(
                    text = movie.webUrl,
                    maxLines = 2,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(vertical = 16.dp, horizontal = 24.dp)
                )
            }
        }
    }

    Box(
        modifier = Modifier
            .background(brush = gradient)
            .clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .fillMaxWidth(),
        ) {
            MyCoilImage(
                imageLink = movie.posterUrlPreview,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .height(300.dp)
                    .width(200.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = { onImageClick(movie.posterUrl) })
            ) { palette ->
                colorPalette.value = palette
            }

            Text(
                text = movieDescription,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(vertical = 8.dp),
                fontSize = 16.sp,
                color = titleColor,
                fontWeight = FontWeight.SemiBold
            )

            RowButtons(
                iconTint = titleColor,
                state = buttonState,
            ) { button ->
                when (button) {
                    Button.LIKE -> {
                        viewModel.onRowButtonClick(button, movie.toMovie())
                        showToast(
                            context,
                            buttonState[button] == true,
                            "Добавлено в Любимое",
                            "Удалено из Любимое"
                        )
                    }

                    Button.BOOKMARK -> {
                        viewModel.onRowButtonClick(button, movie.toMovie())
                        showToast(
                            context,
                            buttonState[button] == true,
                            "Добавлено в Хочу посмотреть",
                            "Удалено из Хочу посмотреть"
                        )
                    }

                    Button.VIEWED -> {
                        viewModel.onRowButtonClick(button, movie.toMovie())
                        showToast(
                            context,
                            buttonState[button] == true,
                            "Добавлено в Просмотрено",
                            "Удалено из Просмотрено"
                        )
                    }

                    Button.SHARE -> {
                        showShareDialog = true
                    }

                    Button.MORE -> {
                        onBottomShitClick(true)
                    }
                }
            }
        }
    }
}

private fun showToast(context: Context, state: Boolean, falseText: String, trueText: String) {
    if (state)
        Toast.makeText(context, trueText, Toast.LENGTH_SHORT).show()
    else
        Toast.makeText(context, falseText, Toast.LENGTH_SHORT).show()
}


private fun mainInfo(movie: MovieDetails): String {
    val genres = movie.genres.take(2).joinToString(", ") { it.genre }
    val country = movie.countries.getOrNull(0)?.country?.let { "$it," }
    val filmLength = movie.filmLength?.let { filmLengthFormat(it) } ?: ""
    val ratingAge = movie.ratingAgeLimits?.let { ratingAgeFormat(it) } ?: ""
    val rating = movie.ratingKinopoisk?.let { "$it" } ?: ""
    val name = movie.nameRu ?: movie.nameOriginal ?: movie.nameEn ?: ""
    val year = movie.year?.let { "$it," } ?: ""

    val name1 = if (name.length > 30) name.substring(0, 30) + "..." else name

    return """
        $rating $name1 
        $year $genres
        $country $filmLength $ratingAge
    """.trimIndent()
}

private fun filmLengthFormat(filmLength: Int): String {
    val hours = filmLength / 60
    val minutes = filmLength % 60
    return if (hours > 0 && minutes == 0)
        "$hours ч,"
    else if (hours > 0)
        "$hours ч $minutes мин,"
    else
        "$minutes мин,"
}

private fun ratingAgeFormat(ratingAge: String): String {
    val match = Regex("(\\d+)$").find(ratingAge)
    return match?.groupValues?.get(1)?.plus("+") ?: "-"
}

@Preview(showBackground = true)
@Composable
private fun PosterModulePreview() {
    PosterModule(movie = movieDetails, onBottomShitClick = {}, viewModel = hiltViewModel())
}

@Composable
fun RowButtons(
    modifier: Modifier = Modifier,
    iconTint: Color = MaterialTheme.colorScheme.onSurface,
    state: Map<Button, Boolean> = emptyMap(),
    onButtonClick: (Button) -> Unit
) {
    val buttons = Button.entries.toTypedArray()

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(bottom = 8.dp)
    ) {
        buttons.forEach { button ->
            val isActive = state[button] == true

            IconButton(onClick = { onButtonClick(button) }, modifier = modifier.size(36.dp)) {
                Icon(
                    painter = when (button) {
                        Button.LIKE -> if (isActive) painterResource(R.drawable.baseline_favorite_24) else painterResource(
                            button.icon
                        )

                        Button.BOOKMARK -> if (isActive) painterResource(R.drawable.baseline_bookmark_24) else painterResource(
                            button.icon
                        )

                        Button.VIEWED -> if (isActive) painterResource(R.drawable.baseline_visibility_24) else painterResource(
                            button.icon
                        )

                        else -> painterResource(button.icon)
                    },
                    contentDescription = button.text,
                    tint = iconTint,
                    modifier = Modifier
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

enum class Button(val text: String, val icon: Int) {
    LIKE("Like", R.drawable.baseline_favorite_border_24),
    BOOKMARK("Bookmark", R.drawable.baseline_bookmark_border_24),
    VIEWED("Viewed", R.drawable.baseline_visibility_off_24),
    SHARE("Share", R.drawable.baseline_share_24),
    MORE("More button", R.drawable.baseline_more_horiz_24)
}