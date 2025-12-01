package com.example.homeworkstbc.domain.use_case.auth

import com.example.homeworkstbc.domain.repository.session.SessionRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class CheckAuthStatusUseCase @Inject constructor(
    private val sessionRepository: SessionRepository
) {
    suspend operator fun invoke(): Boolean {
        return sessionRepository.isUserAuthorized().first()
    }
}