package cl.duoc.cmqsalud.viewmodel

import cl.duoc.cmqsalud.data.model.Aviso

data class AvisoUiState(
    val cargando: Boolean = false,
    val datos: List<Aviso> = emptyList(),
    val error: String? = null
)