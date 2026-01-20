package com.example.homeworkstbc.presentation.screen.profile

sealed interface ProfileEvent {
    object LogOut : ProfileEvent
}