package com.example.homeworkstbc.presentation.screen.map

import com.example.homeworkstbc.data.source.local.MapItem

data class MapState(
    val mapItems: List<MapItem> = emptyList(),
    val isLoading: Boolean = false,
    val isLocationPermissionGranted: Boolean = false,
    val jsonContent: String = "",
    val centerOnLocation: MapItem? = null
)