# language: es
@verificacion-funcional
Característica: Verificación funcional de la API para el ejercicio 4
  Como estudiante
  Quiero probar la API con un flujo completo y concreto
  Para demostrar que la disponibilidad, las reservas y las cancelaciones se mantienen consistentes

  Escenario: Disponibilidad inicial, seis reservas, cuatro confirmaciones y dos cancelaciones
    Dado que la sala "Sala 101" tiene los siguientes turnos disponibles el día "12/06/2026":
      | horaInicio | horaFin | estado     | tipoConfirmacion |
      | 09:00      | 09:30   | disponible | manual           |
      | 09:30      | 10:00   | disponible | manual           |
      | 10:00      | 10:30   | disponible | manual           |
      | 10:30      | 11:00   | disponible | manual           |
      | 11:00      | 11:30   | disponible | manual           |
      | 11:30      | 12:00   | disponible | manual           |
    Cuando consulto la disponibilidad de la sala "Sala 101" para el día "12/06/2026"
    Entonces se presentan 6 turnos disponibles
    Cuando creo una reserva para el estudiante "Ana Perez" con legajo "10001" en la sala "Sala 101" el día "12/06/2026" de "09:00" a "09:30"
    Entonces la reserva se crea con código "RES-20260612-0900" y estado "pendiente"
    Cuando creo una reserva para el estudiante "Bruno Diaz" con legajo "10002" en la sala "Sala 101" el día "12/06/2026" de "09:30" a "10:00"
    Entonces la reserva se crea con código "RES-20260612-0930" y estado "pendiente"
    Cuando creo una reserva para el estudiante "Carla Gomez" con legajo "10003" en la sala "Sala 101" el día "12/06/2026" de "10:00" a "10:30"
    Entonces la reserva se crea con código "RES-20260612-1000" y estado "pendiente"
    Cuando creo una reserva para el estudiante "Diego Ruiz" con legajo "10004" en la sala "Sala 101" el día "12/06/2026" de "10:30" a "11:00"
    Entonces la reserva se crea con código "RES-20260612-1030" y estado "pendiente"
    Cuando creo una reserva para el estudiante "Elena Torres" con legajo "10005" en la sala "Sala 101" el día "12/06/2026" de "11:00" a "11:30"
    Entonces la reserva se crea con código "RES-20260612-1100" y estado "pendiente"
    Cuando creo una reserva para el estudiante "Facundo Silva" con legajo "10006" en la sala "Sala 101" el día "12/06/2026" de "11:30" a "12:00"
    Entonces la reserva se crea con código "RES-20260612-1130" y estado "pendiente"
    Cuando confirmo la reserva "RES-20260612-0900"
    Entonces la reserva queda en estado "confirmada"
    Cuando confirmo la reserva "RES-20260612-0930"
    Entonces la reserva queda en estado "confirmada"
    Cuando confirmo la reserva "RES-20260612-1000"
    Entonces la reserva queda en estado "confirmada"
    Cuando confirmo la reserva "RES-20260612-1030"
    Entonces la reserva queda en estado "confirmada"
    Cuando cancelo la reserva "RES-20260612-0900"
    Entonces la reserva queda en estado "cancelada"
    Cuando cancelo la reserva "RES-20260612-0930"
    Entonces la reserva queda en estado "cancelada"
    Cuando consulto la disponibilidad de la sala "Sala 101" para el día "12/06/2026"
    Entonces se presentan 2 turnos disponibles
    Y los turnos disponibles incluyen "09:00" y "09:30"
