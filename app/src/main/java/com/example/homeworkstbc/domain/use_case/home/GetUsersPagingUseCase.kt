package com.example.homeworkstbc.domain.use_case.home

import androidx.paging.PagingData
import com.example.homeworkstbc.domain.model.GetUsers
import com.example.homeworkstbc.domain.repository.home.HomeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUsersPagingUseCase @Inject constructor(
    private val homeRepository: HomeRepository
) {
    operator fun invoke(): Flow<PagingData<GetUsers.GetUser>> {
        return homeRepository.getUsersPagingStream()
    }
}