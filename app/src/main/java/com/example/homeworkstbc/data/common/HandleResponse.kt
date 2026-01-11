package com.example.homeworkstbc.data.common

import com.example.homeworkstbc.data.remote.model.ErrorResponseDto
import com.example.homeworkstbc.domain.common.Resource
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.json.Json
import okio.IOException
import retrofit2.HttpException
import retrofit2.Response
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

class HandleResponse @Inject constructor() {
    fun <T> safeApiCall(call: suspend () -> Response<T>) = flow {
        emit(Resource.Loader(isLoading = true))
        try {
            val response = call()
            if (response.isSuccessful) {
                val body = response.body()
                body?.let {
                    emit(Resource.Success(body))
                }
            } else {
                val error = response.errorBody()?.string()!!
                val cleanError = Json.decodeFromString<ErrorResponseDto>(error).error
                emit(Resource.Error(cleanError))
            }
        } catch (e: IOException) {
            emit(Resource.Error("Network error: ${e.message.orEmpty()}"))
        } catch (e: HttpException) {
            emit(Resource.Error("HTTP error: ${e.message.orEmpty()}"))
        } catch (e: IllegalStateException) {
            emit(Resource.Error(message = e.message.orEmpty()))
        } catch (e: Exception) {
            emit(Resource.Error("An unexpected error occurred: ${e.message.orEmpty()}"))
        }
    }

    fun <T> safeCall(call: suspend () -> T) = flow {
        emit(Resource.Loader(isLoading = true))
        try {
            val result = call()
            emit(Resource.Success(result))
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            emit(Resource.Error(e.message ?: "Unknown Error"))
        }
    }
}
