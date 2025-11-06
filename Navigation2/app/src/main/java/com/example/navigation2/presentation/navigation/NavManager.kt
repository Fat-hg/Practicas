package com.example.navigation2.presentation.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.navigation2.presentation.views.DetailsView
import com.example.navigation2.presentation.views.HomeView

@Composable
fun NavManager(){
    val controller = rememberNavController()

    NavHost(
        navController = controller,
        startDestination = "home_screen"
    ){
        composable(route = "home_screen") {
            HomeView(controller)
        }

        composable(
            route = "detail_screen/{studentId}",
            arguments = listOf(
                navArgument("studentId"){
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->
            val studentId = backStackEntry.arguments?.getLong("studentId") ?: 0L
            DetailsView(controller, studentId)
        }
    }
}