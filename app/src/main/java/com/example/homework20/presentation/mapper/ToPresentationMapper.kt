package com.example.homework20.presentation.mapper

import com.example.homework20.domain.model.UserEntity
import com.example.homework20.presentation.model.UserModel

fun UserEntity.toPresentation() = UserModel(
    id = id,
    fullName = fullName,
    avatar = avatar
)