package com.example.homeworkstbc.presentation.theme

import androidx.compose.runtime.Composable

object GetTheme {
    val colors: AppColors
        @Composable
        get() = LocalCustomColors.current

    val typography: Typography
        @Composable
        get() = LocalCustomTypography.current
}