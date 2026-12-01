package cl.duoc.cmqsalud.data.repository

import cl.duoc.cmqsalud.data.model.Horario
import cl.duoc.cmqsalud.data.remote.ApiService

class HorarioRepository(
    private val api: ApiService
) {
    suspend fun obtenerHorarios(): List<Horario> {
        return api.obtenerHorarios()
    }
}