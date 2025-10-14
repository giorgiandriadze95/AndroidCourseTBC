package com.example.homework8giorgiandriadze

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
@Parcelize
data class UserData(
    val firstname: String,
    val lastname: String,
    val age: Int,
    val email: String
) : Parcelable
