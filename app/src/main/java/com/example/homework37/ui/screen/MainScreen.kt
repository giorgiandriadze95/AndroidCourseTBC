package com.example.homework37.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.homework37.ui.theme.Purple40

@Composable
fun MainScreen(viewModel: MainViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(key1 = Unit) {

    }
    DisposableEffect(key1 = Unit) {
        onDispose {

        }
    }
    MainContent(
        state = state,
        onEvent = { viewModel.onEvent(it) }
    )
}

@Composable
private fun MainContent(
    state: MainContract.State,
    onEvent: (MainContract.Event) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = state.loginStatus,
            fontSize = 20.sp,
            color = Purple40
        )

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = state.email,
            onValueChange = { onEvent(MainContract.Event.OnEmailChanged(it)) },
            label = { Text(text = "Email") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = state.password,
            onValueChange = { onEvent(MainContract.Event.OnPasswordChanged(it)) },
            label = { Text(text = "Password") },
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { onEvent(MainContract.Event.OnLoginClicked) },
            enabled = state.email.isNotEmpty() && state.password.isNotEmpty()
        ) {
            Text("შესვლა")
        }
    }
}

@Composable
@Preview(showBackground = true)
fun MainScreenPreview() {
    MainScreen()
}