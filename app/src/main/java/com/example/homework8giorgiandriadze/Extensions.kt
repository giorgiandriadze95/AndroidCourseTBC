package com.example.homework8giorgiandriadze

import android.widget.TextView

fun TextView.showError(message: String) {
    text = message
    setTextColor(context.getColor(R.color.red))
}

fun TextView.showSuccess(message: String) {
    text = message
    setTextColor(context.getColor(R.color.green))
}