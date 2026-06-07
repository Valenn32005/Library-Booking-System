# C4 - Contexto

## Propósito

Explicar el contexto del sistema de gestión de turnos a salas de la biblioteca con actores, sistema bajo estudio y relaciones relevantes.

## Sistema analizado

El sistema bajo estudio es el backend que administra disponibilidades, reservas y cancelaciones de salas. Cubre las capacidades priorizadas: consulta de disponibilidad (@disponibilidad-salas), creación de reservas (HU-01), cancelación de reservas (@cancelacion-reserva) y gestión centralizada de reservas (HU-04).

## Actores y sistemas externos

| Elemento | Tipo | Interacción |
| --- | --- | --- |
| Estudiante | Actor | Consulta disponibilidad, reserva y cancela turnos de sala. |
| Personal de biblioteca | Actor | Supervisa salas, valida o rechaza reservas en flujos manuales. |
| Sistema institucional | Sistema externo | Autentica la identidad del estudiante antes de operar sobre el sistema. |

## Diagrama

```mermaid
C4Context
    title Contexto del sistema de gestión de turnos a salas

    Person(estudiante, "Estudiante", "Consulta disponibilidad, reserva y cancela turnos de sala")
    Person(personal, "Personal de biblioteca", "Supervisa salas y valida reservas en flujos manuales")

    System_Boundary(sb, "Sistema de gestión de turnos a salas") {
        System(sistema, "Sistema de gestión de turnos a salas", "Backend REST que administra disponibilidades, reservas y cancelaciones de salas")
    }

    System_Ext(institucional, "Sistema institucional", "Autentica la identidad del estudiante (RN-05)")

    Rel(estudiante, sistema, "consulta disponibilidad, reserva y cancela turnos", "HTTP/JSON")
    Rel(personal, sistema, "supervisa y valida reservas", "HTTP/JSON")
    Rel(sistema, institucional, "verifica identidad del usuario", "HTTP")
```

## Notas

- La autenticación delegada al sistema institucional corresponde a RN-05 y RF-07 del documento de requisitos.
- El personal de biblioteca actúa sobre el mismo sistema que el estudiante, con permisos diferenciados para validación manual (RF-05).
- Los servicios de notificación (RNF-03) quedan fuera de este recorte pero se vinculan como sistema externo cuando se incorporen.