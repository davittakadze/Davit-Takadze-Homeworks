package com.example.homeworkstbc.presentation.theme

import androidx.compose.ui.graphics.Color

val Black = Color(0xFF262626)
val White = Color(0xFFFFFFFF)
val Gray = Color(0xBEB0B0B0)
val Blue = Color(0xFF2128FF)

data class AppColors(
    val background: Color,
    val textPrimary: Color,
    val textSecondary: Color,
)

val LightAppColors = AppColors(
    background = White,
    textPrimary = Black,
    textSecondary = Gray,
)

val DarkAppColors = AppColors(
    background = Black,
    textPrimary = White,
    textSecondary = Gray,
)