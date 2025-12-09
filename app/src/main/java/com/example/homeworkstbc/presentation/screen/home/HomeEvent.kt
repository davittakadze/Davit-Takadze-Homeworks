package com.example.homeworkstbc.presentation.screen.home

sealed class HomeEvent {
    data object LoadStories : HomeEvent()
    data object LoadPosts : HomeEvent()
    data object ObserveConnectivity : HomeEvent()
}