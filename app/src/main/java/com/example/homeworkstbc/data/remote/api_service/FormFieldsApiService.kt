package com.example.homeworkstbc.data.remote.api_service

import com.example.homeworkstbc.data.remote.EndpointConstants.FIELDS
import com.example.homeworkstbc.data.remote.model.FormFieldDto
import retrofit2.Response
import retrofit2.http.GET

interface FormFieldsApiService {
    @GET(FIELDS)
    suspend fun getFields(): Response<List<List<FormFieldDto>>>
}
