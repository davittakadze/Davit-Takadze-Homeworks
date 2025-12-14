package com.example.homeworkstbc.domain.use_case

import com.example.homeworkstbc.data.source.local.MapItem
import com.example.homeworkstbc.domain.repository.MapRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMapItemsUseCase @Inject constructor(
    private val repository: MapRepository
) {
    operator fun invoke(): Flow<List<MapItem>> {
        return repository.getLocalItems()
    }
}