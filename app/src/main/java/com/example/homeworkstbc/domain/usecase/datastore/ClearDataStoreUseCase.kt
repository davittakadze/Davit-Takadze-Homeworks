package com.example.homeworkstbc.domain.usecase.datastore

import com.example.homeworkstbc.domain.repository.DataStoreRepository
import javax.inject.Inject

class ClearDataStoreUseCase @Inject constructor(private val dataStoreRepository: DataStoreRepository) {
    suspend operator fun invoke() {
        dataStoreRepository.clear()
    }
}