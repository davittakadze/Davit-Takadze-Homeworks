package com.example.homeworkstbc.data.repository

import coil.network.HttpException
import com.example.homeworkstbc.presentation.screen.contacts.chat.ChatItem
import com.example.homeworkstbc.data.auth.ChatApiService
import com.example.homeworkstbc.data.common.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException
import javax.inject.Inject

class ContactsRepository @Inject constructor(
    private val apiService: ChatApiService
) {
    fun getChatList(): Flow<Resource> = flow {
        val response = apiService.getChatList()

        try {
            if (response.isSuccessful) {
                response.body()?.let { list ->
                    emit(Resource.Success(list))
                }
            } else {
                val errorMsg = response.errorBody()?.string() ?: "Error"
                emit(Resource.Error(errorMsg))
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
}