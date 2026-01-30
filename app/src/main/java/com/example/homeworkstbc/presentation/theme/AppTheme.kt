package com.example.homeworkstbc.presentation.theme

import androidx.compose.runtime.Composable

object AppTheme {
    val colors: CustomColors
        @Composable
        get() = LocalCustomColors.current

    val typography: CustomTypography
        @Composable
        get() = LocalCustomTypography.current
}