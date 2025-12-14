package com.example.homeworkstbc.presentation.screen.map

import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.model.MapItem
import com.example.homeworkstbc.domain.use_case.GetMapItemsUseCase
import com.example.homeworkstbc.domain.use_case.RefreshMapDataUseCase
import com.example.homeworkstbc.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MapViewModel @Inject constructor(
    private val getMapItemsUseCase: GetMapItemsUseCase,
    private val refreshMapDataUseCase: RefreshMapDataUseCase
) : BaseViewModel<MapState, MapSideEffect>(MapState()) {

    private var isFirstLoad = true

    init {
        requestInitialPermissions()
        observeLocalMapItems()
    }
    private fun requestInitialPermissions() {
        viewModelScope.launch {
            emitSideEffect(MapSideEffect.RequestLocationPermission)
        }
    }

    private fun observeLocalMapItems() {
        viewModelScope.launch {
            getMapItemsUseCase().collect { items ->
                updateState { currentState ->
                    currentState.copy(
                        mapItems = items,
                    )
                }

                if (isFirstLoad && items.isNotEmpty()) {
                    items.firstOrNull()?.let { firstItem ->
                        emitSideEffect(MapSideEffect.CenterMapOnLocation(firstItem))
                    }
                    isFirstLoad = false
                }
            }
        }
    }

    fun onEvent(event: MapEvent) {
        when (event) {
            MapEvent.RefreshData -> refreshData()
            is MapEvent.LocationPermissionChanged -> {
                updateState { it.copy(isLocationPermissionGranted = event.granted) }
                if (event.granted) {
                    refreshData()
                } else {
                    viewModelScope.launch {
                        emitSideEffect(MapSideEffect.ShowSnackbar("Location is required"))
                    }
                }
            }
            is MapEvent.OnMarkerClicked -> {
                val formattedText = buildFormattedAddress(event.item)
                updateState { currentState ->
                    currentState.copy(
                        jsonContent = formattedText,
                        selectedItem = event.item
                    )
                }
            }
        }
    }

    private fun buildFormattedAddress(item: MapItem): String {
        return StringBuilder().apply {
            append("Title: ${item.title}\n")
            append("Description: ${item.description}")
        }.toString()
    }

    private fun refreshData() {
        if (!state.value.isLocationPermissionGranted) {
            requestInitialPermissions()
            return
        }

        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }
            try {
                refreshMapDataUseCase()
                emitSideEffect(MapSideEffect.ShowSnackbar("Data updated successfully!"))
            } catch (e: Exception) {
                emitSideEffect(MapSideEffect.ShowSnackbar("${e.message}"))
            } finally {
                updateState { it.copy(isLoading = false) }
            }
        }
    }
}