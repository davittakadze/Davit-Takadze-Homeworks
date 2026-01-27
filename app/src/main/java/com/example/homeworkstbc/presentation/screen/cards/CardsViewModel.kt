package com.example.homeworkstbc.presentation.screen.cards

import android.util.Log
import com.example.homeworkstbc.domain.model.GetCard
import com.example.homeworkstbc.domain.usecase.GetCardsUseCase
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.screen.cards.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject

@HiltViewModel
class CardsViewModel @Inject constructor(private val getCardsUseCase: GetCardsUseCase) :
    BaseViewModel<CardsState, CardsEvent, CardsSideEffect>(CardsState()) {


    override fun onEvent(event: CardsEvent) {
        when(event) {
            CardsEvent.GetCards -> getCards()
        }
    }

    private fun getCards() {
        handleResponse(
            apiCall = {
                getCardsUseCase.invoke()
            },
            onSuccess = { cards ->
                updateState { it.copy(cards = cards.map(GetCard::toPresentation), loader = false) }
            },
            onError = {
                updateState { it.copy(loader = false) }
            },
            onLoading = {
                updateState { it.copy(loader = true) }
            }
        )
    }
}