package com.example.homework8giorgiandriadze

import android.util.Patterns

object EmailValidator {
    fun isValid(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}