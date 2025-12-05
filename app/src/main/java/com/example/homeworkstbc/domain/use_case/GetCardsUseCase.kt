package com.example.homeworkstbc.domain.use_case

import com.example.homeworkstbc.domain.model.Card
import com.example.homeworkstbc.domain.repository.CardRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCardsUseCase @Inject constructor(
    private val repository: CardRepository
) {

    operator fun invoke(): Flow<List<Card>> {
        return repository.getCards()
    }
}