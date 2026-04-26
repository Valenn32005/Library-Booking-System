# Prototipo

## Objetivo del prototipo

- El prototipo tiene como objetivo representar de forma simple el flujo principal del sistema de gestión de turnos de la Biblioteca, enfocándose en la reserva, consulta de disponibilidad y administración de turnos.
- Se busca evidenciar el recorrido funcional del usuario sin entrar en detalles de diseño visual avanzado, priorizando la comprensión del flujo.

## Historias y escenarios cubiertos

| Historia | Escenario principal | Storybook |
| --- | --- | --- |
| HU-01 | Reserva de un turno disponible | `docs/ux/storybook/src/HU-01-reserva.html` |
| HU-03 | Consulta de disponibilidad de turnos | `docs/ux/storybook/src/HU-03-disponibilidad.html` |
| HU-04 | Gestión administrativa de reservas | `docs/ux/storybook/src/HU-04-admin-reservas.html` |

## Pantallas o recorridos cubiertos

- Flujo de reserva de turno: selección de fecha, sala y horario, con confirmación de la reserva y visualización de estados (éxito y error). (HU-01)
- Flujo de consulta de disponibilidad: visualización de turnos disponibles por sala y fecha, incluyendo estado alternativo sin disponibilidad. (HU-03)
- Flujo de gestión administrativa: visualización de reservas existentes, acción de cancelación y reflejo del cambio de estado. (HU-04)

## Storybook

- archivo base del prototipo: `docs/ux/storybook/index.html`
- stories editables del alumno: `docs/ux/storybook/src/`
- cada story debe representar una pantalla, un estado o una transición básica del flujo principal

## Link read-only

- El prototipo se visualiza mediante el archivo HTML en `docs/ux/storybook/index.html` y dentro se podria navegar a los siguientes archivos:
- `docs/ux/storybook/src/HU-01-reserva.html`
- `docs/ux/storybook/src/HU-03-disponibilidad.html`
- `docs/ux/storybook/src/HU-04-admin-reservas.html`

## Export congelado

- `docs/ux/exports/prototipo-hu-01-03-04.html`
- Export congelado que integra los flujos principales de HU-01, HU-03 y HU-04 en una versión estática de referencia.

## Decisiones de UX visibles

- Se prioriza un flujo simple y lineal para la reserva de turnos.
- Se utilizan formularios básicos para representar la interacción del usuario.
- Se muestran estados claros del sistema: confirmación de reserva y mensajes de error.
- La disponibilidad se presenta filtrada mostrando solo turnos disponibles para evitar confusión.
- Las acciones administrativas reflejan cambios de estado visibles en las reservas.
- Se evita complejidad visual para enfocar la comprensión del flujo funcional.