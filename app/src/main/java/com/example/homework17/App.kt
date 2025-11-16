package com.example.homework17

import android.app.Application
import com.example.homework17.data.repository.CardRepository

class App : Application() {
    lateinit var cardRepository: CardRepository
        private set

    override fun onCreate() {
        super.onCreate()
        cardRepository = CardRepository()
    }
}