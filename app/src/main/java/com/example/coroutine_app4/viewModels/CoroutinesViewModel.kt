package com.example.coroutine_app4.viewModels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CoroutinesViewModel : ViewModel() {

    val result = mutableStateOf("")
    val isLoading = mutableStateOf(false)

    fun functionOne() {
        executeAsyncOperation {
            delay(5000)
            "Funcion uno cargada"
        }
    }

    fun functionTwo() {
        executeAsyncOperation {
            delay(5000)
            "Funcion dos cargada"
        }
    }

    fun functionThree() {
        executeAsyncOperation {
            delay(5000)
            "Funcion tres cargada"
        }
    }

    private fun executeAsyncOperation(operation: suspend () -> String) {
        viewModelScope.launch {
            isLoading.value = true
            result.value = withContext(Dispatchers.IO) {
                operation()
            }
            isLoading.value = false
        }
    }
}
