package cl.duoc.cmqsalud.viewmodel

import cl.duoc.cmqsalud.data.model.Horario

data class HorarioUiState(
    val cargando: Boolean = false,
    val datos: List<Horario> = emptyList(),
    val error: String? = null
)