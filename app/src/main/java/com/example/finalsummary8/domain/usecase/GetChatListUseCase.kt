package com.example.finalsummary8.domain.usecase

import com.example.finalsummary8.data.model.ChatDto
import com.example.finalsummary8.domain.repository.ChatRepository
import retrofit2.Response
import javax.inject.Inject

class GetChatListUseCase @Inject constructor(
    private val chatRepository: ChatRepository
) {
    suspend operator fun invoke(): Response<List<ChatDto>> {
        return chatRepository.getChatList()
    }

    fun searchChats(chats: List<ChatDto>, query: String): List<ChatDto> {
        if (query.isBlank()) {
            return chats
        }

        return chats.filter {
            it.owner.contains(query, ignoreCase = true)
        }
    }
}