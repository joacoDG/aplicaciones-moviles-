package cl.duoc.cmqsalud.data.remote

import cl.duoc.cmqsalud.data.model.Horario
import retrofit2.http.GET

interface ApiService {
    @GET("horarios")
    suspend fun obtenerHorarios(): List<Horario>
}