package com.example.a2810training.screen.chat

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class ChatViewModel : ViewModel() {

    private val _messages = MutableLiveData<List<Message>>(emptyList())
    val messages: LiveData<List<Message>> = _messages

    @RequiresApi(Build.VERSION_CODES.O)
    fun addMessage(text: String) {
        if (text.isBlank()) return

        val currentList = _messages.value ?: emptyList()

        val now = LocalDateTime.now()
        val today = LocalDate.now()
        val yesterday = today.minusDays(1)

        val timeFormatter = DateTimeFormatter.ofPattern("h:mm a")
        val timePart = now.format(timeFormatter)

        val dayPart = when (now.toLocalDate()) {
            today -> "Today"
            yesterday -> "Yesterday"
            else -> now.format(DateTimeFormatter.ofPattern("MMM dd"))
        }

        val formatted = "$dayPart, $timePart"

        val isLeft = currentList.size % 2 == 0

        val newMessage = Message(text, formatted, isLeft)
        _messages.value = currentList + newMessage
    }
}