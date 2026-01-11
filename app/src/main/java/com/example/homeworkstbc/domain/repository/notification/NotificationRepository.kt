package com.example.homeworkstbc.domain.repository.notification

import com.example.homeworkstbc.domain.common.Resource
import kotlinx.coroutines.flow.Flow

interface NotificationRepository {
    fun getNotificationToken(): Flow<Resource<String>>
}