package com.example.homeworkstbc.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.homeworkstbc.R
import com.example.homeworkstbc.presentation.theme.Radius.radius20
import com.example.homeworkstbc.presentation.theme.Radius.radius25
import com.example.homeworkstbc.presentation.theme.Spacing.space12

@Composable
fun PostImageGrid(images: List<String>) {
    val imageCount = images.size
    if (imageCount == 0) return

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(254.dp)
            .clip(RoundedCornerShape(radius20)),
        horizontalArrangement = Arrangement.spacedBy(space12),
    ) {
        when (imageCount) {
            1 -> {
                ImageCoil(
                    img = images[0],
                    modifier = Modifier.fillMaxSize(),
                    placeholder = R.mipmap.img_placeholder_foreground
                )
            }

            2 -> {
                ImageCoil(
                    img = images[0],
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(radius20)),
                    placeholder = R.mipmap.img_placeholder_foreground
                )

                ImageCoil(
                    img = images[1],
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(radius20)),
                    placeholder = R.mipmap.img_placeholder_foreground
                )
            }

            else -> {
                ImageCoil(
                    img = images[0],
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(radius20)),
                    placeholder = R.mipmap.img_placeholder_foreground
                )

                Column(
                    modifier = Modifier.weight(0.6f),
                    verticalArrangement = Arrangement.spacedBy(space12)
                ) {
                    ImageCoil(
                        img = images[1],
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(radius20)),
                        placeholder = R.mipmap.img_placeholder_foreground
                    )

                    ImageCoil(
                        img = images[2],
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(radius20)),
                        placeholder = R.mipmap.img_placeholder_foreground
                    )
                }
            }
        }
    }
}


