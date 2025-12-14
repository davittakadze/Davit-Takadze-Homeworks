package com.example.homeworkstbc.presentation.screen.map

import androidx.lifecycle.viewModelScope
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
) : BaseViewModel<MapState, MapSideEffect>( MapState()) {

    init {
        viewModelScope.launch {
            getMapItemsUseCase()
                .collect { items ->
                    updateState { currentState ->
                        currentState.copy(
                            mapItems = items,
                            isLoading = false,
                            jsonContent = items.firstOrNull()?.rawJsonData ?: "მონაცემები არ არის.",
                            centerOnLocation = items.firstOrNull()
                        )
                    }
                }
        }
        viewModelScope.launch {
            emitSideEffect(MapSideEffect.RequestLocationPermission)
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
                    refreshData(ignoreLocation = true)
                }
            }
        }
    }

    private fun refreshData(ignoreLocation: Boolean = false) {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }
            if (!ignoreLocation) {
                emitSideEffect(MapSideEffect.ShowSnackbar("მდებარეობის ნებართვა საჭიროა ზუსტი მონაცემებისთვის."))
                updateState { it.copy(isLoading = false) }
                return@launch
            }

            try {
                refreshMapDataUseCase()

                emitSideEffect(MapSideEffect.ShowSnackbar("მონაცემები წარმატებით განახლდა!"))
            } catch (e: Exception) {
                emitSideEffect(MapSideEffect.ShowSnackbar("ჩატვირთვა ვერ მოხერხდა: ${e.message}"))
            } finally {
                updateState { it.copy(isLoading = false) }
            }
        }
    }
}