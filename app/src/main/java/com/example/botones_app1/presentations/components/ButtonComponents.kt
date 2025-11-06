package com.exemple.botones_app1.presentations.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun PrimaryButton(
    text: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    action: () -> Unit = {}
) {
    Button(
        onClick = action,
        enabled = enabled,
        modifier = modifier
    ) {
        Text(text = text)
    }
}

@Composable
fun BorderButton(
    label: String = "Outlined",
    onPress: () -> Unit = {}
) {
    OutlinedButton(onClick = onPress) {
        Text(label)
    }
}

@Composable
fun BackIconButton(clickHandler: () -> Unit) {
    IconButton(onClick = clickHandler) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Regresar"
        )
    }
}

@Composable
fun ActionButton(performAction: () -> Unit) {
    FloatingActionButton(onClick = performAction) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Agregar"
        )
    }
}