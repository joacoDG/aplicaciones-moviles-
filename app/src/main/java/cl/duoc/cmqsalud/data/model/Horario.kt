package cl.duoc.cmqsalud.data.model

data class Horario(
    val id: String,
    val fecha: String,
    val turno: String,
    val horaInicio: String,
    val horaFin: String,
    val area: String
)