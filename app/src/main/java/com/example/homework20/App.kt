package com.example.homework20

import android.app.Application
import com.example.homework20.data.local.PreferencesDataStore

class App : Application() {

    val preferencesDataStore: PreferencesDataStore by lazy {
        PreferencesDataStore(this)
    }

    override fun onCreate() {
        super.onCreate()
    }
}