# Interesados

Archivos companion esperados:

- `docs/descubrimiento/interesados.drawio` o `docs/descubrimiento/interesados.puml`
- `docs/descubrimiento/interesados.svg` o `docs/descubrimiento/interesados.png`

## Sistema analizado

- Sistema de reservas de turnos de la biblioteca universitaria.

## Criterio de capas

- `Our System`: Sistema bibliotecario que gestiona reservas, cancelaciones y notificaciones. 
- `Containing System`: Sistemas existentes de la biblioteca o la universidad que interactúan indirectamente (registro de usuarios, control de acceso, sistemas de notificación). 
- `Wider Environment`: Comunidad universitaria, estudiantes, personal docente y administrativo que dependen de los turnos de la biblioteca para sus actividades.


## Resumen del modelo

- Se identificaron los principales interesados involucrados en la reserva de turnos: estudiantes, personal de biblioteca y coordinación del servicio, así como sistemas externos que podrían integrarse. Cada interesado tiene distintos objetivos, necesidades y grado de interacción con el sistema.

## Registro de interesados

![Diagrama de interesados](./interesados.png)

| ID | Interesado | Capa | Relación con el sistema| Justificación| Estado|
| I-01 | Estudiantes / Usuarios          | Our System       | Reservan turnos, reciben notificaciones | Principal beneficiario del sistema; interactúa directamente con reservas.   | explícito |
| I-02 | Personal de biblioteca          | Our System       | Gestiona turnos, confirma reservas       | Actor central en el proceso; maneja disponibilidad y cambios manuales.       | explícito |
| I-03 | Coordinación / Responsable       | Our System       | Supervisa operación y estadísticas       | Necesita control sobre funcionamiento y reportes de uso de turnos.           | explícito |
| I-04 | Sistema de notificaciones       | Containing System| Envía confirmaciones y recordatorios    | Sistema externo que apoya al Our System en la comunicación con usuarios.    | inferido  |
| I-05 | Sistema de registro de usuarios | Containing System| Proporciona identidad y datos del usuario | Necesario para validar y autenticar reservas.                                | inferido  |
| I-06 | Comunidad universitaria         | Wider Environment| Indirectamente afectada                  | Usuarios no registrados que dependen de disponibilidad de recursos.          | inferido  |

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
