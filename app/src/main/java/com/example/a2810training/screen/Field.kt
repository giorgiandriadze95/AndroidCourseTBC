package com.example.a2810training.screen

import kotlinx.serialization.Serializable

@Serializable
data class Field(
    val id: Long,
    val hint: String,
    val type: String,
    val keyboard: String? = null,
    val required: Boolean = false,
    val isActive: Boolean = true,
    val icon: String? = null,
    val options: List<String>? = null
)
