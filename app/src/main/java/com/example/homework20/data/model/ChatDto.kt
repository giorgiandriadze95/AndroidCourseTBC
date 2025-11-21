package com.example.homework20.data.model

import com.squareup.moshi.Json

data class ChatDto(
    @Json(name = "id")
    val id: Int?,
    @Json(name = "image")
    val image: String?,
    @Json(name = "owner")
    val owner: String?,
    @Json(name = "last_message")
    val lastMessage: String?,
    @Json(name = "last_active")
    val lastActive: String?,
    @Json(name = "unread_messages")
    val unreadMessages: Int?,
    @Json(name = "is_typing")
    val isTyping: Boolean?,
    @Json(name = "laste_message_type")
    val lastMessageType: MessageType?
)