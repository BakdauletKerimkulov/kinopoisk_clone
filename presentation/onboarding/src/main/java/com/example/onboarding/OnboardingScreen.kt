package com.example.onboarding

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.common.R
import com.example.domain.repository.PreferencesRepository
import kotlin.math.absoluteValue

@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    prefsRepository: PreferencesRepository,
    onSkipClick: () -> Unit,
) {
    val slides = listOf<SlideItem>(
        SlideItem(
            description = "Узнавай о премьерах",
            imageResId = R.drawable.onboarding_home_item
        ),
        SlideItem(
            description = "Создавай собственные коллекции",
            imageResId = R.drawable.onboarding_family_item
        ),
        SlideItem(
            description = "Делись с друзьями",
            imageResId = R.drawable.onboarding_scooter_item
        )
    )
    val pagerState = rememberPagerState(pageCount = { slides.size })

    LaunchedEffect(pagerState.currentPage, pagerState.currentPageOffsetFraction) {
        if (pagerState.currentPage == slides.size - 1 && pagerState.currentPageOffsetFraction > 0.3f) {
            //Пользователь прокрутил до конца, вызываем onSkipClick
            prefsRepository.setOnboardingShown()
            onSkipClick()
        }
    }

    Column(
        modifier = Modifier.systemBarsPadding()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(top = 16.dp)
        ) {
            Text(
                text = stringResource(R.string.app_name),
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.weight(1f))

            TextButton(onClick = { onSkipClick(); prefsRepository.setOnboardingShown() }) {
                Text(text = stringResource(R.string.skip))
            }
        }

        HorizontalPager(
            state = pagerState,
            modifier = modifier,
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) { page ->
            OnboardingPage(
                slide = slides[page],
                currentPage = page,
                totalPages = slides.size,
                modifier = Modifier.graphicsLayer {
                    alpha = 1f - (pagerState.currentPageOffsetFraction).absoluteValue
                }
            )
        }
    }

    BackHandler {
        onSkipClick()
    }
}