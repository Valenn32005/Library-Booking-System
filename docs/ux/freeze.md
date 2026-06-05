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

## Consistencia verificada

- HU-01 ↔ HU-01.feature ↔ flujo de reserva en `HU-01-reserva.html`
- HU-03 ↔ HU-03.feature ↔ flujo de consulta de disponibilidad en `HU-03-disponibilidad.html`
- HU-04 ↔ HU-04.feature ↔ flujo de gestión administrativa en `HU-04.html`
- HU-09 ↔ HU-09.feature ↔ flujo de cancelación de reservas en `HU-09-cancelacion-reservas.html`
- Features ↔ modelo de dominio (`Reserva`, `Turno`, `Estudiante`, `Sala`, `Biblioteca`)
- Modelo de dominio ↔ prototipo Storybook (flujos de reserva, consulta, gestión y cancelación)

## Capturas congeladas

![Prototipo HU-01](docs/ux/exports/prototipo-HU-01.png)
![Prototipo HU-03](docs/ux/exports/prototipo-HU-03.png)
![Prototipo HU-04](docs/ux/exports/prototipo-HU-04.png)
![Prototipo HU-09](docs/ux/exports/prototipo-HU-09.png)