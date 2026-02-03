package com.example.data.remote.api_service

import com.example.data.remote.model.FormFieldDto
import retrofit2.Response
import retrofit2.http.GET

interface FormFieldsApiService {
    @GET(FIELDS)
    suspend fun getFields(): Response<List<List<FormFieldDto>>>

    companion object {
        const val FIELDS = "fields"
    }
}
