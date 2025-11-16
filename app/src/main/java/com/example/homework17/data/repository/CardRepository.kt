package com.example.homework17.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.homework17.data.model.CardModel
import com.example.homework17.data.model.CardType

class CardRepository {
    private val _cards = MutableLiveData<List<CardModel>>()
    val cards: LiveData<List<CardModel>> = _cards

    init {
        _cards.value = getInitialCards()
    }

    private fun getInitialCards(): List<CardModel> {
        return listOf(
            CardModel(
                id = 1,
                type = CardType.VISA,
                cardNumber = "4364 1345 8932 8378",
                cardHolderName = "SUNIE PHAM",
                validThru = "05/24",
                cvv = "123"
            ),
            CardModel(
                id = 2,
                type = CardType.MASTERCARD,
                cardNumber = "5412 7890 1234 5678",
                cardHolderName = "GIORGI ANDRIADZE",
                validThru = "11/26",
                cvv = "456"
            ),
            CardModel(
                id = 3,
                type = CardType.VISA,
                cardNumber = "4000 1234 5678 9012",
                cardHolderName = "GIORGI GIORGADZE",
                validThru = "01/25",
                cvv = "789"
            )
        )
    }

    fun deleteCard(cardId: Int) {
        val currentList = _cards.value.orEmpty().toMutableList()
        val updatedList = currentList.filter { it.id != cardId }
        _cards.value = updatedList
    }

    fun addNewCard(newCard: CardModel) {
        val currentList = _cards.value.orEmpty().toMutableList()
        val newId = (currentList.lastOrNull()?.id ?: 0) + 1
        val cardWithId = newCard.copy(id = newId)
        currentList.add(cardWithId)
        _cards.value = currentList
    }
}