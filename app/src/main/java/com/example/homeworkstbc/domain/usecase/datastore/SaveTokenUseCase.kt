package com.example.homeworkstbc.domain.usecase.datastore

import com.example.homeworkstbc.domain.repository.DataStoreRepository
import com.example.homeworkstbc.domain.user_data_key.PreferenceKeys
import javax.inject.Inject

class SaveTokenUseCase @Inject constructor(private val dataStoreRepository: DataStoreRepository) {
    suspend operator fun invoke(token: String) {
        dataStoreRepository.saveString(key = PreferenceKeys.TOKEN, value = token)
    }
}