package com.example.examprob.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examprob.ui.auth.LoginScreen
import com.example.examprob.ui.list.ItemListScreen

//Файл навигации приложения

@Composable
fun AppNavHost(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ){
        composable("login") { // экран логина здесь
            LoginScreen {
                navController.navigate("list") {
                    popUpTo("login") { inclusive = true }
                }
            }
        }
        composable("list"){
            // экран списка здесь
            ItemListScreen()
        }
    }
}