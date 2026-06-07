# Freeze UX

## Link read-only
- Abrir el archivo `docs/ux/exports/prototipo-HU-01-03-04-09.html`

## Storybook congelado
- Se congelaron en un único HTML los siguientes archivos:
- `docs/ux/storybook/src/HU-01-reserva.html`
- `docs/ux/storybook/src/HU-03-disponibilidad.html`
- `docs/ux/storybook/src/HU-04.html`
- `docs/ux/storybook/src/HU-09-cancelacion-reservas.html`

## Export congelado
- `docs/ux/exports/prototipo-HU-01-03-04-09.html`
- Export congelado que integra los flujos principales de HU-01, HU-03, HU-04 y HU-09 en una versión estática de referencia para evaluación y trazabilidad.

## Capturas congeladas
![Prototipo HU-01](docs/ux/exports/prototipo-HU-01.png)
![Prototipo HU-03](docs/ux/exports/prototipo-HU-03.png)
![Prototipo HU-04](docs/ux/exports/prototipo-HU-04.png)
![Prototipo HU-09](docs/ux/exports/prototipo-HU-09.png)

## Consistencia verificada

| Captura | Storybook | Feature | Evidencia visible | Coincidencia concreta |
|---|---|---|---|---|
| `docs/ux/exports/prototipo-HU-01.png` | `docs/ux/storybook/src/HU-01-reserva.html` | `src/test/resources/features/HU-01.feature` | Formulario de reserva con campos sala, fecha, horario y botón confirmar; muestra estado resultante (confirmada o pendiente) | HU-01.feature escenario "Reserva exitosa con confirmación automática": POST /reservas devuelve 201 con código RES-20260427-1000 y estado confirmada; escenario "validación manual" devuelve estado pendiente |
| `docs/ux/exports/prototipo-HU-03.png` | `docs/ux/storybook/src/HU-03-disponibilidad.html` | `src/test/resources/features/HU-03.feature` | Listado de turnos disponibles con sala, fecha y franjas horarias; oculta los turnos ocupados | HU-03.feature escenario "Consulta con horarios libres": GET /salas/Sala 2/disponibilidad?fecha=27/04/2026 devuelve 200 con turnos 09:00-10:00 y 11:00-12:00; el turno 10:00-11:00 (ocupado) no aparece |
| `docs/ux/exports/prototipo-HU-04.png` | `docs/ux/storybook/src/HU-04.html` | `src/test/resources/features/HU-04.feature` | Panel de gestión centralizada con listado de reservas, botón de cancelación y registro de nueva reserva con tipo de confirmación manual | HU-04.feature escenario "Registro de cancelación": DELETE /reservas/RES-20260427-1000 devuelve 200 con estado cancelada; escenario "Nueva reserva desde administración": POST /reservas devuelve 201 con tipoConfirmacion manual y estado pendiente |
| `docs/ux/exports/prototipo-HU-09.png` | `docs/ux/storybook/src/HU-09-cancelacion-reservas.html` | `src/test/resources/features/HU-09.feature` | Pantalla de cancelación con código de reserva, confirmación de la operación y mensaje de turno liberado | HU-09.feature escenario "Cancelación exitosa": DELETE /reservas/RES-20260427-1000 devuelve 200 con estado cancelada; la sala Sala 1 queda disponible para el horario 10:00 a 11:00 el día 27/04/2026 |