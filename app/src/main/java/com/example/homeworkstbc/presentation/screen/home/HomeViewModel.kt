package com.example.homeworkstbc.presentation.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.homeworkstbc.data.repository.HomeRepository
import com.example.homeworkstbc.presentation.screen.home.user.UserDto
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(repository: HomeRepository) : ViewModel() {
    val usersPagingFlow: Flow<PagingData<UserDto>> =
        repository.getUsersPagingStream()
            .cachedIn(viewModelScope)
}