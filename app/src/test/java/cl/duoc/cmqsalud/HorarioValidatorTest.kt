package cl.duoc.cmqsalud

import cl.duoc.cmqsalud.data.model.Horario
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HorarioValidatorTest {

    // --- PRUEBAS PARA esHorarioValido ---

    @Test
    fun esHorarioValido_conDatosCompletos_retornaTrue() {
        // Caso válido: todos los campos tienen información
        val horario = Horario(
            id = "1",
            fecha = "2026-11-30",
            turno = "Mañana",
            horaInicio = "08:00",
            horaFin = "16:00",
            area = "Urgencias"
        )

        val resultado = HorarioValidator.esHorarioValido(horario)

        assertTrue(resultado)
    }

    @Test
    fun esHorarioValido_conAreaVacia_retornaFalse() {
        // Caso inválido: falta un campo obligatorio (area)
        val horario = Horario(
            id = "2",
            fecha = "2026-11-30",
            turno = "Noche",
            horaInicio = "20:00",
            horaFin = "08:00",
            area = ""
        )

        val resultado = HorarioValidator.esHorarioValido(horario)

        assertFalse(resultado)
    }

    @Test
    fun esHorarioValido_conSoloEspaciosEnBlanco_retornaFalse() {
        // Caso de borde: el campo no está vacío ("") pero solo tiene espacios
        val horario = Horario(
            id = "3",
            fecha = "2026-11-30",
            turno = "   ",
            horaInicio = "08:00",
            horaFin = "16:00",
            area = "Pediatría"
        )

        val resultado = HorarioValidator.esHorarioValido(horario)

        assertFalse(resultado)
    }

    // --- PRUEBAS PARA contarTurnosPorArea ---

    @Test
    fun contarTurnosPorArea_conCoincidencias_retornaCantidadCorrecta() {
        // Caso válido: existen 2 turnos de Urgencias (incluso con distinta mayúscula)
        val lista = listOf(
            Horario("1", "2026-11-30", "Mañana", "08:00", "16:00", "Urgencias"),
            Horario("2", "2026-11-30", "Tarde", "16:00", "00:00", "urgencias"),
            Horario("3", "2026-12-01", "Mañana", "08:00", "16:00", "Pediatría")
        )

        val resultado = HorarioValidator.contarTurnosPorArea(lista, "Urgencias")

        assertEquals(2, resultado)
    }

    @Test
    fun contarTurnosPorArea_conAreaInexistente_retornaCero() {
        // Caso inválido: se busca un área que no existe en la lista
        val lista = listOf(
            Horario("1", "2026-11-30", "Mañana", "08:00", "16:00", "Urgencias")
        )

        val resultado = HorarioValidator.contarTurnosPorArea(lista, "Cardiología")

        assertEquals(0, resultado)
    }

    @Test
    fun contarTurnosPorArea_conListaVacia_retornaCero() {
        // Caso de borde: la lista de horarios viene vacía
        val listaVacia = emptyList<Horario>()

        val resultado = HorarioValidator.contarTurnosPorArea(listaVacia, "Urgencias")

        assertEquals(0, resultado)
    }
}