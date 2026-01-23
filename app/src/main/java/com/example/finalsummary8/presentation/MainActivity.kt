package com.example.finalsummary8.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.finalsummary8.presentation.screen.chatlist.ChatListScreen
import com.example.finalsummary8.presentation.ui.theme.FinalSummary8Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FinalSummary8Theme {
                ChatListScreen()
            }
        }
    }
}