package cl.duoc.cmqsalud.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.cmqsalud.data.remote.RetrofitClient
import cl.duoc.cmqsalud.data.repository.HorarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HorarioViewModel : ViewModel() {
    private val repository = HorarioRepository(RetrofitClient.api)

    private val _uiState = MutableStateFlow(HorarioUiState())
    val uiState = _uiState.asStateFlow()

    fun cargarHorarios() {
        viewModelScope.launch {
            _uiState.value = HorarioUiState(cargando = true)
            try {
                val resultado = repository.obtenerHorarios()
                _uiState.value = HorarioUiState(datos = resultado)
            } catch (e: Exception) {
                _uiState.value = HorarioUiState(
                    error = "No fue posible cargar los horarios. Revisa tu conexión."
                )
            }
        }
    }
}