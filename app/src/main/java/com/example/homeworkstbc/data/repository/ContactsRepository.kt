package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.ChatItem
import com.example.homeworkstbc.data.auth.ChatApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ContactsRepository @Inject constructor(
    private val apiService: ChatApiService
) {
    fun getChatList(): Flow<List<ChatItem>> = flow {
        val response = apiService.getChatList()

        try {
            if (response.isSuccessful) {
                response.body()?.let { list ->
                    emit(list)
                }
            } else {
                throw Exception("network error: ${response.code()}")
            }
        } catch (e: Exception) {
        }


    }
}