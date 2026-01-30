package com.example.homeworkstbc.presentation.theme


import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White

data class CustomColors(
    val background: Color,
    val postBackground: Color,
    val textPrimary: Color,
    val textSecondary: Color
)

private val LightCustomColors = CustomColors(
    background = AppBgLight,
    postBackground = PostBg,
    textPrimary = White,
    textSecondary = LightGray
)

private val DarkCustomColors = CustomColors(
    background = AppBgDark,
    postBackground = PostBg,
    textPrimary = White,
    textSecondary = LightGray
)

val LocalCustomColors = staticCompositionLocalOf { LightCustomColors }
val LocalCustomTypography = staticCompositionLocalOf { AppTypography }

@Composable
fun CustomTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors = if (darkTheme) DarkCustomColors else LightCustomColors

    CompositionLocalProvider(
        LocalCustomColors provides colors,
        LocalCustomTypography provides AppTypography,
        content = content
    )
}