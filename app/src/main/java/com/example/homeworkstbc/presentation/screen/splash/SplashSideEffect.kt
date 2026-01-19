package com.example.homeworkstbc.presentation.screen.splash

sealed interface SplashSideEffect {
    data object NavigateToStart : SplashSideEffect
    data object NavigateToHome : SplashSideEffect
}