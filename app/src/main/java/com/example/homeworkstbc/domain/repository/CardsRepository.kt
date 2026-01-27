package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetCard
import kotlinx.coroutines.flow.Flow

interface CardsRepository {
    suspend fun getCards() : Flow<Resource<List<GetCard>>>
}