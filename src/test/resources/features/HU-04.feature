# language: es
@HU-04
Característica: Gestión centralizada de reservas de biblioteca
  Como personal de biblioteca
  Quiero gestionar todas las reservas en un sistema centralizado
  Para administrar de forma unificada la capacidad de las salas

  Escenario: Registro de una nueva reserva desde administración
    Dado que existe un turno el día "27/04/2026" de 12:00 a 13:00 en la sala "Sala 1"
    Y que no existe una reserva asociada a ese turno
    Cuando el personal "Carlos Ruiz" registra una reserva para el estudiante "María Gómez"
    Entonces se crea la reserva para "María Gómez"
    Y la reserva queda con estos datos:
      | atributo         | valor    |
      | estado           | pendiente |
      | tipoConfirmacion | manual    |

  Escenario: Registro de cancelación de una reserva existente
    Dado que existe una reserva "RES-20260427-1000" para el estudiante "Juan Pérez"
    Y que la reserva "RES-20260427-1000" está en estado "confirmada"
    Cuando el personal "Carlos Ruiz" registra la cancelación de la reserva
    Entonces la reserva "RES-20260427-1000" cambia a estado "cancelada"

  Escenario: Intento de registrar una reserva en un turno ya ocupado
    Dado que existe un turno el día "27/04/2026" de 12:00 a 13:00 en la sala "Sala 1"
    Y que ya existe una reserva asociada a ese turno
    Cuando el personal "Carlos Ruiz" intenta registrar una reserva para el estudiante "María Gómez"
    Entonces se rechaza la operación
    Y se informa un conflicto de disponibilidad
