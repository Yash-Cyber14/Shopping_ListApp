package com.example.shoppinglistapp

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Important : Screen("important")
}

@Composable
fun AppNavHost(viewModel: ShoppingViewModel) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) { HomeScreen(navController, viewModel) }
        composable(Screen.Important.route) { ImportantScreen(navController, viewModel) }
    }
}
