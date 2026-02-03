package com.example.data.repository

import com.example.data.common.HandleResponse
import com.example.data.mapper.asResource
import com.example.data.mapper.toDomain
import com.example.data.remote.api_service.FormFieldsApiService
import com.example.domain.common.Resource
import com.example.domain.model.GetFormField
import com.example.domain.repository.FormFieldsRepository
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