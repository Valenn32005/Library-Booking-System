# language: es
@HU-03 @disponibilidad-salas
Característica: Visualización de disponibilidad de salas
  Como estudiante
  Quiero ver la disponibilidad de salas
  Para organizar mi tiempo de estudio con anticipación

  Antecedentes:
    Dado que la biblioteca tiene la sala "Sala 2"

  Escenario: Consulta de disponibilidad con horarios libres
    Dado que la sala "Sala 2" tiene los siguientes horarios el día "27/04/2026":
      | horaInicio | horaFin | estado     |
      | 09:00      | 10:00   | disponible |
      | 10:00      | 11:00   | ocupado    |
      | 11:00      | 12:00   | disponible |
    Cuando el estudiante "Juan Pérez" consulta la disponibilidad de la sala "Sala 2" para el día "27/04/2026"
    Entonces se presentan los siguientes horarios disponibles de la sala:
      | horaInicio | horaFin |
      | 09:00      | 10:00   |
      | 11:00      | 12:00   |

  Escenario: Consulta de sala sin disponibilidad
    Dado que la sala "Sala 3" tiene todos sus horarios ocupados el día "27/04/2026"
    Cuando el estudiante "Juan Pérez" consulta la disponibilidad de la sala "Sala 3" para el día "27/04/2026"
    Entonces no se presentan horarios disponibles

  Escenario: Consulta con fecha inválida
    Cuando el estudiante "Juan Pérez" consulta la disponibilidad de la sala "Sala 2" para el día "32/04/2026"
    Entonces la consulta es rechazada por fecha inválida

  Esquema del escenario: Consulta de disponibilidad por distintas salas
    Dado que la sala <sala> tiene los siguientes horarios el día <fecha>:
      | horaInicio | horaFin | estado     |
      | 10:00      | 11:00   | ocupado    |
      | 11:00      | 12:00   | disponible |
    Cuando el estudiante "<estudiante>" consulta la disponibilidad de la sala <sala> para el día <fecha>
    Entonces se presentan los siguientes horarios disponibles de la sala:
      | horaInicio | horaFin |
      | 11:00      | 12:00   |

    Ejemplos:
      | estudiante | sala   | fecha      |
      | Juan Pérez | Sala 2 | 27/04/2026 |
      | Ana López  | Sala 3 | 27/04/2026 |
