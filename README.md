#  Sistema de Gestión de Parqueadero

Aplicación web desarrollada con Spring Boot para la gestión de entradas y salidas de un parqueadero.

##  Tecnologías utilizadas

- Java 17
- Spring Boot 3.2
- Spring Security
- Spring Data JPA
- Thymeleaf
- PostgreSQL
- Lombok
- Swagger / OpenAPI 3.0
- Bootstrap 5.3

##  Requisitos previos

- Java 21 instalado
- PostgreSQL instalado y corriendo
- IntelliJ IDEA

##  Configuración y ejecución

### 1. Clonar el repositorio
```bash
git clone <url-del-repositorio>
```

### 2. Crear la base de datos
```sql
CREATE DATABASE parqueadero;
```

### 3. Configurar credenciales
Editar el archivo `src/main/resources/application.properties`:
```properties
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

### 4. Ejecutar el proyecto
Correr la clase `ParqueaderoApplication.java` desde IntelliJ ▶️

La aplicación estará disponible en `http://localhost:8080`

## 👤 Usuarios de prueba

| Rol | Correo | Contraseña |
|-----|--------|------------|
| ADMINISTRADOR | admin@test.com | 1234 |
| ACOMODADOR | acomodador@test.com | 1234 |
| CLIENTE | cliente@test.com | 1234 |

## 🔐 Roles y permisos

| Rol | Permisos |
|-----|----------|
| ADMINISTRADOR | Crear, editar, eliminar y visualizar registros. Gestionar tipos de vehículo |
| ACOMODADOR | Visualizar registros y actualizar ubicaciones |
| CLIENTE | Solo visualizar registros |

## 📌 Rutas principales

| Ruta | Rol requerido | Descripción |
|------|--------------|-------------|
| `/login` | Público | Formulario de inicio de sesión |
| `/admin/registros` | ADMINISTRADOR | Gestión de vehículos |
| `/admin/tipos` | ADMINISTRADOR | Gestión de tipos de vehículo |
| `/acomodador/registros` | ACOMODADOR | Actualizar ubicaciones |
| `/cliente/registros` | CLIENTE | Ver registros |
| `/swagger-ui.html` | Público | Documentación de la API |
