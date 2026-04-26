# Freeze UX

## Link read-only

- Abrir el archivo `docs/ux/exports/prototipo-hu-01-03-04.html`

## Storybook congelado

- se congelo en un mismo HTML los siguientes archivos:
    - `docs/ux/storybook/src/HU-01-reserva.html`
    - `docs/ux/storybook/src/HU-03-disponibilidad.html`
    - `docs/ux/storybook/src/HU-04-admin-reservas.html`

## Export congelado

- `docs/ux/exports/prototipo-hu-01-03-04.html`
- Export congelado que integra los flujos principales de HU-01, HU-03 y HU-04 en una versión estática de referencia.

## Consistencia verificada

- HU-01 ↔ HU-01.feature ↔ flujo de reserva en HU-01-reserva.html
- HU-03 ↔ HU-03.feature ↔ flujo de consulta en HU-03-disponibilidad.html
- HU-04 ↔ HU-04.feature ↔ flujo de administración en HU-04-admin-reservas.html
- Features ↔ modelo de dominio (`Reserva`, `Turno`, `Estudiante`, `Sala`, `Biblioteca`)
- Modelo de dominio ↔ prototipo Storybook (flujos de reserva, consulta y administración)