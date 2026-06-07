# Entrega ejercicio 04

## Objetivo de la entrega

Cerrar una primera versión end-to-end del sistema de gestión de turnos a salas de la Biblioteca Central de Ingeniería, demostrando consistencia entre todos los artefactos desarrollados en los cuatro ejercicios: descubrimiento, requisitos, modelado, UX, BDD, arquitectura de capas y API REST.

El foco funcional cubre tres capacidades ejecutables y verificadas automáticamente:
- consulta de disponibilidad de salas (HU-03)
- creación de reservas (HU-01)
- cancelación de reservas (HU-09)

## Artefactos trabajados

- `src/test/resources/features/ejercicio-04-flujo-api.feature` — flujo end-to-end con 6 estudiantes, 4 confirmaciones y 2 cancelaciones
- `src/test/resources/features/HU-04.feature` — corregido: step de cancelación con código explícito y estado `pendiente` para turno manual
- `src/test/java/.../bdd/ReservaSteps.java` — corregido: `personalRegistraCancelacion` ejecuta el DELETE directamente sin condición previa; agregado `fechaCancelacion` en el dominio
- `src/main/java/.../domain/Reserva.java` — agregado campo `fechaCancelacion` con getter y asignación en `cancelar()`
- `src/main/java/.../controller/dto/ReservaResponse.java` — agregado campo `fechaCancelacion` como `String`
- `src/main/java/.../controller/ReservaController.java` — formatea y expone `fechaCancelacion` en la respuesta del `DELETE`
- `docs/arquitectura/api-rest.md` — documentación completa de endpoints con contratos reales, ejemplos HTTP/JSON y trazabilidad
- `db/modelo-er.md` — modelo ER con todas las entidades del dominio, sección `## Correspondencia DER` con cada PK y FK trazadas
- `docs/arquitectura/c4-contexto.md`, `c4-contenedores.md`, `c4-componentes.md` — diagramas C4 completos
- `docs/arquitectura/adr-001.md`, `adr-002.md` — decisiones de arquitectura documentadas

## Cambios principales

- **`fechaCancelacion`**: el dominio ahora registra el momento exacto de cancelación, alineando código y modelo de dominio conceptual.
- **HU-04 corregida**: el escenario de cancelación tenía un step sin el código de reserva; el step de creación esperaba `confirmada` cuando el turno es manual (debe ser `pendiente`).
- **Flujo end-to-end**: `ejercicio-04-flujo-api.feature` implementa el escenario completo pedido por el enunciado con datos concretos y steps ejecutables.
- **API REST documentada**: contratos reales con los nombres, rutas y códigos HTTP del sistema implementado.
- **Modelo ER completo**: cada PK y FK trazadas al dominio con justificación explícita.

## Flujo de prueba de API

Implementado en `ejercicio-04-flujo-api.feature` con tag `@verificacion-funcional`:

1. **Datos iniciales**: se cargan 6 turnos disponibles en `Sala 101` el 12/06/2026 entre 09:00 y 12:00 (bloques de 30 minutos).
2. **Consulta inicial**: `GET /salas/Sala%20101/disponibilidad?fecha=12/06/2026` → `200 OK`, 6 turnos disponibles.
3. **6 reservas**: `POST /reservas` para Ana Perez, Bruno Diaz, Carla Gomez, Diego Ruiz, Elena Torres y Facundo Silva → `201 Created` cada una, todas con estado `pendiente` (confirmación manual).
4. **4 confirmaciones**: `POST /reservas/{codigo}/confirmar` para las reservas de Ana Perez, Bruno Diaz, Carla Gomez y Diego Ruiz → `200 OK`, estado `confirmada`.
5. **2 cancelaciones**: `DELETE /reservas/RES-20260612-0900` y `DELETE /reservas/RES-20260612-0930` → `200 OK`, estado `cancelada`.
6. **Consulta final**: `GET /salas/Sala%20101/disponibilidad?fecha=12/06/2026` → `200 OK`, los 2 turnos cancelados vuelven a aparecer disponibles.

## Feedback incorporado

- **SpotBugs campo sin inicializar**: `HealthSteps.restTemplate` inicializado con `= null`.
- **Steps vacíos**: todos los steps de HU-01, HU-03, HU-04 y HU-09 tienen implementación ejecutable.
- **`fechaCancelacion` en modelo vs código**: el modelo-dominio.md declaraba el atributo pero la clase `Reserva` no lo tenía — ahora están alineados.
- **Trazabilidad HU-09**: ya estaba presente en `modelo-dominio.md`; se verificó consistencia con el resto de los artefactos.
- **HU-04 priorizada**: historia incluida en `historias-usuario.md` con feature y escenarios ejecutables.
- **Imports wildcard eliminados**: `ReservaSteps.java` usa imports explícitos; sin wildcard en `domain`, `cucumber.java.es` ni `springframework.http`.
- **Referencia interna mutable**: `Reserva.getTurno()` devuelve copia defensiva con `new Turno(turno)`.

## Pendientes

- Persistencia en memoria: reemplazable por SQL implementando las interfaces `Repository` con Spring Data JPA, sin cambios en `service` ni `controller` (ADR-002).
- Strings en DTOs (`fecha`, `horaInicio`, `horaFin`): podrían migrarse a `LocalDate`/`LocalTime` en una iteración futura con configuración de Jackson para serialización de tipos temporales.