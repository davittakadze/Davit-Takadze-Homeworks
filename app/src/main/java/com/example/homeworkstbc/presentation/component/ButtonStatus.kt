package com.example.homeworkstbc.presentation.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.homeworkstbc.presentation.theme.Typography

@Composable
fun ButtonStatus(
    onClick: () -> Unit,
    text: String,
    isSelected: Boolean,
    colorBG: Color,
    colorText: Color
) {
    Surface(
        modifier = Modifier
            .height(32.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        color = colorBG
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 20.dp), contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = colorText,
                style = Typography.bodySmall,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
            )
        }
    }
}