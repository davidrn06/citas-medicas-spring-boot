# 🏥  Sistema de Gestión de Citas Médicas

## 📝 Descripción del Proyecto
Este proyecto es una aplicación web MVC desarrollada con **Spring Boot** para la gestión de citas médicas. Permite la interacción entre pacientes (solicitud, edición y cancelación de citas) y médicos (visualización y finalización de consultas).

## 🔐 Seguridad e Identidad
- **Autenticación**: Basada en **JWT (JSON Web Token)**.
- **Tokens y Cookies**: El token se almacena en una **Cookie HttpOnly** para mayor seguridad contra ataques XSS.
- **Roles**: Acceso restringido mediante `ROLE_PACIENTE` y `ROLE_MEDICO` usando anotaciones `@PreAuthorize`.

## 🛠️ Tecnologías Utilizadas
- **Backend**: Java 23, Spring Boot 2.7.18, Spring Security, JPA/Hibernate.
- **Base de Datos**: MySQL.
- **Frontend**: Thymeleaf y Tailwind CSS.

## 🚀 Instalación y Ejecución
1. Clonar el repositorio: `git clone <url-del-repo>`
2. Configurar la base de datos en `src/main/resources/application.properties`.
3. Ejecutar con Maven: `mvn spring-boot:run`.
4. Acceder a `http://localhost:8080`.

## 📂 Estructura de Capas
Sigue la arquitectura estándar de Spring:
- `controller`: Puntos de entrada HTTP.
- `service`: Lógica de negocio.
- `repository`: Acceso a datos con Spring Data JPA.
- `model`: Entidades de la base de datos.
- `security`: Configuración de JWT y filtros.
