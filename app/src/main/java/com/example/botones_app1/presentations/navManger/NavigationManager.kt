package com.example.botones_app1.presentations.navManger
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.botones_app1.presentations.views.DetailScreen
import com.exemple.botones_app1.presentations.views.MainScreen


@Composable
fun NavigationManager() {
    val controller = rememberNavController()

    NavHost(
        navController = controller,
        startDestination = "main"
    ) {
        composable("main") {
            MainScreen(controller)
        }
        composable("detail") {
            DetailScreen(controller)
        }
    }
}