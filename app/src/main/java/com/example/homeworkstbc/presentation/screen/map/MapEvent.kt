package com.example.homeworkstbc.presentation.screen.map

sealed interface MapEvent {
    data object RefreshData : MapEvent
    data class LocationPermissionChanged(val granted: Boolean) : MapEvent
}