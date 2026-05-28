# 🌱 EcoHome Store Frontend

Aplicación web desarrollada en React para la gestión de productos sustentables de EcoHome Store.

Este proyecto consume un backend REST desarrollado en Spring Boot utilizando autenticación JWT y comunicación en tiempo real mediante WebSocket/STOMP.

---

## 🚀 Funcionalidades

### 🔐 Autenticación

- Inicio de sesión mediante JWT.
- Almacenamiento del token en LocalStorage.
- Acceso protegido a las funcionalidades del sistema.

### 📦 Gestión de productos

- Consulta de productos registrados.
- Visualización de:
    - Nombre del producto.
    - Precio.
    - Usuario creador.
- Creación de nuevos productos.
- Actualización automática del listado después de crear un producto.

### 📊 Trazabilidad

Cada producto queda asociado al usuario autenticado que lo creó.

Visualización del contador de productos creados por el usuario:

```
Usuario (N)
```

Ejemplo:

```
Guillermo (10)
```

### 💬 Chat corporativo en tiempo real

- Comunicación entre usuarios conectados.
- WebSocket + STOMP.
- Mensajes persistidos en base de datos.
- Historial de mensajes.
- Recepción de mensajes en tiempo real.

---

## 🛠 Tecnologías utilizadas

- React
- Axios
- JavaScript ES6
- CSS3
- WebSocket
- STOMP
- JWT

---

## 📂 Estructura principal

```
src/
│
├── App.js
├── Login.js
├── Chat.js
├── ProductScreen.js
│
├── Login.css
├── Chat.css
└── ProductScreen.css
```

---

## ⚙️ Instalación

### Clonar repositorio

```bash
git clone <URL_DEL_REPOSITORIO>
```

### Instalar dependencias

```bash
npm install
```

### Ejecutar aplicación

```bash
npm start
```

La aplicación estará disponible en:

```text
http://localhost:3000
```

---

## 🔧 Configuración backend

El frontend consume un backend Spring Boot disponible en:

```text
http://localhost:8080
```

Endpoints principales:

### Login

```http
POST /auth/login
```

### Productos

```http
GET /products
POST /products
```

### Estadísticas usuario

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

## 👨‍💻 Autor

Proyecto desarrollado por:

**Danel Pulecio**

Especialización en Desarrollo de Software