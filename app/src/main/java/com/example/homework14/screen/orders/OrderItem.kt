package com.example.homework14.screen.orders

data class OrderItem(
    val id: Int,
    val orderNumber: String,
    val trackingNumber: String,
    val quantity: Int,
    val subtotal: Double,
    val date: Long,
    var status: OrderStatus = OrderStatus.PENDING
)
