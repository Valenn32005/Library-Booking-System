# Entrega ejercicio 03

## Objetivo de la entrega

- Implementar la primera versión ejecutable del backend del sistema de gestión de turnos
  a salas de biblioteca, cubriendo las tres historias priorizadas (HU-01, HU-03, HU-09)
  con Spring Boot, arquitectura en capas clásica, API REST JSON y BDD ejecutable con
  Cucumber JVM.

## Artefactos trabajados

- `src/main/java/` — controllers, services, repositories y domain con las reglas de negocio
- `src/test/java/` — step definitions (`ReservaSteps`, `SalaSteps`) y configuración de Cucumber
- `src/test/resources/features/HU-01.feature`, `HU-03.feature`, `HU-09.feature`
- `docs/requisitos/requisitos.md`, `historias-usuario.md`, `modelo-dominio.md`, `modelo-dominio.puml`
- `docs/arquitectura/adr-001.md`, `adr-002.md`
- `docs/arquitectura/c4-contexto.md`, `c4-contenedores.md`, `c4-componentes.md`
- `docs/ux/storybook/`
- `docs/ux/exports/`

## Cambios principales

- Se implementó el backend completo con capas `controller → service → domain + repository`;
  la persistencia es en memoria detrás de interfaces estables (ver ADR-002).
- Se agregaron los step definitions para HU-01, HU-03 y HU-09; todos los escenarios
  ejecutan sin pasos pendientes con `./gradlew check`.
- Se incorporaron los tags canónicos `@disponibilidad-salas` (HU-03) y
  `@cancelacion-reserva` (HU-09) requeridos por el enunciado.
- Se documentó la arquitectura con diagramas C4 (contexto, contenedores y componentes)
  alineados con el código real; ningún diagrama muestra atajos que saltean capas.
- Se reemplazó HU-04 por HU-09 como tercera historia priorizada, alineando el backlog,
  las features y el feedback incorporado con el alcance real de la iteración.
- `Biblioteca` se mantiene en el modelo de dominio porque es parte del vocabulario del problema y organiza conceptualmente las salas; no se implementa como clase Java porque el sistema gestiona una única biblioteca fija, por lo que no hay datos que persistir ni comportamiento que modelar en esta iteración.

## Feedback incorporado

| Observación del ejercicio 2 | Artefacto de E3 | Qué cambió |
| --- | --- | --- |
| Contradicción de alcance respecto a turnos grupales | `docs/requisitos/requisitos.md` | Se eliminó toda referencia a turnos grupales y se aclaró que la validación manual aplica únicamente a turnos válidos (ej. sala completa), manteniendo los turnos grupales fuera de alcance. |
| Historias con redacción orientada al "cómo" y no al valor | `docs/requisitos/historias-usuario.md` | Se reescribieron las cláusulas "Para…" de las HU priorizadas enfocándolas en el impacto y valor de negocio, evitando justificar mecanismos técnicos. |
| Escenario inválido por uso de turno grupal | `src/test/resources/features/HU-01.feature` | Se reemplazó el escenario de validación manual sobre turno grupal por un caso válido de supervisión manual alineado a los requisitos. |
| Uso del sistema como actor explícito en escenarios | `HU-01.feature`, `HU-03.feature`, `HU-09.feature` | Se reformularon los pasos a expresiones impersonales orientadas al comportamiento del negocio, evitando describir al sistema o a la UI como actor. |
| Acoplamiento de features a la interfaz ("el sistema muestra") | `src/test/resources/features/HU-03.feature` | Los resultados se expresaron como datos y estados esperados mediante tablas, eliminando referencias a presentación visual. |
| Validación de datos volátiles en escenarios BDD | `src/test/resources/features/HU-09.feature` | Se reemplazó HU-04 por HU-09 (cancelación de reservas); los estados esperados se verifican por código de reserva y estado, sin campos dinámicos generados automáticamente. |
| Falta de coherencia explícita entre HU, Feature y Storybook | `docs/ux/storybook/`, `docs/ux/exports/` | Se alinearon las stories HTML con las HU priorizadas (HU-01, HU-03, HU-09) y se actualizó el export congelado reemplazando HU-04 por HU-09. |
| Modelo de dominio sin nombres en las asociaciones | `docs/requisitos/modelo-dominio.puml`, `.png` | Se agregaron nombres semánticos a todas las asociaciones (Contiene, Ofrece, Realiza, Asignado-a) para mejorar la lectura conceptual del dominio. |

## Pendientes

- Persistencia en base de datos real.
- Refinamiento UX sobre prototipos existentes.