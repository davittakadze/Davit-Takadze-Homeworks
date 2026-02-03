package com.example.domain.repository

import com.example.domain.common.Resource
import com.example.domain.model.GetFormField
import kotlinx.coroutines.flow.Flow


interface FormFieldsRepository {
    suspend fun getFields(): Flow<Resource<List<List<GetFormField>>>>
}