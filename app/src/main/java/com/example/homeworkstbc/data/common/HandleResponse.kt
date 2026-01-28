package com.example.homeworkstbc.data.common

import com.example.homeworkstbc.domain.common.Resource
import jakarta.inject.Inject
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import retrofit2.Response

class HandleResponse @Inject constructor() {
    fun <T : Any> safeApiCall(call: suspend () -> Response<T>) = flow {
        emit(Resource.Loading(loading = true))
        try {
            val response = call()
            val body = response.body()
            if (response.isSuccessful && body != null) {
                emit(Resource.Success(data = body))
            } else {
                emit(Resource.Error(message = response.errorBody()?.string() ?: ""))
            }
        } catch (e: SerializationException) {
            emit(Resource.Error(message = e.message ?: ""))
        } catch (e: HttpException) {
            emit(Resource.Error(message = e.message ?: ""))
        } catch (e: Throwable) {
            emit(Resource.Error(message = e.message ?: ""))
        }
        emit(Resource.Loading(loading = false))
    }
}