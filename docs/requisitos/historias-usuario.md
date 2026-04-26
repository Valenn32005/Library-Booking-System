# Historias de usuario

## Backlog

| ID | Historia | Evidencia principal | Épica opcional |
| --- | --- | --- | --- |
| HU-01 | Como estudiante, quiero reservar un turno de forma digital, para asegurarme de tener disponibilidad confirmada sin depender del personal | P01, P02, P04 | Gestión de turnos |
| HU-02 | Como estudiante, quiero recibir una confirmación del estado de mi reserva, para saber si está pendiente o confirmada | P02, P17 | Notificaciones |
| HU-03 | Como estudiante, quiero ver la disponibilidad de turnos en tiempo real, para elegir un horario válido | P05, P11 | Gestión de turnos |
| HU-04 | Como personal de biblioteca, quiero gestionar todas las reservas en un sistema centralizado, para evitar superposiciones y errores | P01, P05 | Administración |
| HU-05 | Como personal de biblioteca, quiero registrar cancelaciones y modificaciones, para mantener un historial confiable | P04, P09 | Administración |
| HU-06 | Como personal de biblioteca, quiero que el sistema valide automáticamente disponibilidad y capacidad al registrar una reserva, para evitar conflictos | P10, P13 | Reglas de negocio |
| HU-07 | Como estudiante, quiero recibir recordatorios del turno, para no olvidarme de asistir | P17, P20 | Notificaciones |
| HU-08 | Como responsable de la biblioteca, quiero acceder a métricas de uso y cancelaciones, para mejorar la planificación | P19, P18 | Reportes |
HU-09 | Como estudiante, quiero cancelar un turno reservado, para liberar el horario en caso de no poder asistir | P24 | Gestión de turnos |

## Historias priorizadas

| ID | Motivo de prioridad | Feature esperado |
| --- | --- | --- |
| HU-01 | Problema central: reservas manuales y desordenadas generan errores y superposición | `src/test/resources/features/HU-01.feature` |
| HU-03 | Sin visibilidad de disponibilidad no se puede evitar conflictos | `src/test/resources/features/HU-03.feature` |
| HU-04 | El sistema centralizado es clave para resolver todos los problemas actuales | `src/test/resources/features/HU-04.feature` |

## Criterios de calidad

- El backlog debe contener al menos 6 historias.
- Deben priorizarse al menos 3 historias.
- Cada historia priorizada debe tener un `HU-xx.feature` 1:1.
- Cada feature debe usar `# language: es`.
- Las features deben mantenerse legibles y alineadas con el modelo de dominio.
- Las features deben usar valores concretos de la historia: nombres, objetos, fechas, códigos, estados y cantidades reales del recorte, no placeholders genéricos.
- No pongas en `Dado` datos que el sistema genera como parte del resultado del flujo: esos datos van en `Entonces`, en una tabla de salida o en el paso que describa la respuesta del sistema.
- Cuando un mismo escenario admita distintos contextos, usá `Esquema del escenario` + `Ejemplos` o `Data Table` para dejarlo visible.
