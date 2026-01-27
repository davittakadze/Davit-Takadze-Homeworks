package com.example.homeworkstbc.domain.usecase

import com.example.homeworkstbc.domain.repository.CardsRepository
import javax.inject.Inject

class GetCardsUseCase @Inject constructor(private val cardsRepository: CardsRepository) {
    suspend operator fun invoke() = cardsRepository.getCards()
}