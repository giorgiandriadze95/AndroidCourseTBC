package com.example.homework34

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.homework34.presentation.navigation.AppNavigation
import com.example.homework34.presentation.theme.TBCVisitorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TBCVisitorTheme {
                AppNavigation()
            }
        }
    }
}
