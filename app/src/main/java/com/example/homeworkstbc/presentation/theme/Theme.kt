package com.example.homeworkstbc.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable


@Composable
fun HomeworksTbcTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    CustomTheme (
        darkTheme = darkTheme,
        content = content
    )
}