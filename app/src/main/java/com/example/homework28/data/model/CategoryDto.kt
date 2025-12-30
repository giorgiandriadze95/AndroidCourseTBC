package com.example.homework28.data.model

import com.squareup.moshi.Json

data class CategoryDto(
    @field:Json(name = "id") val id: String,
    @field:Json(name = "name") val name: String?,
    @field:Json(name = "name_de") val nameDe: String?,
    @field:Json(name = "createdAt") val createdAt: String?,
    @field:Json(name = "bgl_number") val bglNumber: String?,
    @field:Json(name = "bgl_variant") val bglVariant: String?,
    @field:Json(name = "order_id") val orderId: Int?,
    @field:Json(name = "main") val main: String?,
    @field:Json(name = "children") val children: List<CategoryDto>?
)
