# Historia de dominio

## Escenario elegido

- Un estudiante reserva un turno en la biblioteca.

## Recorte aplicado

- Se considera únicamente la reserva de turnos individuales.
- No se incluyen turnos grupales.
- No se consideran políticas de penalización o cancelación.
- No se incluye validación de identidad del usuario.
- No se incluye prioridad de turnos.
- No se definen límites de turnos por usuario o por sala.

## Actores

- Estudiante.
- Personal de biblioteca.

## Objetos de trabajo

- Solicitud de turno.
- Agenda de turnos.
- Sala de estudio.
- Confirmación de turno.

## Historia paso a paso

![Historia de dominio](historia-dominio.png)

1. El estudiante completa los datos de la solicitud de turno.
2. El personal de biblioteca recibe la solicitud de turno.
3. El personal de biblioteca consulta la agenda de turnos.
4. El personal de biblioteca verifica la disponibilidad de la sala de estudio.
5. El personal de biblioteca registra el turno y genera la confirmación de turno que es enviada al estudiante.

## Dudas y supuestos

- No está definido si existe un límite de turnos por usuario.
- No está claro si todas las reservas requieren validación del personal.
- Se asume que la disponibilidad depende de la sala y del tipo de turno.

## Criterios de control

- trabajar un solo escenario;
- preferir una primera versión sobre el happy path;
- no mezclar procesos distintos en una sola historia.
