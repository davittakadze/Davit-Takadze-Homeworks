package com.example.homeworkstbc.domain.use_case

import com.example.homeworkstbc.domain.repository.MapRepository
import javax.inject.Inject

class RefreshMapDataUseCase @Inject constructor(
    private val repository: MapRepository
) {
    suspend operator fun invoke() {
        val location = repository.getLocation()
        repository.fetchAndCacheItems(location?.latitude, location?.longitude)
    }
}