package com.example.homeworkstbc.data.repository.session

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import com.example.homeworkstbc.data.data_store_module.SessionKeys
import com.example.homeworkstbc.domain.repository.session.SessionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SessionRepositoryImpl @Inject constructor(private val dataStore: DataStore<Preferences>) : SessionRepository {
    override fun isUserAuthorized(): Flow<Boolean> {
        return dataStore.data.map { preferences ->
            !preferences[SessionKeys.AUTH_TOKEN].isNullOrEmpty()
        }
    }

    override suspend fun <T> save(key: Preferences.Key<T>, value: T) {
        dataStore.edit { preferences ->
            preferences[key] = value
        }
    }

    override fun <T> get(key: Preferences.Key<T>): Flow<T?> {
        return dataStore.data.map { preferences ->
            preferences[key]
        }
    }

    override suspend fun clearSession() {
        dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}