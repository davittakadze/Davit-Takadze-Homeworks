package com.example.homeworkstbc.domain.use_case

import com.example.homeworkstbc.domain.repository.ConnectivityObserver
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveConnectivityUseCase @Inject constructor(
    private val connectivityObserver: ConnectivityObserver
) {
    operator fun invoke(): Flow<ConnectivityObserver.Status> {
        return connectivityObserver.observe()
    }
}