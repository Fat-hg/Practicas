package com.exemple.botones_app1.presentations.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.exemple.botones_app1.presentations.components.ActionButton
import com.exemple.botones_app1.presentations.components.PrimaryButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cuarto A") }
            )
        },
        floatingActionButton = {
            ActionButton {
                // Acción del FAB
            }
        }
    ) { padding ->
        MainScreenContent(padding, navController)
    }
}

@Composable
fun MainScreenContent(paddingValues: PaddingValues, navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        PrimaryButton(
            text = "Click",
            action = {
                navController.navigate("detail")
            }
        )

        Spacer(modifier = Modifier.height(4.dp))

        PrimaryButton(
            text = "Click 2",
            action = {
                println("Segundo botón presionado")
            }
        )

        Spacer(modifier = Modifier.height(4.dp))

        PrimaryButton(
            text = "Click 3",
            action = {
                println("Tercer botón ejecutado")
            }
        )
    }
}