package cl.duoc.cmqsalud

import cl.duoc.cmqsalud.data.model.Horario

object HorarioValidator {

    // Verifica que un horario tenga todos sus campos obligatorios completos
    fun esHorarioValido(horario: Horario): Boolean {
        return horario.fecha.isNotBlank() &&
                horario.turno.isNotBlank() &&
                horario.horaInicio.isNotBlank() &&
                horario.horaFin.isNotBlank() &&
                horario.area.isNotBlank()
    }

    // Cuenta cuántos horarios pertenecen a un área específica (ignorando mayúsculas/espacios)
    fun contarTurnosPorArea(horarios: List<Horario>, areaBuscada: String): Int {
        if (areaBuscada.isBlank()) return 0
        return horarios.count {
            it.area.trim().equals(areaBuscada.trim(), ignoreCase = true)
        }
    }
}