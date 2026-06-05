# API REST

## Objetivo y alcance

Esta API REST da soporte a las historias priorizadas del sistema de gestión de turnos a salas de la Biblioteca Central de Ingeniería: consulta de disponibilidad (HU-03), creación de reservas (HU-01), cancelación de reservas (HU-09) y gestión centralizada de reservas (HU-04).

## Qué significa REST acá

Cada endpoint representa un recurso del dominio. Los verbos HTTP describen la operación:

- `GET` consulta estado sin modificarlo — usado para disponibilidad de salas.
- `POST` crea un nuevo recurso — usado para crear una reserva.
- `DELETE` elimina o cancela un recurso existente — usado para cancelar una reserva.

La información viaja así:
- **URL**: identifica el recurso (`/salas/{nombre}`, `/reservas/{codigo}`).
- **Query params**: filtros opcionales como `?fecha=27/04/2026`.
- **Body JSON**: datos de creación en el `POST`.
- **Response JSON**: el estado resultante del recurso con el código HTTP correspondiente.

## Recursos y endpoints

| Recurso | Método | Ruta | Uso | Historia |
| --- | --- | --- | --- | --- |
| Disponibilidad de sala | `GET` | `/salas/{nombre}/disponibilidad?fecha=dd/MM/yyyy` | Consulta turnos disponibles de una sala en una fecha | HU-03 |
| Reserva | `POST` | `/reservas` | Crea una nueva reserva para un estudiante | HU-01, HU-04 |
| Cancelación de reserva | `DELETE` | `/reservas/{codigo}` | Cancela una reserva existente | HU-09, HU-04 |
| Health | `GET` | `/api/health` | Verifica que el backend está activo | — |
| Confirmación de reserva | `POST` | `/reservas/{codigo}/confirmar` | Confirma una reserva pendiente que requería validación manual | HU-04 |

## Contratos de request y respuesta

### Disponibilidad de sala

```http
GET /salas/Sala%20101/disponibilidad?fecha=12/06/2026
Accept: application/json
```

Respuesta `200 OK` con turnos disponibles:

```json
[
  { "horaInicio": "09:00", "horaFin": "10:00" },
  { "horaInicio": "10:00", "horaFin": "11:00" },
  { "horaInicio": "11:00", "horaFin": "12:00" }
]
```

Respuesta `200 OK` sin turnos disponibles:

```json
[]
```

Respuesta `400 Bad Request` si la fecha tiene formato inválido:

```json
"Fecha inválida: 32/04/2026"
```

### Creación de reserva

```http
POST /reservas
Content-Type: application/json

{
  "nombreEstudiante": "Ana Perez",
  "legajo": "12345",
  "salaNombre": "Sala 101",
  "fecha": "12/06/2026",
  "horaInicio": "09:00",
  "horaFin": "10:00"
}
```

Respuesta `201 Created` cuando la reserva se crea:

```json
{
  "codigo": "RES-20260612-0900",
  "estado": "confirmada",
  "tipoConfirmacion": "automatica",
  "nombreEstudiante": "Ana Perez",
  "fechaCancelacion": null
}
```

Si el turno requiere validación manual, el estado inicial es `pendiente`:

```json
{
  "codigo": "RES-20260612-1200",
  "estado": "pendiente",
  "tipoConfirmacion": "manual",
  "nombreEstudiante": "Bruno Diaz",
  "fechaCancelacion": null
}
```

Respuesta `409 Conflict` si el turno ya está ocupado:

```json
"El turno no está disponible"
```

Respuesta `400 Bad Request` si no se encuentra el turno:

```json
"Turno no encontrado"
```

### Cancelación de reserva

```http
DELETE /reservas/RES-20260612-0900
```

Respuesta `200 OK`:

```json
{
  "codigo": "RES-20260612-0900",
  "estado": "cancelada",
  "tipoConfirmacion": "automatica",
  "nombreEstudiante": "Ana Perez",
  "fechaCancelacion": "12/06/2026 10:35"
}
```

Respuesta `404 Not Found` si la reserva no existe:

```json
"Reserva no encontrada: RES-999"
```

Respuesta `409 Conflict` si la reserva ya estaba cancelada:

