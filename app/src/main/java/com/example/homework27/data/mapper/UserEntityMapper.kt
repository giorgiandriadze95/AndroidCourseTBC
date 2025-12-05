package com.example.homework27.data.mapper

import com.example.homework27.data.local.entity.UserEntity
import com.example.homework27.domain.model.User

fun UserEntity.toDomain(): User {
    return User(
        id = id,
        fullName = fullName,
        email = email,
        activationStatus = activationStatus,
        lastActiveDescription = lastActiveDescription,
        lastActiveEpoch = lastActiveEpoch,
        profileImageUrl = profileImageUrl
    )
}

fun List<UserEntity>.toDomain(): List<User> = this.map { it.toDomain() }