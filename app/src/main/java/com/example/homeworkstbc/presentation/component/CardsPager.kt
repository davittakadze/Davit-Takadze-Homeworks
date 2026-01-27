package com.example.homeworkstbc.presentation.component

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.fontscaling.MathUtils.lerp
import coil.compose.AsyncImage
import com.example.homeworkstbc.R
import com.example.homeworkstbc.presentation.screen.cards.model.Card
import com.example.homeworkstbc.presentation.theme.GrayStar
import com.example.homeworkstbc.presentation.theme.Radius.radius24
import com.example.homeworkstbc.presentation.theme.Spacing.space6
import com.example.homeworkstbc.presentation.theme.Typography
import com.example.homeworkstbc.presentation.theme.White
import kotlin.math.abs

@SuppressLint("RestrictedApi")
@Composable
fun CardsPager(
    cards: List<Card> = emptyList(),
) {
    val pagerState = rememberPagerState(pageCount = { cards.size })

    HorizontalPager(
        state = pagerState,
        contentPadding = PaddingValues(horizontal = 48.dp),
        pageSpacing = 16.dp
    ) { page ->
        val pageOffset = (pagerState.currentPage - page) +
                pagerState.currentPageOffsetFraction

        val card = cards[page]

        Card(
            modifier = Modifier
                .graphicsLayer {
                    scaleX = lerp(0.85f, 1f, 1f - abs(pageOffset))
                    scaleY = lerp(0.85f, 1f, 1f - abs(pageOffset))
                    translationY = lerp(40f, 0f, 1f - abs(pageOffset))
                    alpha = lerp(0.6f, 1f, 1f - abs(pageOffset))
                }
                .fillMaxWidth()
                .height(540.dp)
                .width(305.dp),
            shape = RoundedCornerShape(radius24)
        ) {
            Box {
                AsyncImage(
                    model = card.photo,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 33.dp),
                    verticalArrangement = Arrangement.Top
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(R.drawable.ic_location),
                                contentDescription = null,
                                tint = White
                            )

                            Text(
                                modifier = Modifier.padding(start = 8.dp),
                                text = card.location,
                                style = Typography.titleMedium,
                                color = White
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(R.drawable.ic_fire),
                                contentDescription = null,
                                tint = White
                            )
                            Text(
                                modifier = Modifier.padding(start = 8.dp),
                                text = card.number,
                                style = Typography.titleMedium,
                                color = White
                            )
                        }
                    }
                }
                Text(
                    text = card.title,
                    style = Typography.headlineLarge,
                    color = White,
                    modifier = Modifier
                        .padding(bottom = 100.dp, start = 24.dp)
                        .align(Alignment.BottomStart)
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 43.dp)
                        .align(Alignment.BottomStart)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "$".plus(card.price),
                                style = Typography.bodyMedium,
                                color = White
                            )
                        }

                        Row {
                            repeat(5) { index ->
                                Spacer(modifier = Modifier.width(space6))

                                Icon(
                                    painter = painterResource(R.drawable.ic_star),
                                    contentDescription = null,
                                    tint = if (index < card.stars) White else GrayStar
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}