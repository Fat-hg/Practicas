package com.example.navigation2.presentation.views

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsView(navController: NavController, studentId: Long){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Detalles del Estudiante")
                },
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { padding ->
        DetailContent(padding, studentId)
    }
}

@Composable
private fun DetailContent(paddingValues: PaddingValues, studentId: Long){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(20.dp),
        contentAlignment = Alignment.TopStart
    ) {
        Column {
            Text(
                text = "estudiante:",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "$studentId",
                fontSize = 32.sp,
                fontWeight = FontWeight.Light
            )
        }
    }
}