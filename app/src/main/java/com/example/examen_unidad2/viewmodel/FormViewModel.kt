import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen.data.local.entity.FormEntry
import com.example.examen.data.repository.FormRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FormViewModel(private val repository: FormRepository) : ViewModel() {

    private val _nombre = MutableStateFlow("")
    val nombre: StateFlow<String> = _nombre.asStateFlow()

    private val _correo = MutableStateFlow("")
    val correo: StateFlow<String> = _correo.asStateFlow()

    val allEntries: StateFlow<List<FormEntry>> = repository.allEntries
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun updateNombre(newNombre: String) {
        _nombre.value = newNombre
    }

    fun updateCorreo(newCorreo: String) {
        _correo.value = newCorreo
    }

    fun saveEntry() {
        if (_nombre.value.isNotBlank() && _correo.value.isNotBlank()) {
            viewModelScope.launch {
                val entry = FormEntry(
                    nombre = _nombre.value.trim(),
                    correo = _correo.value.trim()
                )
                repository.insertEntry(entry)
                // Limpiar los campos después de guardar
                _nombre.value = ""
                _correo.value = ""
            }
        }
    }

    fun deleteEntry(entry: FormEntry) {
        viewModelScope.launch {
            repository.deleteEntry(entry)
        }
    }
}