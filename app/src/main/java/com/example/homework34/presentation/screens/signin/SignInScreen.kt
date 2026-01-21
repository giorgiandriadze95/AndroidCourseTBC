package com.example.homework34.presentation.screens.signin

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.homework34.R
import com.example.homework34.presentation.navigation.Screen
import kotlinx.coroutines.flow.collectLatest

@Composable
fun SignInScreen(
    viewModel: SignInViewModel = hiltViewModel(),
    navController: NavController
) {
    LaunchedEffect(key1 = viewModel.sideEffect) {
        viewModel.sideEffect.collectLatest { sideEffect ->
            when (sideEffect) {
                is SignInSideEffect.NavigateToLogin -> navController.navigate(Screen.Login)
                is SignInSideEffect.NavigateToRegister -> navController.navigate(Screen.Register)
            }
        }
    }
    SignInContent(onEvent = viewModel::onEvent)
}

@Composable
fun SignInContent(onEvent: (SignInEvent) -> Unit) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_background), // Replace with your background image
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Your logo here
            Spacer(modifier = Modifier.height(128.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { onEvent(SignInEvent.LoginClicked) }) {
                    Text(text = "LOG IN", color = Color.White)
                }
                Button(onClick = { onEvent(SignInEvent.RegisterClicked) }) {
                    Text(text = "REGISTER", color = Color.White)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignInScreenPreview() {
    SignInContent(onEvent = {})
}