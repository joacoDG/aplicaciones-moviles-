package cl.duoc.cmqsalud.data.repository

import cl.duoc.cmqsalud.data.model.Aviso
import cl.duoc.cmqsalud.data.remote.ApiService

class AvisoRepository(
    private val api: ApiService
) {
    suspend fun obtenerAvisos(): List<Aviso> {
        return api.obtenerAvisos()
    }
}