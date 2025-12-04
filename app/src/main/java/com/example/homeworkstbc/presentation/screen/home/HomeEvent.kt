package com.example.homeworkstbc.presentation.screen.home

sealed interface HomeEvent {
    data object LoadUsers : HomeEvent
    data object ObserveConnectivity : HomeEvent
}