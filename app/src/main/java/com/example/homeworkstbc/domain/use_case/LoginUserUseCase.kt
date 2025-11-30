package com.example.homeworkstbc.domain.use_case


import com.example.homeworkstbc.domain.Resource
import com.example.homeworkstbc.domain.model.LoginResult
import com.example.homeworkstbc.domain.repository.LogInRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoginUserUseCase @Inject constructor(
    private val logInRepository: LogInRepository
) {
    operator fun invoke(email: String, password: String): Flow<Resource<LoginResult>> {

        return logInRepository.logIn(email, password)
    }
}