```json
"La reserva ya está cancelada"
```

### Confirmación de reserva

```http
POST /reservas/RES-20260612-0900/confirmar
```

Respuesta `200 OK`:

```json
{
  "codigo": "RES-20260612-0900",
  "estado": "confirmada",
  "tipoConfirmacion": "manual",
  "nombreEstudiante": "Ana Perez",
  "fechaCancelacion": null
}
```

Respuesta `404 Not Found` si la reserva no existe.

Respuesta `409 Conflict` si la reserva no está en estado pendiente.

## Errores y estados HTTP

| Código | Situación |
| --- | --- |
| `200 OK` | Consulta exitosa o cancelación aplicada |
| `201 Created` | Reserva creada correctamente |
| `400 Bad Request` | Fecha con formato inválido o turno no encontrado |
| `404 Not Found` | Reserva inexistente al intentar cancelar |
| `409 Conflict` | Turno ocupado al reservar, o reserva ya cancelada |

## Flujo de prueba de API

El flujo concreto implementado en `ejercicio-04-flujo-api.feature`:

1. **Datos iniciales**: se cargan 6 turnos disponibles en `Sala 101` el 12/06/2026 en bloques de 30 minutos (09:00-09:30, 09:30-10:00, 10:00-10:30, 10:30-11:00, 11:00-11:30, 11:30-12:00).
2. **Consulta inicial** `GET /salas/Sala%20101/disponibilidad?fecha=12/06/2026` → `200 OK`, 6 turnos disponibles.
3. **6 reservas** `POST /reservas` para Ana Perez, Bruno Diaz, Carla Gomez, Diego Ruiz, Elena Torres y Facundo Silva → `201 Created` cada una.
4. **4 confirmaciones**: `POST /reservas/{codigo}/confirmar` para las reservas de Ana Perez, Bruno Diaz, Carla Gomez y Diego Ruiz → `200 OK`, estado `confirmada`.
5. **2 cancelaciones** `DELETE /reservas/{codigo}` para las reservas de Ana Perez y Bruno Diaz → `200 OK`, estado `cancelada`.
6. **Consulta final** `GET /salas/Sala%20101/disponibilidad?fecha=12/06/2026` → `200 OK`, los turnos cancelados vuelven a aparecer como disponibles.

## Trazabilidad

| HU | Endpoint | Escenario | Evidencia |
| --- | --- | --- | --- |
| HU-03 | `GET /salas/{nombre}/disponibilidad` | Consulta inicial y consulta posterior | `HU-03.feature`, `ejercicio-04-flujo-api.feature` |
| HU-01 | `POST /reservas` | Alta de reservas con datos concretos | `HU-01.feature`, `ejercicio-04-flujo-api.feature` |
| HU-09 | `DELETE /reservas/{codigo}` | Cancelación de reservas confirmadas | `HU-09.feature`, `ejercicio-04-flujo-api.feature` |
| HU-04 | `POST /reservas`, `DELETE /reservas/{codigo}` | Gestión centralizada por personal | `HU-04.feature` |

## Cómo se conecta Storybook con esta API

El Storybook del template ya viene integrado con el backend en `http://localhost:8080/docs/ux/storybook/index.html`. Cada story lee un archivo JSON de configuración que apunta a un endpoint real.

| Archivo | Qué hace | Qué configurar |
| --- | --- | --- |
| `storybook-demo.config.json` | Declara el endpoint y los textos visibles | `apiUrl`, `title`, `subtitle` |
| `storybook-demo.js` | Lee la config y hace el `fetch` | No se modifica |
| `HU-XX-....html` | Muestra la story concreta | Contenido visible del escenario |

Ejemplo de configuración para disponibilidad:

```json
{
  "title": "Disponibilidad de salas",
  "subtitle": "Consulta turnos disponibles para una sala y fecha",
  "apiUrl": "/salas/Sala%20101/disponibilidad?fecha=12/06/2026",
  "requestLabel": "GET /salas/Sala 101/disponibilidad",
  "successHint": "La API devolvió los turnos disponibles.",
  "failureHint": "Verificá que el backend esté levantado y la sala exista."
}
```