package com.example.homeworkstbc.presentation.screen.map

import com.example.homeworkstbc.domain.model.MapItem

sealed class MapEvent {
    object RefreshData : MapEvent()
    data class LocationPermissionChanged(val granted: Boolean) : MapEvent()
    data class OnMarkerClicked(val item: MapItem) : MapEvent()
}