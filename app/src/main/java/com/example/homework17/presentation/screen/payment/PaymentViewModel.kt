package com.example.homework17.presentation.screen.payment

import androidx.lifecycle.ViewModel
import com.example.homework17.data.repository.CardRepository

class PaymentViewModel(private val repository: CardRepository) : ViewModel() {
    val cards = repository.cards

    fun deleteCard(cardId: Int) {
        repository.deleteCard(cardId)
    }
}