package com.example.homeworkstbc.presentation.screen.splash

sealed class SplashEvent {
    data object OnStartSplash : SplashEvent()
    data object OnStopSplash : SplashEvent()
}