package com.example.homeworkstbc.presentation.component

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.homeworkstbc.presentation.theme.LightGray

@Composable
fun HorizontalLine(
    modifier: Modifier = Modifier
) {
    HorizontalDivider(
        modifier = modifier,
        thickness = 0.5.dp,
        color = LightGray
    )
}