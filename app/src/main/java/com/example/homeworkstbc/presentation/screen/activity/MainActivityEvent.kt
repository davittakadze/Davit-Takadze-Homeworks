package com.example.homeworkstbc.presentation.screen.activity

sealed interface MainActivityEvent {
    data object GetFCMToken : MainActivityEvent
}