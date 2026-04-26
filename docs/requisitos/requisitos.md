# Requisitos

## Objetivo y alcance

### Problema u oportunidad

- Los estudiantes necesitan reservar turnos en la biblioteca para utilizar salas o espacios de estudio, pero actualmente no existe un sistema centralizado que permita gestionar estas reservas de forma ordenada.

### Sistema a construir

- Un sistema que le permita a los estudiantes/usuarios solicitar turnos para el uso de salas de una biblioteca de forma rapida, segura y automatizada y a su vez que le permita al personal llevar dichos turnos de una forma organizada y poder gestionar en funcion a la disponibilidad.

### Alcance inicial

- Consulta de disponibilidad de fecha y hora.
- Notificacion al usuario por confirmacion de turno.
- Confirmacion de reservas de turno.
- Visualizacion de disponibilidad de turnos.
- Visualizacion de la reserva.
- Gestión de reservas por parte del personal.

### Fuera de alcance

- Turnos grupales
- Gestión de penalizaciones automáticas por inasistencia

### Supuestos relevantes

- La disponibilidad de turnos depende de capacidad de los horarios de cada sala.
- El sistema sera la unica fuente de reserva de turnos.
- El personal de la biblioteca es responsable de gestionar, validar y supervisar las reservas.
- Algunas reservas pueden requerir validación manual del personal.
- Se asume que la asignación de turnos se realiza por orden de reserva y disponibilidad, sin priorización por tipo de usuario.
- Se asume que no existe un límite automático de turnos por usuario o sala, aunque puede ser controlado manualmente por el personal.
- Se asume que la identidad del usuario ya fue validada por un sistema institucional externo.
- Se asume que algunas reservas requieren validación manual dependiendo del tipo de turno.
- Se asume que el sistema puede integrarse con un sistema institucional para autenticación de usuarios.

## Requisitos funcionales

Cada requisito funcional debe describir comportamiento observable del sistema, no una decisión de implementación.

| ID | Descripción | Justificación o valor | Evidencia o fuente |
| RF-01 | El sistema debe permitir al usuario solicitar un turno indicando fecha, horario y tipo de turno. | permite darle estructura al proceso de reserva | Entrevista P02 |
| RF-02 | el sistema debe mostrar la disponibildad antes de reservar | permite que el usuario conozca las posibilidades de reseva | Entrevista P01 |
| RF-03 | El sistema debe asignar un estado a cada reserva (pendiente, confirmada). | Permite seguimiento del estado del turno. | Entrevista P12 |
| RF-04 | El sistema debe evitar la reserva de turnos en horarios no disponibles. | Garantiza consistencia en la disponibilidad. | Entrevista P10 |
| RF-05 | El sistema debe permitir al personal confirmar o validar reservas. | permite mayor control de turnos | Entrevista P12 |
| RF-06 | El sistema debe permitir la cancelación de turnos bajo las condiciones definidas por la biblioteca. | Permite al usuario gestionar sus reservas y libera disponibilidad. |Entrevista P24 |
| RF-07 | El sistema debe integrarse con un sistema institucional para autenticar usuarios. | Evita la gestión local de identidades y asegura consistencia con el sistema institucional. |Entrevista P24 |
| RF-08 | El sistema debe determinar automáticamente si una reserva requiere validación manual según el tipo de turno. | Permite diferenciar flujos automáticos y manuales en la gestión de reservas. | Entrevista P23 |

## Requisitos no funcionales

| ID | Categoría | Descripción | Criterio de verificación | Evidencia o fuente |
| RNF-01 | usabilidad | El sistema debe ser facil de usar para el usuario | Usuarios pueden completar una reserva sin asistencia. | Entrevista P18. |
| RNF-02 | Confiabilidad | El usuario debe evitar tener inconsistencias | Usuarios deben poder usar el sistema y que no hayan fallas | Entrevista P01 |
| RNF-03 | Notificaciones | El sistema debe enviar notificaciones de forma confiable. | Usuarios reciben confirmación del turno. | Entrevista P20 |

## Reglas de negocio

| ID | Regla | Impacto en el sistema | Evidencia o fuente |
| RN-01 | Una reserva debe registrarse correctamente para ser considerada válida. | Asegura trazabilidad de turnos. | Entrevista P13 |
| RN-02 | La capacidad de las salas limita la cantidad de reservas. | Controla cantidad de usuarios por turno. | Entrevista P12 |
| RN-03 | La disponibilidad depende del tipo de turno y del recurso. | Afecta lógica de asignación de turnos. | Entrevista P12 |
| RN-04 | Los turnos se asignan por orden de reserva según disponibilidad. | Define lógica central del sistema | Entrevista P21 |
| RN-05 | Algunas reservas requieren validación manual según el tipo de turno. | Introduce flujo alternativo | Entrevista P23 |
| RN-06 | La identidad del usuario se valida a través de un sistema institucional externo. | Evita gestión de identidad propia | Entrevista P23 |
| RN-07 | El usuario puede cancelar un turno dentro de ciertas condiciones definidas por la biblioteca. | Impacta gestión de reservas | Entrevista P24 |
| RN-08 | Las políticas de cancelación y penalización son definidas por la coordinación de la biblioteca. | Define responsabilidad | Entrevista P24 |

## Trazabilidad a entrevista

| ID requisito | Evidencia en entrevista o minuta | Interesado o historia relacionada | Observaciones |
| RF-01 | Entrevista P02 | usuario | el usuario hace la reserva ingresando datos del turno |
| RF-02 | Entrevista P05 | personal | Problema: realizan tareas de forma manual |
| RF-03 | Entrevista P01 | personal | Problema: registros dispersos |

## Dudas abiertas

| ID | Duda | Impacto | Próxima acción |
| D-01 | ¿Existe límite de turnos por estudiante? | Puede afectar reglas de negocio | Consultar en próxima entrevista |
| D-02 | ¿El estudiante puede cancelar turnos? | Impacta funcionalidad futura | Consultar en próxima entrevista |
| D-03 | ¿El estudiante puede ser sancionado por faltar a turnos? | Impacta en el manejo de reservas futuras | Consultar en próxima entrevista |
