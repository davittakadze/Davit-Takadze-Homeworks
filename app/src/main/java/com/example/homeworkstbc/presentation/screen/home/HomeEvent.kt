package com.example.homeworkstbc.presentation.screen.home

sealed class HomeEvent {
    data object LoadUsers : HomeEvent()
}