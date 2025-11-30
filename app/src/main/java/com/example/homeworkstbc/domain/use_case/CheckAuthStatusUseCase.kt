package com.example.homeworkstbc.domain.use_case

import com.example.homeworkstbc.domain.repository.SplashRepository
import javax.inject.Inject

class CheckAuthStatusUseCase @Inject constructor(
    private val splashRepository: SplashRepository
) {
    suspend operator fun invoke(): Boolean {
        return splashRepository.isUserAuthorized()
    }
}