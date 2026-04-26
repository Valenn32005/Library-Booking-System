# Interesados

## Sistema analizado

- Sistema de reservas de turnos de la biblioteca universitaria.

## Criterio de capas

- `Our System`: Sistema de reservas de turnos de la biblioteca universitaria.
- `Containing System`: Actores que interactúan directamente con el sistema (estudiantes y personal de biblioteca).
- `Wider Environment`: Actores y entidades externas que influyen o se ven afectados indirectamente por el sistema.


## Resumen del modelo

- Se identificaron los principales interesados involucrados en la reserva de turnos: estudiantes, personal de biblioteca y coordinación del servicio, así como sistemas externos que podrían integrarse. Cada interesado tiene distintos objetivos, necesidades y grado de interacción con el sistema.

## Registro de interesados

![Diagrama de interesados](./interesados.png)

| ID | Interesado | Capa | Relación con el sistema | Justificación | Estado |
| --- | --- | --- | --- | --- | --- |
| I-01 | Estudiantes | Our System | Reservan turnos y reciben notificaciones | Interactúan directamente con el sistema | explícito |
| I-02 | Personal de biblioteca | Our System | Gestiona turnos y confirma reservas | Opera el sistema y administra disponibilidad | explícito |
| I-03 | Coordinación | Our System | Supervisa la operación del servicio | Define lineamientos y necesidades del sistema | explícito |
| I-04 | Comunidad universitaria | Wider Environment | Indirectamente afectada | Depende de la disponibilidad de recursos | inferido |
| I-05 | Administración de la universidad | Wider Environment | Define políticas institucionales generales | Puede influir en reglas como prioridades, penalizaciones o uso de recursos | inferido |

## Cobertura faltante

- No se identificaron posibles turnos prioritarios para ciertos tipos de usuarios.
- No se confirmó si existen políticas formales de cancelación o penalización por inasistencia y quién las define.
- No se identificaron sistemas adicionales de la universidad que puedan integrarse.
- No se confirmo si se valida la identidad de quien pide el turno.

## Próximas acciones

- Consultar con el personal de biblioteca si existen turnos prioritarios para ciertos tipos de usuarios.
- Verificar si hay políticas formales de cancelación o penalización por inasistencia y quién es responsable de definirlas.
- Investigar posibles sistemas de la universidad que deban integrarse con el sistema de turnos.
- Definir si se requiere validación de identidad del usuario al momento de solicitar o confirmar un turno.

## Criterios de control

- no duplicar interesados;
- justificar por qué cada interesado queda en esa capa;
- marcar como `explícito`, `inferido` o `dudoso` según la evidencia disponible.
