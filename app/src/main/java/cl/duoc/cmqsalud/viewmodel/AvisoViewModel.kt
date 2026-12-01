package cl.duoc.cmqsalud.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.cmqsalud.data.remote.RetrofitClient
import cl.duoc.cmqsalud.data.repository.AvisoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AvisoViewModel : ViewModel() {
    private val repository = AvisoRepository(RetrofitClient.api)

    private val _uiState = MutableStateFlow(AvisoUiState())
    val uiState = _uiState.asStateFlow()

    fun cargarAvisos() {
        viewModelScope.launch {
            _uiState.value = AvisoUiState(cargando = true)
            try {
                val resultado = repository.obtenerAvisos()
                _uiState.value = AvisoUiState(datos = resultado)
            } catch (e: Exception) {
                _uiState.value = AvisoUiState(
                    error = "No fue posible cargar los avisos. Revisa tu conexión."
                )
            }
        }
    }
}