package com.example.homeworkstbc.domain.use_case

import com.example.homeworkstbc.domain.repository.AccountRepository
import javax.inject.Inject

class LogoutUserUseCase @Inject constructor(private val accountRepository: AccountRepository) {
    suspend operator fun invoke() {
        accountRepository.clearSession()
    }
}