package com.example.homework33

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homework33.ui.screen.LoginScreen
import com.example.homework33.ui.screen.RegisterScreen
import com.example.homework33.ui.screen.SignUpScreen
import com.example.homework33.ui.screen.WelcomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            var email by remember { mutableStateOf("") }
            var password by remember { mutableStateOf("") }
            var username by remember { mutableStateOf("") }

            NavHost(navController = navController, startDestination = "welcome") {
                composable("welcome") {
                    WelcomeScreen(
                        onLoginClick = { navController.navigate("login") },
                        onRegisterClick = { navController.navigate("register") }
                    )
                }
                composable("login") {
                    LoginScreen(
                        email = email,
                        onEmailChange = { email = it },
                        password = password,
                        onPasswordChange = { password = it },
                        onLoginClick = { },
                        onBackClick = { navController.popBackStack() }
                    )
                }
                composable("register") {
                    RegisterScreen(
                        email = email,
                        onEmailChange = { email = it },
                        password = password,
                        onPasswordChange = { password = it },
                        onNextClick = { navController.navigate("signup") },
                        onBackClick = { navController.popBackStack() }
                    )
                }
                composable("signup") {
                    SignUpScreen(
                        username = username,
                        onUsernameChange = { username = it },
                        onSignUpClick = { navController.navigate("login") },
                        onBackClick = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
