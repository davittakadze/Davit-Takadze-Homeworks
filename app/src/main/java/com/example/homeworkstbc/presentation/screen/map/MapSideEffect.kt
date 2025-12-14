package com.example.homeworkstbc.presentation.screen.map

import com.example.homeworkstbc.domain.model.MapItem

sealed class MapSideEffect {
    data class ShowSnackbar(val message: String) : MapSideEffect()
    data object RequestLocationPermission : MapSideEffect()
    data class CenterMapOnLocation(val item: MapItem) : MapSideEffect()
}