package com.example.botones_app1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.botones_app1.presentations.navManger.NavigationManager
import com.example.botones_app1.ui.theme.Botones_app1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Botones_app1Theme {
                NavigationManager()
            }
        }
    }
}