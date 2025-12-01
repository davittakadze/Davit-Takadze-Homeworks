package com.example.homeworkstbc.domain.use_case.auth

import com.example.homeworkstbc.domain.repository.profile.AccountRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserEmailUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {
    operator fun invoke(): Flow<String?> {
        return accountRepository.getEmail()
    }
}