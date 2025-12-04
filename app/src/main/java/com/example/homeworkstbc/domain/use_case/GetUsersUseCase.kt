package com.example.homeworkstbc.domain.use_case

import com.example.homeworkstbc.domain.model.GetUser
import com.example.homeworkstbc.domain.model.Resource
import com.example.homeworkstbc.domain.repository.UsersRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class GetUsersUseCase @Inject constructor(private val usersRepository: UsersRepository) {
    operator fun invoke(): Flow<Resource<List<GetUser>>> {
        return usersRepository.getUsers()
    }

}