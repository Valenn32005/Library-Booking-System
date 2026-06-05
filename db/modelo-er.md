# Modelo ER

## Alcance del modelo

Este modelo lógico respalda la API REST y el flujo de prueba del ejercicio 4. Cubre las entidades necesarias para consultar disponibilidad, crear reservas y cancelarlas. La persistencia actual es en memoria (ADR-002); este modelo describe el diseño relacional equivalente, preparado para reemplazarse por SQL sin cambios en capas superiores.

## Entidades y relaciones

| Elemento | Tipo | Evidencia visible | Observación |
| --- | --- | --- | --- |
| `Biblioteca` | Entidad | HU-03 | contexto organizador; contiene las salas |
| `Sala` | Entidad | HU-01, HU-03, HU-04 | recurso físico donde ocurren los turnos |
| `Turno` | Entidad | HU-01, HU-03, HU-04, HU-09 | unidad de disponibilidad con horario y estado |
| `Estudiante` | Entidad | HU-01, HU-09 | titular de una o más reservas |
| `Reserva` | Entidad asociativa | HU-01, HU-04, HU-09 | vincula un Estudiante con un Turno; conserva estado y fechas |

## Correspondencia DER

| Tabla | Columna | Clave | Origen en dominio | Correspondencia técnica | Justificación |
| --- | --- | --- | --- | --- | --- |
| `biblioteca` | `nombre` | `PK` | `Biblioteca` | `biblioteca.nombre` | identifica la biblioteca; es el único atributo del agregado |
| `sala` | `nombre` | `PK` | `Sala` | `sala.nombre` | identifica la sala dentro de la biblioteca |
| `sala` | `capacidad` | — | `Sala.capacidad` | `sala.capacidad` | atributo propio de la sala |
| `sala` | `biblioteca_nombre` | `FK` | `Biblioteca → Sala` | `biblioteca.nombre` | materializa la relación `contiene` (1 a 1..N) |
| `turno` | `id` | `PK` | `Turno` | `turno.id` | identifica el turno; generado como secuencia |
| `turno` | `sala_nombre` | `FK` | `Sala → Turno` | `sala.nombre` | materializa la relación `ofrece` (1 a 1..N) |
| `turno` | `fecha_hora_inicio` | — | `Turno.fechaHoraInicio` | `turno.fecha_hora_inicio` | define el inicio del bloque horario |
| `turno` | `fecha_hora_fin` | — | `Turno.fechaHoraFin` | `turno.fecha_hora_fin` | define el fin del bloque horario |
| `turno` | `tipo_confirmacion` | — | `Turno.tipoConfirmacion` | `turno.tipo_confirmacion` | determina si la reserva es automática o manual |
| `estudiante` | `legajo` | `PK` | `Estudiante` | `estudiante.legajo` | identifica al estudiante; corresponde al legajo universitario |
| `estudiante` | `nombre` | — | `Estudiante.nombre` | `estudiante.nombre` | nombre completo del titular de la reserva |
| `reserva` | `codigo` | `PK` | `Reserva` | `reserva.codigo` | identifica la reserva; generado como `RES-YYYYMMDD-HHmm` |
| `reserva` | `estudiante_legajo` | `FK` | `Estudiante → Reserva` | `estudiante.legajo` | materializa la relación `titular de` (1 a 0..N) |
| `reserva` | `turno_id` | `FK` | `Turno → Reserva` | `turno.id` | materializa la relación `asociado a` (1 a 0..1) |
| `reserva` | `estado` | — | `Reserva.estado` | `reserva.estado` | valores: `CONFIRMADA`, `PENDIENTE`, `CANCELADA` |
| `reserva` | `fecha_creacion` | — | `Reserva.fechaCreacion` | `reserva.fecha_creacion` | momento en que se creó la reserva |
| `reserva` | `fecha_cancelacion` | — | `Reserva.fechaCancelacion` | `reserva.fecha_cancelacion` | momento de cancelación; `NULL` si no fue cancelada |
| `reserva` | `tipo_confirmacion` | — | `Reserva.tipoConfirmacion` | `reserva.tipo_confirmacion` | valores: `AUTOMATICA`, `MANUAL` |

## Trazabilidad

| Elemento DER | Historia / feature | Evidencia |
| --- | --- | --- |
| `biblioteca` | `HU-03` | contexto organizador de salas |
| `sala` | `HU-01`, `HU-03`, `HU-04` | recurso consultado y reservado |
| `turno` | `HU-01`, `HU-03`, `HU-04`, `HU-09` | unidad de disponibilidad; su estado cambia al reservar y cancelar |
| `estudiante` | `HU-01`, `HU-09` | titular de reservas; identificado por legajo |
| `reserva` | `HU-01`, `HU-04`, `HU-09` | creación, confirmación y cancelación del vínculo estudiante-turno |

```mermaid
erDiagram
  BIBLIOTECA ||--o{ SALA : contiene
  SALA ||--o{ TURNO : ofrece
  ESTUDIANTE ||--o{ RESERVA : "titular de"
  TURNO ||--o| RESERVA : "asociado a"

  BIBLIOTECA {
    string nombre PK
  }
  SALA {
    string nombre PK
    int capacidad
    string biblioteca_nombre FK
  }
  TURNO {
    int id PK
    string sala_nombre FK
    datetime fecha_hora_inicio
    datetime fecha_hora_fin
    string tipo_confirmacion
  }
  ESTUDIANTE {
    string legajo PK
    string nombre
  }
  RESERVA {
    string codigo PK
    string estudiante_legajo FK
    int turno_id FK
    string estado
    string tipo_confirmacion
    datetime fecha_creacion
    datetime fecha_cancelacion
  }
```