package com.example.homework17.presentation.screen.addnewcard

import androidx.lifecycle.ViewModel
import com.example.homework17.data.model.CardModel
import com.example.homework17.data.repository.CardRepository

class AddNewCardViewModel(private val repository: CardRepository) : ViewModel() {

    fun addNewCard(newCard: CardModel) {
        repository.addNewCard(newCard)
    }
}