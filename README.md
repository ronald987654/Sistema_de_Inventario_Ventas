# Sistema de Inventario y Ventas

Proyecto básico y funcional desarrollado con Java 17, Spring Boot, Spring MVC, Spring Data JPA, Thymeleaf, Spring Security y MySQL.

## Requisitos

- Java 17 o superior
- Maven
- MySQL Server
- IntelliJ IDEA

## Crear la base de datos

Ejecuta en MySQL:

```sql
CREATE DATABASE sistema_inventario_ventas CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## Configurar MySQL

Abre `src/main/resources/application.properties` y cambia:

```properties
spring.datasource.username=root
spring.datasource.password=CAMBIA_TU_PASSWORD
```

## Ejecutar en IntelliJ IDEA

1. Abre IntelliJ IDEA.
2. Selecciona `Open`.
3. Elige la carpeta del proyecto.
4. Espera a que Maven descargue las dependencias.
5. Verifica tu usuario y contraseña de MySQL en `application.properties`.
6. Ejecuta la clase `CrudPersonaApplication`.
7. Abre el navegador en `http://localhost:8080`.

## Usuario inicial

- Usuario: `admin`
- Clave: `admin123`

## Rutas principales

- `/home`
- `/categorias`
- `/productos`
- `/personas`
- `/ventas`
- `/ventas/nueva`
- `/reportes`

## Base de datos

El proyecto crea automáticamente las tablas usando JPA con:

```properties
spring.jpa.hibernate.ddl-auto=update
```
