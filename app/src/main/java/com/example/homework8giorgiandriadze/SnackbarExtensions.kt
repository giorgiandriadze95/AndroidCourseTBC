package com.example.homework8giorgiandriadze

import android.view.View
import com.google.android.material.snackbar.Snackbar

fun View.showSnackbar(message: String, isError: Boolean = false) {
    val snackbar = Snackbar.make(this, message, Snackbar.LENGTH_SHORT)
    if (isError) snackbar.setBackgroundTint(context.getColor(R.color.red))
    else snackbar.setBackgroundTint(context.getColor(R.color.green))
    snackbar.show()
}