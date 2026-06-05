# Historias de usuario

## Backlog

| ID | Historia | Evidencia principal | Épica opcional |
| --- | --- | --- | --- |
| HU-01 | Como estudiante, quiero reservar un turno de forma digital, para asegurarme de contar con un espacio disponible cuando lo necesito. | P01, P02, P04 | Gestión de turnos |
| HU-02 | Como estudiante, quiero recibir una confirmación del estado de mi reserva, para tener certeza sobre mi acceso a la sala. | P02, P17 | Notificaciones |
| HU-03 | Como estudiante, quiero consultar la disponibilidad de salas para una fecha determinada, para organizar mi tiempo de estudio con anticipación. | P05, P11 | Gestión de Salas |
| HU-04 | Como personal de biblioteca, quiero gestionar todas las reservas en un sistema centralizado, para administrar de forma unificada la capacidad de las salas. | P01, P05 | Administración |
| HU-05 | Como personal de biblioteca, quiero registrar cancelaciones y modificaciones, para contar con información completa sobre el uso de las salas. | P04, P09 | Administración |
| HU-06 | Como personal de biblioteca, quiero que el sistema controle la disponibilidad y capacidad al registrar una reserva, para asegurar una asignación ordenada de los espacios. | P10, P13 | Reglas de negocio |
| HU-07 | Como estudiante, quiero recibir recordatorios del turno, para poder cumplir con mi reserva. | P17, P20 | Notificaciones |
| HU-08 | Como responsable de la biblioteca, quiero acceder a métricas de uso y cancelaciones, para mejorar la planificación de los espacios. | P19, P18 | Reportes |
| HU-09 | Como estudiante, quiero cancelar un turno reservado, para liberar el espacio cuando no pueda asistir. | P09 | Gestión de turnos |

## Historias priorizadas

| ID | Motivo de prioridad | Feature esperado |
| --- | --- | --- |
| HU-01 | Permite la creación de reservas (flujo central del sistema) | `src/test/resources/features/HU-01.feature` |
| HU-03 | Permite consultar disponibilidad antes de reservar (@disponibilidad-salas) | `src/test/resources/features/HU-03.feature` |
| HU-04 | Gestión centralizada de reservas por personal de biblioteca (funcionalidad clave para resolver el problema central) | `src/test/resources/features/HU-04.feature` |
| HU-09 | Permite cancelar reservas existentes (@cancelacion-reserva) | `src/test/resources/features/HU-09.feature` |

## Criterios de calidad

- El backlog debe contener al menos 6 historias.
- Deben priorizarse al menos 3 historias.
- Cada historia priorizada debe tener un `HU-xx.feature` 1:1.
- Cada feature debe usar `# language: es`.
- Las features deben mantenerse legibles y alineadas con el modelo de dominio.
- Las features deben usar valores concretos de la historia: nombres, objetos, fechas, códigos, estados y cantidades reales del recorte, no placeholders genéricos.
- No pongas en `Dado` datos que el sistema genera como parte del resultado del flujo: esos datos van en `Entonces`, en una tabla de salida o en el paso que describa la respuesta del sistema.
- Cuando un mismo escenario admita distintos contextos, usá `Esquema del escenario` + `Ejemplos` o `Data Table` para dejarlo visible.
