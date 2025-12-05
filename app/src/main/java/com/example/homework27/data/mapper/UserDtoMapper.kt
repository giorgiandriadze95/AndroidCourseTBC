package com.example.homework27.data.mapper

import com.example.homework27.data.local.entity.UserEntity
import com.example.homework27.data.remote.dto.UserDto
import com.example.homework27.domain.model.User

fun UserDto.toDomain(): User {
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

fun List<UserDto>.toDomain(): List<User> = this.map { it.toDomain() }
fun List<UserDto>.toEntity(): List<UserEntity> = this.map { it.toEntity() }

fun UserDto.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        fullName = fullName,
        email = email,
        activationStatus = activationStatus,
        lastActiveDescription = lastActiveDescription,
        lastActiveEpoch = lastActiveEpoch,
        profileImageUrl = profileImageUrl
    )
}