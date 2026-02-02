package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetFormField
import kotlinx.coroutines.flow.Flow

interface FormFieldsRepository {
    suspend fun getFields(): Flow<Resource<List<List<GetFormField>>>>
}