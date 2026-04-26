# language: es
@HU-01
Característica: Reserva digital de turnos de biblioteca
  Como estudiante
  Quiero reservar un turno de forma digital
  Para obtener una reserva confirmada o pendiente según el tipo de turno

  Antecedentes:
    Dado que la biblioteca "Biblioteca Central" tiene la sala "Sala 2" con capacidad 4

  Escenario: Reserva exitosa con confirmación automática
    Dado que el turno del día "27/04/2026" de 10:00 a 11:00 en la sala "Sala 2" está disponible
    Y que el turno es de tipo "individual"
    Cuando el estudiante "Juan Pérez" con legajo "12345" solicita reservar ese turno
    Entonces se crea una reserva para el estudiante "Juan Pérez"
    Y la reserva queda con estos datos:
      | atributo           | valor                  |
      | codigo            | RES-20260427-1000      |
      | estado            | confirmada             |
      | tipoConfirmacion  | automatica             |

  Escenario: Reserva con validación manual
    Dado que el turno del día "27/04/2026" de 12:00 a 13:00 en la sala "Sala 2" está disponible
    Y que el turno es de tipo "grupal"
    Cuando el estudiante "Juan Pérez" con legajo "12345" solicita reservar ese turno
    Entonces se crea una reserva para el estudiante "Juan Pérez"
    Y la reserva queda con estos datos:
      | atributo           | valor                  |
      | codigo            | RES-20260427-1200      |
      | estado            | pendiente              |
      | tipoConfirmacion  | manual                 |

  Escenario: Intento de reserva en un turno ocupado
    Dado que el turno del día "27/04/2026" de 10:00 a 11:00 en la sala "Sala 2" ya está reservado
    Cuando el estudiante "Juan Pérez" con legajo "12345" intenta reservar ese turno
    Entonces el sistema rechaza la reserva
    Y se informa que el turno no está disponible