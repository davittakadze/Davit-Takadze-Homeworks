package com.example.homeworkstbc.data.common

import okio.IOException
import retrofit2.HttpException
import retrofit2.Response

suspend fun <T> safeApiCall(
    call: suspend () -> Response<T>
): Resource<T> {
    try {
        val response = call()
        if (response.isSuccessful) {
            val body = response.body()
            return if (body != null) {
                Resource.Success(body)
            } else {
                Resource.Error("Empty response body")
            }
        } else {
            val error = response.errorBody()?.string() ?: "Unknown error"
            return Resource.Error(error)
        }
    } catch (e: IOException) {
        return Resource.Error("Network error: ${e.message.orEmpty()}")
    } catch (e: HttpException) {
        return Resource.Error("HTTP error: ${e.message.orEmpty()}")
    } catch (e: Exception) {
        return Resource.Error("An unexpected error occurred: ${e.message.orEmpty()}")
    }
}