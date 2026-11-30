package com.example.callapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dao = (application as CallApp).database.callDao()
        val viewModel = CallViewModel(dao)

        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "main") {

                composable("main") {
                    MainScreen(navController, viewModel)
                }

                composable("history") {
                    HistoryScreen(navController, viewModel)
                }

                composable(
                    route = "calling/{number}",
                    arguments = listOf(navArgument("number") { type = NavType.StringType })
                ) { backStackEntry ->
                    val number = backStackEntry.arguments?.getString("number") ?: ""
                    CallingScreen(navController, number, viewModel)
                }
            }
        }
    }
}