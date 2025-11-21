package com.example.homeworkstbc.presentation.screen.contacts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.data.repository.ContactsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactsViewModel @Inject constructor(
    private val repository: ContactsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ChatListState>(ChatListState.Idle)
    val uiState: StateFlow<ChatListState> = _uiState

    init {
        fetchChatList()
    }

    private fun fetchChatList() {
        viewModelScope.launch {
            _uiState.value = ChatListState.Loading

            repository.getChatList().first()

        }
    }
}