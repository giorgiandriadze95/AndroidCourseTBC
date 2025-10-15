package com.example.summarytask2giorgiandriadze

import android.util.Patterns

object EmailHelper {
    fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}
