# Prototipo

## Objetivo del prototipo

- El prototipo tiene como objetivo representar de forma simple el flujo principal del sistema de gestión de reservas de salas de la Biblioteca.
- Se enfoca en la reserva de turnos, la consulta de disponibilidad, la gestión administrativa centralizada y la cancelación de reservas.
- Se busca evidenciar el recorrido funcional del usuario sin profundizar en decisiones de diseño visual, priorizando la comprensión del flujo y la trazabilidad con las Historias de Usuario.

## Historias y escenarios cubiertos

| Historia | Escenario principal | Storybook |
| --- | --- | --- |
| HU-01 | Reserva de un turno disponible | `docs/ux/storybook/src/HU-01-reserva.html` |
| HU-03 | Consulta de disponibilidad de salas | `docs/ux/storybook/src/HU-03-disponibilidad.html` |
| HU-04 | Gestión centralizada de reservas por personal | `docs/ux/storybook/src/HU-04.html` |
| HU-09 | Cancelación de una reserva existente | `docs/ux/storybook/src/HU-09-cancelacion-reservas.html` |

## Pantallas o recorridos cubiertos

- **Flujo de reserva de turno (HU-01):**
  Selección de fecha, sala y horario, validación de disponibilidad y confirmación de la reserva, incluyendo estados de éxito y error.

- **Flujo de consulta de disponibilidad (HU-03):**
  Visualización de horarios disponibles por sala y fecha, incluyendo el estado alternativo donde no existen turnos disponibles y el rechazo por fecha inválida.

- **Flujo de gestión administrativa (HU-04):**
  Registro de nueva reserva por personal, cancelación de reserva existente y rechazo por conflicto de disponibilidad al intentar reservar un turno ya ocupado.

- **Flujo de cancelación de reserva (HU-09):**
  Selección de una reserva existente, validación de su estado y cancelación de la misma, reflejando el impacto en la disponibilidad de la sala.

## Storybook

- Archivo base del prototipo:
  `docs/ux/storybook/index.html`

- Stories editables del alumno:
  `docs/ux/storybook/src/`

- Cada story representa una pantalla, un estado o una transición básica del flujo principal asociado a una Historia de Usuario.

## Link read-only

- El prototipo se visualiza mediante el archivo:
  `docs/ux/storybook/index.html`

- Desde allí se puede navegar a las siguientes stories:
  - `docs/ux/storybook/src/HU-01-reserva.html`
  - `docs/ux/storybook/src/HU-03-disponibilidad.html`
  - `docs/ux/storybook/src/HU-04.html`
  - `docs/ux/storybook/src/HU-09-cancelacion-reservas.html`

## Export congelado

- `docs/ux/exports/prototipo-HU-01-03-04-09.html`
- Export congelado que integra los flujos principales de HU-01, HU-03, HU-04 y HU-09 en una versión estática de referencia, utilizada para evaluación y trazabilidad.

## Decisiones de UX visibles

- Se prioriza un flujo simple y lineal para la reserva de turnos.
- Se utilizan formularios básicos para representar la interacción del usuario.
- Se muestran estados claros del sistema: confirmación de reserva, cancelación exitosa y mensajes de error.
- La disponibilidad se presenta filtrada, mostrando únicamente horarios disponibles para evitar confusión.
- Las acciones de cancelación reflejan cambios de estado visibles en las reservas y en la disponibilidad de las salas.
- La gestión administrativa distingue el rol del personal de biblioteca del rol del estudiante.
- Se evita complejidad visual para enfocar la comprensión del flujo funcional y la coherencia con las Historias de Usuario.

## Cómo conectar una story con la API

No hay que inventar la integración desde cero. El template ya trae tres piezas listas y cada una tiene un rol fijo.

| Archivo | Rol | Qué se cambia |
| --- | --- | --- |
| `docs/ux/storybook/src/storybook-demo.config.json` | Configuración de la story | URL del endpoint, texto visible, nombre del request y mensajes de éxito o error |
| `docs/ux/storybook/src/storybook-demo.js` | Lógica genérica | Lee la config, hace el `fetch` al backend y pinta la respuesta |
| `docs/ux/storybook/src/HU-XX-....html` | Vista de la historia | Muestra los datos de la pantalla y referencia la config y el script comunes |

La regla es simple:

- si cambia el servicio, cambiás `apiUrl` en el JSON;
- si cambia el texto visible de la story, cambiás el mismo JSON;
- si agregás otra historia, copiás el HTML pero no reescribís el JavaScript.

Ejemplo de configuración mínima:

```json
{
  "title": "Salud del sistema",
  "subtitle": "Verificación local contra un endpoint de ejemplo",
  "apiUrl": "/api/health",
  "requestLabel": "GET /api/health",
  "successHint": "La API respondió bien en el mismo localhost.",
  "failureHint": "Si falla, levantá Spring Boot y volvé a probar."
}
```

Pasos concretos:

1. Implementá el endpoint en Spring Boot.
2. Elegí la URL exacta que vas a exponer, por ejemplo `/api/recurso-principal` o `/api/recursos`.
3. Copiá una story HTML del template y cambiá solo el contenido visible de la historia.
4. Editá `storybook-demo.config.json` para apuntar al endpoint nuevo y ajustar los textos.
5. No toques la lógica de `storybook-demo.js` para cada historia: el script ya sabe leer la config y llamar al backend.
6. Probá todo desde `http://localhost:8080/docs/ux/storybook/index.html`.
