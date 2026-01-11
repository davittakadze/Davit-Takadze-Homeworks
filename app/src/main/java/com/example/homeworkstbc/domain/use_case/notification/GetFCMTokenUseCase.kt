package com.example.homeworkstbc.domain.use_case.notification

import com.example.homeworkstbc.domain.repository.notification.NotificationRepository
import jakarta.inject.Inject

class GetFCMTokenUseCase @Inject constructor(private val notificationRepository: NotificationRepository) {
    operator fun invoke() = notificationRepository.getNotificationToken()
}