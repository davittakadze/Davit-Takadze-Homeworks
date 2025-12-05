package com.example.homeworkstbc.presentation.screen.cards

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.use_case.GetCardsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


@HiltViewModel
class CardsViewModel @Inject constructor(
    private val getCardsUseCase: GetCardsUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(CardsState())
    val state: StateFlow<CardsState> = _state.asStateFlow()

    private val _sideEffect = MutableSharedFlow<CardsSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()


    fun onEvent (event: CardsEvent) {
        when (event) {
            CardsEvent.FetchCards -> fetchCards()
        }
    }

    private fun fetchCards() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            getCardsUseCase().collect { result ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        cards = result
                    )
                }
            }
        }
    }
}