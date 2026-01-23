package com.example.homeworkstbc.domain.usecase

import com.example.homeworkstbc.domain.repository.ChatsRepository
import javax.inject.Inject

class GetChatsUseCase @Inject constructor(private val chatsRepository: ChatsRepository){
    suspend operator fun invoke() = chatsRepository.getChats()
}