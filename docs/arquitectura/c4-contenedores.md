# C4 - Contenedores

## Propósito

Explicar el recorte de contenedores del sistema de gestión de turnos a salas de la biblioteca: cliente consumidor, backend y persistencia conceptual.

## Contenedores

| Contenedor | Responsabilidad | Tecnología |
| --- | --- | --- |
| Cliente | Interfaz con la que el estudiante o personal interactúa para consultar disponibilidad, reservar y cancelar turnos | Web / Mobile |
| Backend | Expone la API REST, aplica las reglas de negocio (disponibilidad, estado de reserva, cancelación) y coordina los flujos de las historias priorizadas | Spring Boot (JDK 21) |
| Persistencia conceptual | Guarda el estado de salas, turnos y reservas; en la iteración actual se implementa en memoria, reemplazable por SQL sin cambios en capas superiores | En memoria / SQL |

## Diagrama

```mermaid
C4Container
    title Contenedores del sistema de gestión de turnos a salas

    Person(estudiante, "Estudiante", "Consulta disponibilidad, reserva y cancela turnos")
    Person(personal, "Personal de biblioteca", "Supervisa y valida reservas")

    System_Boundary(sb, "Sistema de gestión de turnos a salas") {
        Container(cliente, "Cliente", "Web / Mobile", "Interfaz que consume el backend para operaciones sobre salas y reservas")
        Container(backend, "Backend", "Spring Boot / JDK 21", "Expone la API REST y aplica reglas de negocio: disponibilidad, reserva y cancelación")
        ContainerDb(persistencia, "Persistencia conceptual", "En memoria / SQL", "Almacena el estado de Biblioteca, Sala, Turno, Reserva y Estudiante")
    }

    System_Ext(institucional, "Sistema institucional", "Autentica la identidad del usuario")

    Rel(estudiante, cliente, "usa", "HTTPS")
    Rel(personal, cliente, "usa", "HTTPS")
    Rel(cliente, backend, "consume", "HTTP/JSON")
    Rel(backend, persistencia, "lee y escribe", "in-process / JDBC")
    Rel(backend, institucional, "verifica identidad", "HTTP")
```

## Decisiones relevantes

- El backend concentra toda la lógica de aplicación; el cliente es un consumidor sin lógica de negocio propia.
- La persistencia se muestra como recorte conceptual alineado con ADR-002: la implementación en memoria está detrás de interfaces estables que no exponen el detalle al backend.
- El sistema institucional aparece como contenedor externo porque RN-05 y RF-07 lo declaran fuera del sistema bajo construcción.