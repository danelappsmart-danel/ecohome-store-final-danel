# EcoHome - Product Service

Backend del catálogo de productos para la plataforma e-commerce EcoHome Store.
Implementado con Spring Boot, PostgreSQL y autenticación JWT.

---

## Tecnologías utilizadas

- Java 17+
- Spring Boot
- Spring Security
- JWT (JSON Web Token)
- PostgreSQL
- JPA / Hibernate

---

## Funcionalidades

###  Autenticación
- Registro de usuarios (signup)
- Login con generación de JWT
- Contraseñas encriptadas con BCrypt
- Control de acceso por roles (ADMIN / CLIENT)

---

###  Catálogo de productos (CRUD)

| Método | Endpoint | Descripción | Seguridad        |
|--------|--------|------------|------------------|
| GET    | /products | Listar productos |  Requiere token |
| GET    | /products/{id} | Obtener producto por ID | Requiere token |
| POST   | /products | Crear producto |  ADMIN Requiere token        |
| PUT    | /products/{id} | Actualizar producto |  ADMIN  Requiere token       |
| DELETE | /products/{id} | Eliminar producto |  ADMIN Requiere token        |

---

##  Arquitectura

El proyecto sigue una arquitectura basada en capas:

- Controller → Manejo de endpoints REST
- Service → Lógica de negocio
- Repository → Acceso a datos
- Security → JWT + filtros de autenticación


---

## 🗄️ Base de datos

Se utiliza PostgreSQL para persistencia de datos.

### Tablas:

**users**
- id
- username
- email (único)
- password
- role
- created_at

**products**
- id
- name
- price
- created_at
- updated_at

---

##  Seguridad

Se implementa autenticación basada en JWT:

1. Usuario hace login
2. Se genera un token JWT
3. El cliente envía el token en cada request:
