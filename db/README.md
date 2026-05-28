Base de Datos - EcoHome Store
Descripción

La carpeta /db contiene los scripts necesarios para crear y poblar la base de datos PostgreSQL utilizada por el proyecto EcoHome Store.

La base de datos soporta los siguientes módulos del sistema:

Autenticación de usuarios
Gestión de productos
Chat en tiempo real
Trazabilidad de productos
Métricas por usuario
Estructura de archivos
db/
│
├── schema.sql
├── data.sql

schema.sql: creación de tablas, llaves primarias y foráneas.
data.sql: datos de prueba del sistema.
Requisitos
PostgreSQL 16 o superior
pgAdmin 4 (opcional)
Creación de base de datos

Crear una base de datos PostgreSQL llamada:

CREATE DATABASE ecohome_store;
Ejecución de scripts
1. Crear estructura

Ejecutar:

psql -U postgres -d ecohome_store -f schema.sql

Este script crea:

Tabla users
Tabla products
Tabla messages
Relaciones y llaves foráneas
2. Insertar datos de prueba

Ejecutar:

psql -U postgres -d ecohome_store -f data.sql

Este script inserta:

Usuarios de prueba
Productos de prueba
Historial de mensajes
Modelo relacional

La base de datos implementa las siguientes relaciones:

products.created_by → users.id

Permite asociar cada producto con el usuario creador.

messages.user_id → users.id

Permite asociar cada mensaje del chat con el usuario emisor.

Persistencia implementada

La base de datos garantiza persistencia para:

Usuarios autenticados
Productos creados
Historial del chat
Métricas por usuario

Toda la información permanece disponible incluso después de reiniciar backend, frontend o aplicación móvil.

Datos de prueba

El sistema incluye usuarios de prueba con roles:

ADMIN
CLIENT

Los datos son utilizados para pruebas funcionales de:

Login JWT
CRUD de productos
Chat en tiempo real
Contador dinámico de productos por usuario