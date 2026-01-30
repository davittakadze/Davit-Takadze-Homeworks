package com.example.homeworkstbc.presentation.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.homeworkstbc.R

private val sfProDisplay = FontFamily(Font(R.font.sf_pro_display))

data class CustomTypography(
    val medium: TextStyle,
    val small: TextStyle,
)

val AppTypography = CustomTypography(
    medium = TextStyle(
        fontFamily = sfProDisplay,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),
    small = TextStyle(
        fontFamily = sfProDisplay,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.sp
    )
)