package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.source.local.UserDao
import com.example.homeworkstbc.data.mapper.toDomain
import com.example.homeworkstbc.data.mapper.toDomainFromEntity
import com.example.homeworkstbc.data.mapper.toEntity
import com.example.homeworkstbc.domain.model.Resource
import com.example.homeworkstbc.data.source.remote.apiService.UserApiService
import com.example.homeworkstbc.domain.model.GetUser
import com.example.homeworkstbc.domain.repository.ConnectivityObserver
import com.example.homeworkstbc.domain.repository.UsersRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class UsersRepositoryImpl @Inject constructor(
    private val apiService: UserApiService,
    private val handleResponse: HandleResponse,
    private val userDao: UserDao,
    private val connectivityObserver: ConnectivityObserver
) :
    UsersRepository {

    override fun getUsers(): Flow<Resource<List<GetUser>>> = flow {
        val initialData = userDao.getAllUsers().first()
        emit(Resource.Success(initialData.map { it.toDomainFromEntity() }))

        val isNetworkAvailable = connectivityObserver.observe().first() == ConnectivityObserver.Status.Available
        if (!isNetworkAvailable) {
            return@flow
        }

        emit(Resource.Loader(true))
        handleResponse.safeApiCall {
            apiService.getUsers()
        }.collect { networkResource ->
            when (networkResource) {
                is Resource.Success -> {
                    val domainUsers = networkResource.data.map { it.toDomain() }
                    userDao.clearUsers()
                    userDao.insertUsers(domainUsers.map { it.toEntity() })

                    val updatedData = userDao.getAllUsers().first()
                    emit(Resource.Success(updatedData.map { it.toDomainFromEntity() }))
                }
                is Resource.Error -> {
                    emit(Resource.Error(networkResource.message))
                }
                else -> {}
            }
        }
        emit(Resource.Loader(false))
    }
}