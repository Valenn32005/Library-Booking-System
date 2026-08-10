# Biblioteca Turnos

**Trabajo Práctico Individual — Ingeniería de Software I (FIUBA)**
**1er Cuatrimestre 2026**

Sistema de gestión de turnos para salas de una biblioteca, desarrollado como parte del Trabajo Práctico Individual de la materia **Ingeniería de Software I** de la Facultad de Ingeniería de la Universidad de Buenos Aires (FIUBA).

El proyecto se desarrolla de manera incremental a lo largo de la cursada, incorporando progresivamente el análisis del dominio, requisitos, diseño UX, arquitectura, persistencia, implementación y pruebas.

---

## 📋 Descripción

El sistema tiene como objetivo gestionar los **turnos de uso de las salas de una biblioteca**, permitiendo organizar la disponibilidad de los espacios y administrar las reservas realizadas por los usuarios.

El proyecto contempla el desarrollo **end-to-end** de la solución, desde el descubrimiento y modelado del problema hasta la implementación del backend y las validaciones automatizadas.

---

## 🏗️ Tecnologías

* **Java 21**
* **Spring Boot**
* **Gradle**
* **JUnit** para testing
* **Gherkin** para especificaciones y pruebas de comportamiento
* **PlantUML** para diagramas
* **SQL** para el modelado de datos
* **Semgrep** para análisis estático
* **Google Java Format** para mantener el formato del código
* **GitHub Actions** para integración y validaciones automáticas

---

## 📁 Estructura del proyecto

```text
.
├── .github/
│   └── workflows/          # Workflows de integración continua
│
├── config/
│   └── semgrep/             # Configuración de análisis estático
│
├── db/                      # Modelo de datos y scripts SQL
│
├── docs/
│   ├── descubrimiento/      # Entrevistas, interesados e historia de dominio
│   ├── requisitos/          # Requisitos, historias de usuario y modelo de dominio
│   ├── ux/                  # Prototipos y documentación UX
│   └── arquitectura/       # ADRs y diagramas de arquitectura
│
├── ejercicios/              # Enunciados de los ejercicios de la cursada
│
├── entregas/                # Información y manifiestos de las entregas
│
├── scripts/                 # Scripts de validación y preflight
│
├── src/
│   ├── main/                # Código fuente de la aplicación
│   └── test/                # Pruebas automatizadas
│
├── build.gradle             # Configuración de Gradle
├── gradlew                  # Gradle Wrapper para Linux/macOS
├── gradlew.bat              # Gradle Wrapper para Windows
└── README.md
```

---

## 🚀 Requisitos

Para ejecutar el proyecto localmente se necesita:

* **JDK 21**
* **Git**
* **Python 3** para las herramientas de calidad utilizadas en los últimos ejercicios
* **Bash** para ejecutar los scripts de preflight

No es necesario instalar Gradle manualmente, ya que el proyecto utiliza **Gradle Wrapper**.

---

## ▶️ Ejecución

Clonar el repositorio:

```bash
git clone <URL_DEL_REPOSITORIO>
cd 2026-1c-tpi-Valenn32005
```

Para compilar el proyecto:

```bash
./gradlew build
```

En Windows:

```bash
gradlew.bat build
```

Para ejecutar la aplicación:

```bash
./gradlew bootRun
```

---

## 🧪 Tests

Para ejecutar las pruebas automatizadas:

```bash
./gradlew test
```

Para ejecutar todas las verificaciones configuradas por Gradle:

```bash
./gradlew check
```

---

## 🔍 Calidad de código

El proyecto incorpora herramientas para automatizar controles de calidad:

* **Google Java Format** para verificar el formato del código.
* **Semgrep** para análisis estático.
* **Gradle** para compilación y ejecución de tests.
* **GitHub Actions** para automatizar las validaciones.

Antes de realizar un `push`, se recomienda ejecutar el preflight correspondiente al ejercicio en desarrollo.

Por ejemplo:

```bash
./scripts/preflight-ejercicio-04.sh
```

El preflight realiza las validaciones necesarias para detectar problemas antes de subir los cambios al repositorio.

---

## 📚 Documentación

La documentación del proyecto se encuentra organizada dentro de `docs/`.

### Descubrimiento

Contiene los artefactos relacionados con el entendimiento inicial del problema:

* Entrevistas.
* Minutas.
* Interesados.
* Historia del dominio.

### Requisitos

Incluye:

* Requisitos funcionales y no funcionales.
* Historias de usuario.
* Modelo conceptual del dominio.
* Diagramas realizados con PlantUML.

### UX

Incluye los prototipos y documentación relacionados con la experiencia de usuario.

### Arquitectura

Contiene:

* Decisiones de arquitectura.
* ADRs (*Architecture Decision Records*).
* Diagramas C4.
* Documentación de las decisiones técnicas del sistema.

---

## 👤 Autor

**Valentino García Vázquez**

Ingeniería de Software I — FIUBA
2026 — 1er Cuatrimestre

---
