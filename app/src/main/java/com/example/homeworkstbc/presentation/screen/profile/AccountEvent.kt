package com.example.homeworkstbc.presentation.screen.profile

sealed class AccountEvent {
    data object LoadEmail : AccountEvent()
    data object LogOut : AccountEvent()
}