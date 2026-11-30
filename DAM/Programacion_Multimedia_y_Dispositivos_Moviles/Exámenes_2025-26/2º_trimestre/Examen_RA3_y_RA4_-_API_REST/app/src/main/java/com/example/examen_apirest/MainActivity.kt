package com.example.examen_apirest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examen_apirest.ui.theme.ExamenAPIRestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamenAPIRestTheme {
                GoTNavigation()
            }
        }
    }
}

@Composable
fun GoTNavigation() {
    val navController = rememberNavController()
    val viewModel: ThronesViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "families"
    ) {
        composable("families") {
            FamiliesScreen(viewModel) { familyName ->
                navController.navigate("characters/$familyName")
            }
        }
        composable("characters/{family}") { backStackEntry ->
            val family = backStackEntry.arguments?.getString("family") ?: ""
            CharactersScreen(family, navController, viewModel)
        }
    }
}