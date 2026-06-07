# language: es
@HU-01 @creacion-reserva
Característica: Reserva digital de turnos de biblioteca
  Como estudiante
  Quiero reservar un turno de forma digital
  Para asegurarme de contar con un espacio disponible cuando lo necesito

  Antecedentes:
    Dado que la biblioteca tiene la sala "Sala 2" con capacidad 4

  Escenario: Reserva exitosa con confirmación automática
    Dado que el turno del día "27/04/2026" de 10:00 a 11:00 en la sala "Sala 2" está disponible
    Y que el turno tiene confirmación automática
    Cuando el estudiante "Juan Pérez" con legajo "12345" solicita reservar ese turno
    Entonces se crea una reserva para el estudiante "Juan Pérez"
    Y la reserva queda con estos datos:
      | atributo          | valor                 |
      | codigo            | RES-20260427-1000     |
      | estado            | confirmada            |
      | tipoConfirmacion  | automatica            |

  Escenario: Reserva de turno que requiere validación manual
    Dado que el turno del día "27/04/2026" de 12:00 a 13:00 en la sala "Sala 2" está disponible
    Y que el turno requiere validación manual por el personal
    Cuando el estudiante "Juan Pérez" con legajo "12345" solicita reservar ese turno
    Entonces se crea una reserva para el estudiante "Juan Pérez"
    Y la reserva queda con estos datos:
      | atributo          | valor                 |
      | codigo            | RES-20260427-1200     |
      | estado            | pendiente             |
      | tipoConfirmacion  | manual                |

  Escenario: Intento de reserva en un turno ocupado
    Dado que el turno del día "27/04/2026" de 10:00 a 11:00 en la sala "Sala 2" ya está reservado
    Cuando el estudiante "Juan Pérez" con legajo "12345" intenta reservar ese turno
    Entonces se rechaza la reserva
    Y se informa que el turno no está disponible