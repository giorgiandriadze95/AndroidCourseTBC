package com.example.tbcvisitor.presentation.screens.splash

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun SplashScreen(viewModel: SplashViewModel = hiltViewModel()) {
    LaunchedEffect(key1 = Unit) {

    }
    DisposableEffect(key1 = Unit) {
        onDispose {

        }
    }
    SplashContent()
}

@Composable
fun SplashContent() {

}

@Composable
@Preview(showBackground = true)
fun SplashScreenPreview() {
    SplashScreen()
}
