package com.example.homeworkstbc.presentation.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import com.example.homeworkstbc.domain.repository.HomeRepository
import com.example.homeworkstbc.domain.use_case.GetUsersPagingUseCase
import com.example.homeworkstbc.presentation.screen.home.user.UserModel
import com.example.homeworkstbc.presentation.screen.home.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(private val getUsersPagingUseCase: GetUsersPagingUseCase) : ViewModel() {
    val usersPagingFlow: Flow<PagingData<UserModel>> =
        getUsersPagingUseCase.invoke().map { pagingData ->
            pagingData.map { user ->
                user.toPresentation()
            }
        }
            .cachedIn(viewModelScope)
}