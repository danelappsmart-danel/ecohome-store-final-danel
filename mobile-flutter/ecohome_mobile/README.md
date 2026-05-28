# 📱 EcoHome Store Mobile

Aplicación móvil desarrollada en Flutter para EcoHome Store.

Este proyecto demuestra la reutilización del mismo backend desarrollado en Spring Boot utilizado por la aplicación web React, consumiendo los mismos servicios REST y utilizando el mismo mecanismo de autenticación basado en JWT.

---

## 🚀 Funcionalidades

### 🔐 Autenticación JWT

- Inicio de sesión mediante credenciales registradas.
- Consumo del endpoint de autenticación existente.
- Almacenamiento local del JWT mediante SharedPreferences.
- Acceso seguro a funcionalidades protegidas.

### 📦 Catálogo de productos

- Consulta de productos desde el backend centralizado.
- Visualización de:
    - Nombre del producto.
    - Precio.
    - Usuario creador.
- Consumo del endpoint protegido mediante token JWT.

### 💬 Chat corporativo en tiempo real

- Conexión mediante WebSocket/STOMP.
- Autenticación utilizando JWT.
- Recepción de mensajes en tiempo real.
- Envío de mensajes a usuarios conectados.
- Integración con el mismo servidor utilizado por la aplicación web.

### 👤 Información del usuario

Visualización del usuario autenticado y cantidad de productos creados:

```
NombreUsuario (N)
```

Ejemplo:

```
Guillermo (9)
```

---

## 🛠 Tecnologías utilizadas

- Flutter
- Dart
- HTTP Package
- SharedPreferences
- WebSocket
- STOMP
- JWT

---

## 📂 Estructura principal

```
lib/
│
└── main.dart
```

> Nota: Para fines académicos y de demostración se consolidó la implementación en un único archivo principal.

---

## ⚙️ Instalación

### Obtener dependencias

```bash
flutter pub get
```

### Ejecutar aplicación

```bash
flutter run
```

### Ejecutar en navegador

```bash
flutter run -d chrome
```

---

## 🔧 Configuración backend

La aplicación consume el backend Spring Boot disponible en:

```text
http://localhost:8080
```

Endpoints utilizados:

### Login

```http
POST /auth/login
```

### Productos

```http
GET /products
```

### Estadísticas del usuario

```http
GET /users/me/stats
```

### Chat WebSocket

```text
/chat
/topic/messages
/app/sendMessage
```

---

## 📱 Flujo principal

```text
Login
   ↓
Autenticación JWT
   ↓
Consulta catálogo
   ↓
Visualización productos
   ↓
Acceso al chat corporativo
   ↓
Comunicación en tiempo real
```

---

## 🎯 Objetivo académico

Demostrar la integración de una aplicación Flutter con un backend centralizado utilizando:

- JWT para autenticación.
- Consumo de servicios REST.
- WebSocket para comunicación en tiempo real.
- Reutilización de servicios existentes sin modificar contratos de API.
- Compatibilidad multiplataforma (Android, iOS y Web).

---

## 👨‍💻 Autor

**Danel Pulecio**

Especialización en Desarrollo de Software