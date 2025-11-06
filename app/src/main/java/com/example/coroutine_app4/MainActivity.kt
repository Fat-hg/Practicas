package com.example.coroutine_app4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.coroutine_app4.navManager.NavManager
import com.example.coroutine_app4.ui.theme.Coroutine_app4Theme
import com.example.coroutine_app4.viewModels.CoroutinesViewModel

class MainActivity : ComponentActivity() {

    private val coroutinesViewModel: CoroutinesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Coroutine_app4Theme {
                NavManager(viewModel = coroutinesViewModel)
            }
        }
    }
}