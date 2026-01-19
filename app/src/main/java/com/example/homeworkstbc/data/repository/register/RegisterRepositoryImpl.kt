package com.example.homeworkstbc.data.repository.register

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.mapper.base.asResource
import com.example.homeworkstbc.data.mapper.auth.toDomain
import com.example.homeworkstbc.data.remote.model.auth.AuthDto
import com.example.homeworkstbc.domain.model.GetToken
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.repository.RegisterRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class RegisterRepositoryImpl @Inject constructor(
    private val handleResponse: HandleResponse,
    private val firebaseAuth: FirebaseAuth
) : RegisterRepository {
    override suspend fun register(
        email: String,
        password: String,
    ): Flow<Resource<GetToken>> {
        return handleResponse.safeAuthCall {
            val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
            val token = result.user?.getIdToken(false)?.await()?.token ?: ""

            AuthDto(token = token)
        }.asResource {
            it.toDomain()
        }
    }
}