# Modelo de dominio conceptual

## Archivo fuente y export visual

- archivo editable: `docs/requisitos/modelo-dominio.puml`
- export visual obligatoria: `docs/requisitos/modelo-dominio.png`
- documento de contexto y trazabilidad: `docs/requisitos/modelo-dominio.md`
- no usar Mermaid inline, drawio ni una imagen suelta como base principal de este artefacto

## Alcance del modelo

- Este modelo representa el dominio del sistema de gestión de turnos de la Biblioteca Central de Ingeniería.
- El recorte incluye:
    - reserva de turnos por estudiantes
    - consulta de disponibilidad de turnos
    - gestión administrativa de reservas (creación y cancelación)
- Quedan fuera:
    - autenticación de usuarios
    - interfaces de usuario
    - notificaciones internas (solo mencionadas como comportamiento en HU, no como entidad)
    - infraestructura técnica o persistencia

## Inputs usados

Listar y citar explícitamente, como mínimo:

- `docs/requisitos/requisitos.md`
- `docs/requisitos/historias-usuario.md`
- `src/test/resources/features/HU-01.feature`
- `src/test/resources/features/HU-03.feature`
- `src/test/resources/features/HU-04.feature`
- `src/test/resources/features/HU-09.feature`
- `docs/descubrimiento/historia-dominio.md` 
- `docs/descubrimiento/entrevista.md` 

## Historias priorizadas de referencia

| Historia | Recorte que aporta al modelo | Escenarios o evidencia usada |
| --- | --- | --- |
| `HU-01` | creación de reservas de turnos | `src/test/resources/features/HU-01.feature`, entrevista, P01, P02, P04 |
| `HU-03` | consulta de disponibilidad de turnos | `src/test/resources/features/HU-03.feature`, entrevista, P05, P11 |
| `HU-04` | gestión administrativa de reservas | `src/test/resources/features/HU-04.feature`, entrevista |
| `HU-09` | cancelación de reservas | `src/test/resources/features/HU-09.feature`, entrevista |

## Entidades conceptuales

| Entidad conceptual | Evidencia visible | Justificación breve |
| --- | --- | --- |
| `Estudiante` | `HU-01`, `HU-03`| entidad persistente que representa al titular de reservas en el sistema |
| `Reserva` | `HU-01`, `HU-09`, `HU-04` | representa la asignación de un turno a un estudiante |
| `Turno`   | `HU-01`, `HU-03`, `HU-04` | unidad de disponibilidad en la biblioteca |
| `Sala` | `HU-01`, `HU-03` | recurso físico donde ocurren los turnos |
| `Biblioteca` | `HU-03` | contexto organizador del sistema |

## Relaciones persistidas

| Relación | Multiplicidad | Evidencia visible |
| --- | --- | --- |
| `Biblioteca` - `Sala` | `1` a `1..N` | `HU-03` |
| `Sala` - `Turno` | `1` a `1..N` | `HU-03` |
| `Estudiante` - `Reserva` | `1` a `0..N` | `HU-01` |
| `Turno` - `Reserva` | `1` a `0..1` | `HU-01` |

## Atributos

| Entidad | Atributos simples | Evidencia visible |
| --- | --- | --- |
| `Estudiante` | `legajo`,`nombre`| HU-01 |
| `Biblioteca` | `nombre`| HU-03 |
| `Sala` | `nombre`, `capacidad` | HU-03 |
| `Turno` | `fechaHoraInicio`, `fechaHoraFin`, `tipo`, `/estado` | HU-01, HU-03, HU-04 |
| `Reserva` | `codigo`, `estado`, `fechaCreacion`, `fechaCancelacion`, `tipoConfirmacion (automatica o manual)` | HU-01, HU-09, HU-04 |

## Diagrama

![Modelo de dominio](modelo-dominio.png)

## Trazabilidad

| Elemento del modelo | Historias / features | Evidencia adicional |
| --- | --- | --- |
| `Estudiante` | `HU-01`, `HU-03` | titular de reservas y consultas |
| `Reserva` | `HU-01`, `HU-09`, `HU-04` | creación, cancelación y confirmación de turnos |
| `Turno`   | `HU-01`, `HU-03`, `HU-09`, `HU-04` | disponibilidad, asignación y liberación por cancelación |
| `Sala` | `HU-03` | consulta de disponibilidad |
| `Biblioteca` | `HU-03` | contexto organizador del sistema |

## Fuera de alcance y exclusiones

- no modelar actores humanos como clases del dominio; por ejemplo, no usar `Usuario`, `Alumno` ni `Docente` como entidades del dominio
- no usar verbos de proceso como nombre de una asociación; si la relación lleva nombre, debe describir un vínculo persistido
- no modelar endpoints, controllers, services, repositories, DTOs ni decisiones de arquitectura
- no modelar pantallas, widgets, botones ni navegación de UI
- no convertir esto en modelo ER, schema SQL ni diagrama de código
- no inventar clases o asociaciones sin evidencia visible en los inputs anteriores
- se permite modelar entidades como Estudiante cuando el sistema necesita persistir información asociada a ellas

## Dudas abiertas

- 

## Decisión de modelado: Estudiante como entidad

Se modela la entidad `Estudiante` debido a que el sistema necesita persistir información asociada a los usuarios que realizan reservas.

En particular:
- El sistema debe registrar qué estudiante realiza cada reserva.
- El estudiante es el titular de uno o más turnos.
- Se requiere un identificador único (ej: legajo).

Siguiendo el criterio:
“¿el sistema necesita recordar información sobre este actor?”
la respuesta es afirmativa, por lo que corresponde modelarlo como entidad del dominio.

## Decisión de modelado: /estado en Turno como atributo derivado

El atributo `/estado` de `Turno` es derivado porque su valor es deducible de la relación con `Reserva`: si no existe una instancia de `Reserva` vinculada, o si la reserva vinculada tiene `estado = CANCELADA`, el turno está disponible. Se modela con el prefijo `/` siguiendo la notación de Larman para atributos derivados.

## Decisión de modelado: tipo en Turno

El atributo `tipo` en `Turno` representa la naturaleza del turno ofrecido
por la sala (confirmación automática o manual), recuperado del modelo del
ejercicio 2. En la implementación este concepto se materializa como
`tipoConfirmacion` en `Reserva`, ya que es al momento de crear la reserva
cuando se determina el tipo de confirmación aplicable al turno.
El modelo conceptual lo ubica en `Turno` porque es una característica
de la disponibilidad ofrecida, no de la reserva en sí.

## Subset permitido de PlantUML

Usar `docs/requisitos/modelo-dominio.puml` con un diagrama de clases conceptual al estilo Larman. El subset permitido para este artefacto es:

- `class`
- atributos simples
- asociaciones con multiplicidad; si hace falta una etiqueta, debe nombrar el vínculo persistido y no una acción
- generalización solo si realmente aclara el dominio
- clase asociativa cuando la relación necesita atributos propios

Queda prohibido:

- métodos u operaciones
- visibilidades (`+`, `-`, `#`, `~`)
- `!include`
- `skinparam`
- interfaces, packages o estereotipos técnicos
- vocabulario de implementación como `Controller`, `Service`, `Repository`, `DTO`, `API`, `endpoint`, `tabla`, `screen` o `UI`