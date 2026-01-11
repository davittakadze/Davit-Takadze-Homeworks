package com.example.homeworkstbc.domain.use_case.log_in

import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.LoginResult
import com.example.homeworkstbc.domain.repository.log_in.LogInRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginUserUseCase @Inject constructor(
    private val logInRepository: LogInRepository
) {
    operator fun invoke(email: String, password: String): Flow<Resource<LoginResult>> {

        return logInRepository.logIn(email, password)
    }
}