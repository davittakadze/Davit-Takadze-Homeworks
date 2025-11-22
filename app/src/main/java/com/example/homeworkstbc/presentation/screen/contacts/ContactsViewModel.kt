package com.example.homeworkstbc.presentation.screen.contacts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.data.common.Resource
import com.example.homeworkstbc.data.repository.ContactsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactsViewModel @Inject constructor(
    private val repository: ContactsRepository
) : ViewModel() {

    private val _sideEffect = MutableSharedFlow<ContactsSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()

    private val _state = MutableStateFlow(ChatListState())
    val state = _state.asStateFlow()

    fun onEvent(event: ContactEvent) {
        when(event) {
            is ContactEvent.FetchChatList -> fetchChatList()
            is ContactEvent.FilterList -> filterList(event.owner)
        }
    }

    private fun filterList(owner: String) {
        viewModelScope.launch {
            val list = repository.getChatList().collect { list ->
                if (list is Resource.Success) {
                    val filteredList = list.chats.filter { it.owner.contains(owner) }

                    _sideEffect.emit(ContactsSideEffect.FilterList(filteredList))
                }
            }


        }
    }

    private fun fetchChatList() {
        viewModelScope.launch {
            repository.getChatList().collect { emit ->
                when(emit) {
                    is Resource.Error -> {
                        _state.update { it.copy(loader = false) }
                        _sideEffect.emit(ContactsSideEffect.Error(emit.message))
                    }
                    is Resource.Loading -> _state.update { it.copy(loader = true) }
                    is Resource.Success -> {
                        _state.update { it.copy(loader = false) }
                        _sideEffect.emit(ContactsSideEffect.Success(emit.chats))
                    }
                }
            }
        }
    }
}