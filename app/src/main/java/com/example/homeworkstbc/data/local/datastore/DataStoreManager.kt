package com.example.homeworkstbc.data.local.datastore

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow

interface DataStoreManager {
    suspend fun <T> save(key: Preferences.Key<T>, value: T)

    fun <T> get(key: Preferences.Key<T>, defaultValue: T? = null): Flow<T?>

    suspend fun clear()
}