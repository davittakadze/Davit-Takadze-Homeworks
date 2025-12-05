package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.domain.model.Card
import kotlinx.coroutines.flow.Flow

interface CardRepository {
    fun getCards(): Flow<List<Card>>
}