package com.example.homework17.presentation.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.homework17.data.repository.CardRepository
import com.example.homework17.presentation.screen.addnewcard.AddNewCardViewModel
import com.example.homework17.presentation.screen.payment.PaymentViewModel

class ViewModelFactory(private val repository: CardRepository) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(PaymentViewModel::class.java) -> PaymentViewModel(repository) as T
            modelClass.isAssignableFrom(AddNewCardViewModel::class.java) -> AddNewCardViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}