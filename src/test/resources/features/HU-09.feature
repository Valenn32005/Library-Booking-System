# language: es
@HU-09 @cancelacion-reserva
Característica: Cancelación de turnos reservados
  Como estudiante
  Quiero cancelar un turno reservado
  Para liberar el espacio cuando no pueda asistir

  Antecedentes:
    Dado que existe la sala "Sala 1" con capacidad 10
    Y que el estudiante "Juan Pérez" tiene una reserva confirmada con id "RES-20260427-1000"
    Y que la reserva "RES-20260427-1000" corresponde a la sala "Sala 1" el día "27/04/2026" de 10:00 a 11:00

  Escenario: Cancelación exitosa de una reserva
    Cuando el estudiante "Juan Pérez" cancela la reserva "RES-20260427-1000"
    Entonces la reserva "RES-20260427-1000" queda en estado "cancelada"
    Y la sala "Sala 1" queda disponible para el horario "10:00 a 11:00" el día "27/04/2026"

  Escenario: Cancelación de una reserva inexistente
    Cuando el estudiante "Juan Pérez" cancela la reserva "RES-99999999-9999"
    Entonces se rechaza la operación por reserva inexistente

  Escenario: Cancelación de una reserva ya cancelada
    Dado que existe una reserva "RES-20260427-1200" confirmada en la sala "Sala 1" el día "27/04/2026" de 12:00 a 13:00
    Y que la reserva "RES-20260427-1200" fue cancelada previamente
    Cuando el estudiante "Juan Pérez" cancela la reserva "RES-20260427-1200"
    Entonces se rechaza la operación porque la reserva ya está cancelada

  Esquema del escenario: Cancelación de reservas en distintos horarios
    Dado que existe la sala <sala>
    Y que el estudiante "<estudiante>" tiene una reserva confirmada con id "<reserva>"
    Y que la reserva "<reserva>" corresponde al horario <horario>
    Cuando el estudiante "<estudiante>" cancela la reserva "<reserva>"
    Entonces la reserva "<reserva>" queda en estado "cancelada"

    Ejemplos:
      | estudiante | reserva           | sala   | horario       |
      | Juan Pérez | RES-20260427-0900 | Sala 1 | 09:00 a 10:00 |
      | Ana López  | RES-20260427-1100 | Sala 2 | 11:00 a 12:00 |
