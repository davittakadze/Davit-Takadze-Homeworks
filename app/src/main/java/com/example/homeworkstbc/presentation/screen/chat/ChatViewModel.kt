package com.example.homeworkstbc.presentation.screen.chat

import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.usecase.GetChatsUseCase
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.screen.chat.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class ChatViewModel @Inject constructor(private val getChatsUseCase: GetChatsUseCase) :
    BaseViewModel<ChatState, ChatEvent, ChatSideEffect>(ChatState()) {

    override fun onEvent(event: ChatEvent) {
        when (event) {
            is ChatEvent.OnSearchQueryChange -> {
                updateState { state ->
                    val newQuery = event.newQuery
                    val filtered = if (newQuery.isEmpty()) {
                        state.chats
                    } else {
                        state.chats.filter { chat ->
                            chat.owner.contains(newQuery, ignoreCase = true) ||
                                    chat.lastMessage.contains(newQuery, ignoreCase = true)
                        }
                    }

                    state.copy(
                        searchQuery = newQuery,
                        filteredChats = filtered
                    )
                }
            }
            is ChatEvent.GetChats -> getChats()
        }
    }


    private fun getChats() {
        viewModelScope.launch {
            getChatsUseCase.invoke().collect { response ->
                when (response) {
                    is Resource.Error -> {
                        updateState { state -> state.copy(isLoading = false) }
                        emitSideEffect(ChatSideEffect.ShowError(response.message))
                    }

                    is Resource.Loader -> {
                        updateState { state -> state.copy(isLoading = true) }
                    }

                    is Resource.Success -> {
                        updateState { state ->
                            state.copy(
                                chats = response.data.map { it.toPresentation() },
                                filteredChats = response.data.map { it.toPresentation() },
                                isLoading = false
                            )
                        }
                    }
                }
            }
        }
    }
}