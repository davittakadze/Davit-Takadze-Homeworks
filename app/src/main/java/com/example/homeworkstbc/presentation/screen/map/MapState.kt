package com.example.homeworkstbc.presentation.screen.map

import com.example.homeworkstbc.domain.model.MapItem

data class MapState(
    val isLoading: Boolean = false,
    val mapItems: List<MapItem> = emptyList(),
    val isLocationPermissionGranted: Boolean = false,
    val jsonContent: String = "",
//    val centerOnLocation: MapItem? = null,
    val selectedItem: MapItem? = null
)