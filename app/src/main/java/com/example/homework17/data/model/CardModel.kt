package com.example.homework17.data.model

data class CardModel(
    val id: Int = 0,
    val type: CardType,
    val cardNumber: String,
    val cardHolderName: String,
    val validThru: String,
    val cvv: String
)

enum class CardType {
    VISA, MASTERCARD
}
