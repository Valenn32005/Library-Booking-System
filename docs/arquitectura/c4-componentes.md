# C4 - Componentes

## Propósito

Describir la separación lógica por capas del backend del sistema de gestión de turnos a salas, mostrando el recorrido real de cada solicitud desde el controller hasta la persistencia.

## Componentes principales

| Componente | Responsabilidad | Interacciones |
| --- | --- | --- |
| ReservaController | Recibe y responde requests REST sobre reservas (crear, cancelar) | ReservaService |
| SalaController | Recibe y responde requests REST sobre disponibilidad de salas | SalaService |
| ReservaService | Orquesta los casos de uso de reserva y cancelación; aplica RN-04 y RN-06 | Domain (Reserva, Turno), ReservaRepository, TurnoRepository |
| SalaService | Orquesta la consulta de disponibilidad; aplica RN-03 | Domain (Sala, Turno), SalaRepository, TurnoRepository |
| Domain (Reserva / Turno / Sala) | Encapsula las reglas de negocio: estados válidos, transiciones permitidas, control de capacidad | Usado por los servicios |
| ReservaRepository | Persiste y recupera entidades Reserva | ReservaService |
| SalaRepository | Persiste y recupera entidades Sala y Turno | SalaService |

## Diagrama

```mermaid
C4Component
    title Componentes del backend de gestión de turnos a salas

    Container_Boundary(backend, "Backend - Spring Boot") {
        Component(reservaCtrl, "ReservaController", "Spring MVC", "Expone POST /reservas y DELETE /reservas/{id}; traduce request/response HTTP")
        Component(salaCtrl, "SalaController", "Spring MVC", "Expone GET /salas/{id}/disponibilidad; traduce request/response HTTP")

        Component(reservaSvc, "ReservaService", "Java", "Orquesta creación y cancelación de reservas; aplica orden de reserva y estados")
        Component(salaSvc, "SalaService", "Java", "Orquesta consulta de disponibilidad; filtra turnos según capacidad y estado")

        Component(domain, "Domain", "Java", "Encapsula reglas: estados de Reserva (pendiente/confirmada/cancelada), disponibilidad de Turno, capacidad de Sala")

        Component(reservaRepo, "ReservaRepository", "Spring Data / in-memory", "Persiste y recupera Reserva por código y estado")
        Component(turnoRepo, "TurnoRepository", "Spring Data / in-memory", "Persiste y recupera Turno por sala y fecha")
        Component(salaRepo, "SalaRepository", "Spring Data / in-memory", "Persiste y recupera Sala por nombre")
    }

    Rel(reservaCtrl, reservaSvc, "invoca")
    Rel(salaCtrl, salaSvc, "invoca")
    Rel(reservaSvc, domain, "aplica reglas de")
    Rel(salaSvc, domain, "aplica reglas de")
    Rel(reservaSvc, reservaRepo, "usa")
    Rel(reservaSvc, turnoRepo, "usa")
    Rel(salaSvc, salaRepo, "usa")
    Rel(salaSvc, turnoRepo, "usa")
```

## Riesgos o límites del diseño

- No se baja a clases concretas ni al wiring de framework; el diagrama muestra responsabilidades, no implementación.
- La capa `domain` permanece conceptual: agrupa las entidades `Reserva`, `Turno` y `Sala` con sus invariantes, sin ser una copia del código.
- Los step definitions de Cucumber entran por `Controller` vía `MockMvc`; no llaman directamente a `Repository` ni a métodos internos de `Service`.
- Si la lógica de dominio crece (penalizaciones, límites por usuario), se extiende `domain` sin tocar `controller` ni `repository`.