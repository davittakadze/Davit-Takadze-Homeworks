package com.example.homeworkstbc.data.repository.session

import androidx.datastore.preferences.core.Preferences
import com.example.homeworkstbc.data.local.datastore.DataStoreManager
import com.example.homeworkstbc.domain.data_store_module.SessionKeys
import com.example.homeworkstbc.domain.repository.session.SessionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SessionRepositoryImpl @Inject constructor(private val dataStoreManager: DataStoreManager) : SessionRepository {
    override fun isUserAuthorized(): Flow<Boolean> {
        return dataStoreManager.get(SessionKeys.AUTH_TOKEN, "").map { token ->
            !token.isNullOrEmpty()
        }
    }

    override suspend fun <T> save(key: Preferences.Key<T>, value: T) {
        dataStoreManager.save(key, value)
    }

    override fun <T> get(key: Preferences.Key<T>): Flow<T?> {
        return dataStoreManager.get(key)
    }

    override suspend fun clearSession() {
        dataStoreManager.clear()
    }
}