package com.example.homeworkstbc.domain.repository.session

import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

interface SessionRepository {
    fun isUserAuthorized(): Flow<Boolean>

    suspend fun <T> save(key: Preferences.Key<T>, value: T)

    fun <T> get(key: Preferences.Key<T>): Flow<T?>

    suspend fun clearSession()
}