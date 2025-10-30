package com.example.a2810training.screen.users

import androidx.annotation.DrawableRes

data class UserItem(
    @DrawableRes val avatar: Int,
    val firstName: String,
    val lastName: String,
    val age: Int
)
