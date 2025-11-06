package com.example.coroutine_app4.navManager

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.coroutine_app4.viewModels.CoroutinesViewModel
import com.example.coroutine_app4.views.ButtonsView
import com.example.coroutine_app4.views.DashboardView

@Composable
fun NavManager(viewModel: CoroutinesViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppDestinations.INICIO
    ) {
        composable(AppDestinations.INICIO) {
            DashboardView(navController)
        }
        composable(AppDestinations.BOTONES) {
            ButtonsView(navController, viewModel)
        }
    }
}

object AppDestinations {
    const val INICIO = "inicio"
    const val BOTONES = "botones_view"
}