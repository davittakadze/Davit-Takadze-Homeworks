package com.example.homeworkstbc.presentation.screen.map

sealed interface MapSideEffect {
    data class ShowSnackbar(val message: String) : MapSideEffect
    data object RequestLocationPermission : MapSideEffect
}