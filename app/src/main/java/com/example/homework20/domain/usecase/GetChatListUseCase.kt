package com.example.homework20.domain.usecase

import com.example.homework20.data.model.ChatDto
import com.example.homework20.domain.repository.ChatRepository
import retrofit2.Response
import javax.inject.Inject

class GetChatListUseCase @Inject constructor(
    private val chatRepository: ChatRepository
) {
    suspend fun getChatList(): Response<List<ChatDto>> {
        return chatRepository.getChatList()
    }

    fun searchChats(chats: List<ChatDto>, query: String): List<ChatDto> {
        if (query.isBlank()) {
            return chats
        }

        return chats.filter {
            it.owner?.contains(query, ignoreCase = true) == true
        }
    }
}