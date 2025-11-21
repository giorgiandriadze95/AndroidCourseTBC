package com.example.homework20.domain.repository

import com.example.homework20.data.model.ChatDto
import retrofit2.Response

interface ChatRepository {
    suspend fun getChatList(): Response<List<ChatDto>>
}