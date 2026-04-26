# Entrega ejercicio 02

## Objetivo de la entrega

Consolidar historias de usuario, escenarios Gherkin, modelo de dominio y prototipos Storybook alineados con el recorte funcional del ejercicio 2.

## Artefactos trabajados

- `docs/requisitos/requisitos.md`
- `docs/descubrimiento/entrevista.md`
- `docs/descubrimiento/minuta.md`
- `docs/descubrimiento/historia-dominio.md`
- `docs/descubrimiento/historia-dominio.egn`
- `docs/descubrimiento/historia-dominio.png`
- `docs/descubrimiento/interesados.drawio`
- `docs/descubrimiento/interesados.png`
- `docs/descubrimiento/interesados.md`
- `docs/requisitos/historias-usuario.md`
- `docs/requisitos/modelo-dominio.md`
- `docs/requisitos/modelo-dominio.puml`
- `docs/requisitos/modelo-dominio.png`
- `src/test/resources/features/HU-01.feature`
- `src/test/resources/features/HU-03.feature`
- `src/test/resources/features/HU-04.feature`
- `docs/ux/prototipo.md`
- `docs/ux/freeze.md`
- `docs/ux/storybook/index.html`
- `docs/ux/storybook/story-template.html`
- `docs/ux/storybook/src/HU-01-reserva.html`
- `docs/ux/storybook/src/HU-03-disponibilidad.html`
- `docs/ux/storybook/src/HU-04-admin-reservas.html`
- `docs/ux/exports/prototipo-hu-01-03-04.html`

## Cambios principales

- Se corrigió la Historia de Dominio aplicando correctamente la notación de Domain Storytelling (secuenciación, roles, objetos y flujo principal).
- Se incorporaron números de secuencia en la HDD para mejorar la trazabilidad del flujo.
- Se reemplazaron representaciones genéricas por pictogramas de objetos de dominio más expresivos.
- Se eliminaron inconsistencias como objetos actuando como actores y reutilización de objetos en el flujo.
- Se reorganizó el modelo de interesados según Onion Model, separando correctamente Our System, Containing System y Wider Environment.
- Se eliminaron herramientas y elementos técnicos mal categorizados como interesados.
- Se alineó la Historia de Dominio con el Modelo de Dominio para mejorar consistencia conceptual.
- Se mejoró la minuta, reformulando compromisos como acuerdos operativos y próximos pasos concretos.
- Se reforzó la trazabilidad entre historias de usuario, escenarios Gherkin y modelo de dominio.
- Se definieron historias de usuario completas para el sistema de gestión de turnos.
- Se priorizaron HU-01, HU-03 y HU-04 como núcleo del sistema.
- Se modeló el dominio con entidades: Estudiante, Reserva, Turno, Sala y Biblioteca.
- Se implementaron escenarios Gherkin con datos concretos y trazables al dominio.
- Se construyó un prototipo en Storybook representando los flujos principales.
- Se generó un export congelado del prototipo como evidencia estática.

## Feedback incorporado

| Observación del ejercicio 1 | Artefacto de E2 | Qué cambió |
| --- | --- | --- |
| Objetos de trabajo poco claros en historia de dominio | `docs/descubrimiento/historia-dominio.md` | Se reemplazaron representaciones genéricas por objetos de dominio más concretos y consistentes con el sistema de turnos (ej: Estudiante, Turno, Reserva, Sala). |
| Mezcla de capas en Onion Model (sistema como interesado) | `docs/descubrimiento/interesados.md` | Se corrigió la clasificación de actores, separando correctamente Our System, Containing System y Wider Environment. |
| Interesados mal categorizados o herramientas como actores | `docs/descubrimiento/interesados.md` | Se removieron elementos técnicos o herramientas que no representan actores reales del dominio. |
| Problemas en sintaxis de Domain Storytelling | `docs/descubrimiento/historia-dominio.md` | Se corrigieron flujos respetando secuencia, evitando objetos como actores y asegurando interacción estudiante → sistema → turno/reserva. |
| Falta de estructura en eventos de la HDD | `docs/descubrimiento/historia-dominio.md` | Se incorporó secuenciación explícita de pasos del flujo y coherencia narrativa del proceso. |
| Minuta con compromisos mal redactados | `docs/descubrimiento/minuta.md` | Se reformularon compromisos como acuerdos operativos y próximos pasos, no como reglas o restricciones. |
| Falta de consistencia visual en objetos del dominio | `docs/descubrimiento/historia-dominio.md` | Se normalizó la representación de objetos del dominio para evitar abstracciones genéricas y mejorar trazabilidad con el sistema de turnos. |

## Pendientes

- Refinar posibles reglas de negocio sobre capacidad de salas
- Definir si la cancelación de reservas debe modelarse como historial o solo estado
- Profundizar validaciones de disponibilidad en escenarios alternativos
