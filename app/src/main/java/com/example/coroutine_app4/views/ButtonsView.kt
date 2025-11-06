package com.example.coroutine_app4.views

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.coroutine_app4.viewModels.CoroutinesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ButtonsView(navController: NavController, viewModel: CoroutinesViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Botones") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { padding ->
        ButtonsViewContent(padding, viewModel)
    }
}

@Composable
fun ButtonsViewContent(
    paddingValues: PaddingValues,
    viewModel: CoroutinesViewModel
) {
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        FilledTonalButton(
            onClick = { viewModel.functionOne() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Funcion 1")
        }

        FilledTonalButton(
            onClick = { viewModel.functionTwo() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Funcion 2")
        }

        FilledTonalButton(
            onClick = { viewModel.functionThree() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Funcion 3")
        }

        Spacer(modifier = Modifier.height(8.dp))

        ResultSection(
            isLoading = viewModel.isLoading.value,
            resultText = viewModel.result.value
        )
    }
}

@Composable
private fun ResultSection(isLoading: Boolean, resultText: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 100.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            when {
                isLoading -> {
                    CircularProgressIndicator()
                }
                resultText.isNotEmpty() -> {
                    Text(
                        text = resultText,
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }
    }
}