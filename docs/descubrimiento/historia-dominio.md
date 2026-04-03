# Historia de dominio

Archivos companion esperados:

- `docs/descubrimiento/historia-dominio.egn` o `docs/descubrimiento/historia-dominio.puml`
- `docs/descubrimiento/historia-dominio.svg` o `docs/descubrimiento/historia-dominio.png`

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

- Turno.
- Disponibilidad.
- Sala.
- Solicitud de turno.

## Historia paso a paso

![Historia de dominio](historia-dominio.png)

1. El estudiante identifica el tipo de turno que necesita.
2. El estudiante solicita un turno indicando horario y fecha.
3. El personal de biblioteca verifica la disponibilidad.
4. Si hay disponibilidad, el personal de biblioteca registra el turno.
5. El personal de biblioteca informa al estudiante la confirmación del turno.

## Dudas y supuestos

- No está definido si existe un límite de turnos por usuario.
- No está claro si todas las reservas requieren validación del personal.
- Se asume que la disponibilidad depende de la sala y del tipo de turno.

## Criterios de control

- trabajar un solo escenario;
- preferir una primera versión sobre el happy path;
- no mezclar procesos distintos en una sola historia.
