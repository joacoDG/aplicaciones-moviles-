package cl.duoc.cmqsalud.data.model

data class Aviso(
    val id: String,
    val titulo: String,
    val mensaje: String,
    val fecha: String,
    val prioridad: String
)