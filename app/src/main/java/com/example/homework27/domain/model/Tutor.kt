package com.example.homework27.domain.model

data class Tutor(
    val id: String,
    val name: String,
    val subject: String,
    val location: String,
    val priceMonth: Double,
    val imageUrl: String?,
    val lat: Double,
    val lng: Double
)