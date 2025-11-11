package com.example.examen_unidad2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.examen.data.local.entity.FormEntry
import com.example.examen.viewmodel.FormViewModel

@Composable
fun FormScreen(
    formViewModel: FormViewModel,
    onBack: () -> Unit
) {
    val nombre by formViewModel.nombre.collectAsState()
    val correo by formViewModel.correo.collectAsState()
    val entries by formViewModel.allEntries.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Formulario de Registro", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = formViewModel::updateNombre,
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = correo,
            onValueChange = formViewModel::updateCorreo,
            label = { Text("Correo") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { formViewModel.saveEntry() },
                enabled = nombre.isNotBlank() && correo.isNotBlank(),
                modifier = Modifier.weight(1f)
            ) {
                Text("Guardar")
            }

            OutlinedButton(onClick = onBack, modifier = Modifier.weight(1f)) {
                Text("Volver")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Registros guardados:", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(entries) { entry ->
                EntryCard(entry = entry, onDelete = { formViewModel.deleteEntry(entry) })
            }
        }
    }
}

@Composable
fun EntryCard(entry: FormEntry, onDelete: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = entry.nombre,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = entry.correo,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            OutlinedButton(onClick = onDelete) {
                Text("Borrar")
            }
        }
    }
}