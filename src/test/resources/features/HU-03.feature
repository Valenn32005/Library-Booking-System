# language: es
@HU-03
Característica: Visualización de disponibilidad de turnos
  Como estudiante
  Quiero ver la disponibilidad de turnos
  Para elegir un horario válido sin conflictos

  Antecedentes:
    Dado que la biblioteca "Biblioteca Central" tiene la sala "Sala 2"

  Escenario: Consulta de disponibilidad con turnos libres
    Dado que existen los siguientes turnos para la sala "Sala 2" el día "27/04/2026":
      | horaInicio | horaFin | estado     |
      | 09:00      | 10:00   | disponible |
      | 10:00      | 11:00   | ocupado    |
      | 11:00      | 12:00   | disponible |
    Cuando el estudiante "Juan Pérez" consulta la disponibilidad de la sala "Sala 2" para el día "27/04/2026"
    Entonces el sistema muestra los siguientes turnos disponibles:
      | horaInicio | horaFin |
      | 09:00      | 10:00   |
      | 11:00      | 12:00   |

  Escenario: Consulta de sala sin turnos disponibles
    Dado que todos los turnos de la sala "Sala 3" el día "27/04/2026" están ocupados
    Cuando el estudiante "Juan Pérez" consulta la disponibilidad de la sala "Sala 3" para el día "27/04/2026"
    Entonces el sistema informa que no hay turnos disponibles

  Escenario: Consulta con fecha inválida
    Dado que la biblioteca "Biblioteca Central" tiene la sala "Sala 2"
    Cuando el estudiante "Juan Pérez" consulta la disponibilidad de la sala "Sala 2" para el día "32/04/2026"
    Entonces el sistema informa que la fecha ingresada no es válida

  Esquema del escenario: Consulta de disponibilidad por distintas salas
    Dado que existen turnos para la sala <sala> el día <fecha>:
      | horaInicio | horaFin | estado     |
      | 10:00      | 11:00   | ocupado    |
      | 11:00      | 12:00   | disponible |
    Cuando el estudiante "<estudiante>" consulta la disponibilidad de la sala <sala> para el día <fecha>
    Entonces el sistema muestra los siguientes turnos disponibles:
      | horaInicio | horaFin |
      | 11:00      | 12:00   |

    Ejemplos:
      | estudiante | sala    | fecha       |
      | Juan Pérez | Sala 2  | 27/04/2026  |
      | Ana López  | Sala 3  | 27/04/2026  |