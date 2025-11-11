package com.example.examen_unidad2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.examen_unidad2.data.datastore.DataStoreDarkMode
import com.example.examen_unidad2.data.local.AppDatabase
import com.example.examen_unidad2.data.repository.FormRepository
import com.example.examen_unidad2.ui.AppNav
import com.example.examen_unidad2.ui.theme.ExamenAppTheme
import com.example.examen_unidad2.viewmodel.FormViewModel
import com.example.examen_unidad2.viewmodel.ThemeViewModel

class MainActivity : ComponentActivity() {

    private lateinit var themeViewModel: ThemeViewModel
    private lateinit var formViewModel: FormViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        val dataStore = DataStoreDarkMode(applicationContext)
        themeViewModel = ThemeViewModel(dataStore)


        val database = AppDatabase.getDatabase(applicationContext)
        val repository = FormRepository(database.formDao())
        formViewModel = FormViewModel(repository)

        setContent {
            val isDarkTheme by themeViewModel.isDarkTheme.collectAsState()

            ExamenAppTheme(darkTheme = isDarkTheme) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNav(
                        themeViewModel = themeViewModel,
                        formViewModel = formViewModel
                    )
                }
            }
        }
    }
}

annotation class ExamenAppTheme(val darkTheme: Boolean, val function: () -> Unit)
