package com.example.homeworkstbc.data.common

import com.example.homeworkstbc.domain.common.Resource
import com.google.firebase.auth.FirebaseAuthException
import jakarta.inject.Inject
import kotlinx.coroutines.flow.flow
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
                emit(Resource.Error(errorMessage = response.errorBody()?.string() ?: ""))
            }
        } catch (e: Throwable) {
            emit(Resource.Error(errorMessage = e.message ?: ""))
        }
        emit(Resource.Loading(loading = false))
    }

    suspend fun <T: Any> safeAuthCall(call: suspend () -> T) = flow {
        emit(Resource.Loading(loading = true))
        try {
            val result = call()
            emit(Resource.Success(result))
        } catch (e: FirebaseAuthException) {
            emit(Resource.Error(e.errorCode))
        } catch (e: Throwable) {
            emit(Resource.Error(e.message ?: ""))
        }
        emit(Resource.Loading(loading = false))
    }
}