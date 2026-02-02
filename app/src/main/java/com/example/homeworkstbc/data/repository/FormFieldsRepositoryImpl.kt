package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.mapper.base.asResource
import com.example.homeworkstbc.data.mapper.field.toDomain
import com.example.homeworkstbc.data.remote.api_service.FormFieldsApiService
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetFormField
import com.example.homeworkstbc.domain.repository.FormFieldsRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class FormFieldsRepositoryImpl @Inject constructor(
    private val formFieldsApiService: FormFieldsApiService,
    private val handleResponse: HandleResponse,
) : FormFieldsRepository {
    override suspend fun getFields(): Flow<Resource<List<List<GetFormField>>>> {
        return handleResponse.safeApiCall {
            formFieldsApiService.getFields()
        }.asResource { response ->
            response.map { form ->
                form.map { field ->
                    field.toDomain()
                }
            }
        }
    }

}