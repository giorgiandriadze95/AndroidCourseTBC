package com.example.homework28.data.mapper

import com.example.homework28.data.model.CategoryDto
import com.example.homework28.domain.model.Category

fun CategoryDto.toDomain(): Category {
    return Category(
        id = id,
        name = name ?: "",
        childrenCount = children?.size ?: 0
    )
}
