package com.example.homeworkstbc.data.repository.notification

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.local.datastore.DataStoreManager
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.data_store_module.SessionKeys
import com.example.homeworkstbc.domain.repository.notification.NotificationRepository
import com.google.firebase.messaging.FirebaseMessaging
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class NotificationRepositoryImpl @Inject constructor(
    private val handleResponse: HandleResponse,
    private val dataStoreManager: DataStoreManager,
) : NotificationRepository {
    override fun getNotificationToken(): Flow<Resource<String>> = flow {
        emit(Resource.Loader(isLoading = true))

        val authToken = dataStoreManager.get(SessionKeys.AUTH_TOKEN).first()

        if (authToken.isNullOrEmpty()) {
            emit(Resource.Error("User is not authenticated"))
            return@flow
        }

        val savedNotificationToken = dataStoreManager.get(SessionKeys.NOTIFICATION_TOKEN).first()
        if (savedNotificationToken.isNullOrEmpty()) {
            val result = handleResponse.safeCall {
                FirebaseMessaging.getInstance().token.await()
            }.first { it !is Resource.Loader }

            when (result) {
                is Resource.Error -> {
                    emit(Resource.Error(result.message))
                    return@flow
                }

                is Resource.Loader -> {
                    emit(Resource.Loader(result.isLoading))
                }

                is Resource.Success -> {
                    dataStoreManager.save(SessionKeys.NOTIFICATION_TOKEN, result.data)
                }
            }
        }

        emitAll(dataStoreManager.get(SessionKeys.NOTIFICATION_TOKEN)
            .filter { !it.isNullOrEmpty() }
            .map { Resource.Success(it!!) })
    }
}