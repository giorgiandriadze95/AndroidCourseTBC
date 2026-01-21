package com.example.homework34.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homework34.presentation.screens.login.LoginScreen
import com.example.homework34.presentation.screens.register.RegisterScreen
import com.example.homework34.presentation.screens.signin.SignInScreen
import com.example.homework34.presentation.screens.signup.SignUpScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.SignIn) {
        composable<Screen.SignIn> {
            SignInScreen(navController = navController)
        }
        composable<Screen.Login> {
            LoginScreen(navController = navController)
        }
        composable<Screen.Register> {
            RegisterScreen(navController = navController)
        }
        composable<Screen.SignUp> {
            SignUpScreen(navController = navController)
        }
    }
}