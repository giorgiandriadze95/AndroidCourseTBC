package com.example.homework27.extension

import android.widget.ImageView
import com.bumptech.glide.Glide

fun ImageView.loadImage(url: String?, placeholderRes: Int, errorRes: Int) {
    if (url.isNullOrEmpty()) {
        this.setImageResource(placeholderRes)
        return
    }

    Glide.with(this.context)
        .load(url)
        .placeholder(placeholderRes)
        .error(errorRes)
        .onlyRetrieveFromCache(false)
        .into(this)
}