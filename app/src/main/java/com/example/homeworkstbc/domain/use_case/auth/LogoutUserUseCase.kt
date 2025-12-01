package com.example.homeworkstbc.domain.use_case.auth

import com.example.homeworkstbc.domain.repository.profile.AccountRepository
import javax.inject.Inject

class LogoutUserUseCase @Inject constructor(private val accountRepository: AccountRepository) {
    suspend operator fun invoke() {
        accountRepository.clearSession()
    }
}