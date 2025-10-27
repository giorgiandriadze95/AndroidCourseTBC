package com.example.homework13giorgiandriadze.data.model

data class DeliveryAddress(
    val id: String,
    val type: String,
    val fullAddress: String,
    var isSelected: Boolean = false
)
