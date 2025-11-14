package com.example.homework18.presentation.extension

import android.util.Patterns
import android.view.View
import com.google.android.material.snackbar.Snackbar

fun View.showSnackBar(title: String, duration: Int = Snackbar.LENGTH_SHORT) {
    Snackbar.make(
        this,
        title,
        duration
    ).show()
}

fun String.isFieldEmpty(): Boolean {
    return this.trim().isEmpty()
}

fun String.isEmailValid(): Boolean {
    return Patterns.EMAIL_ADDRESS.matcher(this).matches()
}