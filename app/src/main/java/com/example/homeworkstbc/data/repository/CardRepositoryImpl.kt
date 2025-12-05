package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.mapper.toDomain
import com.example.homeworkstbc.data.remote.apiService.ApiService
import com.example.homeworkstbc.domain.model.Card
import com.example.homeworkstbc.domain.repository.CardRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class CardRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : CardRepository {

    override fun getCards(): Flow<List<Card>> = flow {
        val cardList = apiService.getCards().map { cardDto ->
            cardDto.toDomain()
        }
        emit(cardList)
    }
}