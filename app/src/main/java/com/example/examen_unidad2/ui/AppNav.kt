package com.example.examen_unidad2.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examen.ui.screens.DashboardScreen
import com.example.examen.ui.screens.FormScreen
import com.example.examen.ui.screens.ThemeScreen
import com.example.examen.viewmodel.FormViewModel
import com.example.examen.viewmodel.ThemeViewModel

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object Theme : Screen("theme")
    object Form : Screen("form")
}

@Composable
fun AppNav(
    themeViewModel: ThemeViewModel,
    formViewModel: FormViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route
    ) {
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onNavigateToTheme = {
                    navController.navigate(Screen.Theme.route)
                },
                onNavigateToForm = {
                    navController.navigate(Screen.Form.route)
                }
            )
        }

        composable(Screen.Theme.route) {
            ThemeScreen(
                themeViewModel = themeViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Form.route) {
            FormScreen(
                formViewModel = formViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}