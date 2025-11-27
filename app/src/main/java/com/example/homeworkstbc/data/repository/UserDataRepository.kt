package com.example.homeworkstbc.data.repository

import android.content.Context
import com.example.homeworkstbc.data.UserData
import com.example.homeworkstbc.data.extension.dataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import okio.IOException
import javax.inject.Inject

class UserDataRepository @Inject constructor (@ApplicationContext context: Context) {
    private val dataStore = context.dataStore

    val readUserData: Flow<UserData> = dataStore.data.catch { exception ->
        if (exception is IOException) {
            emit(UserData.getDefaultInstance())
        } else {
            throw exception
        }
    }

    suspend fun saveUserData(firstName: String, lastName: String, email: String) {
        dataStore.updateData { currentData ->
            currentData.toBuilder()
                .setEmail(email)
                .setLastName(lastName)
                .setFirstName(firstName)
                .build()
        }
    }

    suspend fun clearUserData() {
        dataStore.updateData {
            UserData.getDefaultInstance()
        }
    }
}