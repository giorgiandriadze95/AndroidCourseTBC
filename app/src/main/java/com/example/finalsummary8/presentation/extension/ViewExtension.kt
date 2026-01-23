package com.example.finalsummary8.presentation.extension

import android.util.Patterns

fun String.isFieldEmpty(): Boolean {
    return this.trim().isEmpty()
}

fun String.isEmailValid(): Boolean {
    return Patterns.EMAIL_ADDRESS.matcher(this).matches()
}
