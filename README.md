# Microservicios de Gestión de Clientes, Servicios y Reservas

Este proyecto es una API REST construida con **Spring Boot** que permite gestionar **clientes**, **servicios** y **reservas**.
La API está documentada usando **OpenAPI (Swagger 3.1)** y sigue buenas prácticas de desarrollo con controladores, servicios, DTOs y manejo global de excepciones.

---

## 📌 Base URL

```
http://localhost:8080
```

---

## 🚀 Endpoints

### **Clientes**

| Método | Endpoint         | Descripción                             |
| ------ | ---------------- | --------------------------------------- |
| GET    | `/clientes`      | Obtiene la lista de todos los clientes. |
| POST   | `/clientes`      | Crea un nuevo cliente.                  |
| GET    | `/clientes/{id}` | Obtiene un cliente por su ID.           |
| DELETE | `/clientes/{id}` | Elimina un cliente por su ID.           |

**ClienteRequest:**

```json
{
  "nombre": "Juan Perez",
  "email": "juan@example.com",
  "telefono": "1234567890"
}
```

**ClienteResponse:**

```json
{
  "id": 1,
  "nombre": "Juan Perez",
  "email": "juan@example.com",
  "telefono": "1234567890"
}
```

---

### **Servicios**

| Método | Endpoint          | Descripción                              |
| ------ | ----------------- | ---------------------------------------- |
| GET    | `/servicios`      | Obtiene la lista de todos los servicios. |
| POST   | `/servicios`      | Crea un nuevo servicio.                  |
| GET    | `/servicios/{id}` | Obtiene un servicio por su ID.           |
| DELETE | `/servicios/{id}` | Elimina un servicio por su ID.           |

**ServicioRequest:**

```json
{
  "nombre": "Limpieza Premium",
  "descripcion": "Servicio completo de limpieza a domicilio",
  "precio": 150.5
}
```

**ServicioResponse:**

```json
{
  "id": 1,
  "nombre": "Limpieza Premium",
  "descripcion": "Servicio completo de limpieza a domicilio",
  "precio": 150.5
}
```

---

### **Reservas**

| Método | Endpoint         | Descripción                             |
| ------ | ---------------- | --------------------------------------- |
| GET    | `/reservas`      | Obtiene la lista de todas las reservas. |
| POST   | `/reservas`      | Crea una nueva reserva.                 |
| GET    | `/reservas/{id}` | Obtiene una reserva por su ID.          |
| DELETE | `/reservas/{id}` | Elimina una reserva por su ID.          |

**ReservaRequest:**

```json
{
  "idCliente": 1,
  "idServicio": 1,
  "fechaReserva": "2025-11-12T10:00:00Z"
}
```

**ReservaResponse:**

```json
{
  "id": 1,
  "idCliente": 1,
  "idServicio": 1,
  "fechaReserva": "2025-11-12T10:00:00Z"
}
```

---

## ⚙️ Tecnologías utilizadas

* Java 17+
* Spring Boot
* Spring Web
* Spring Validation (Jakarta)
* Lombok
* OpenAPI / Swagger 3.1

---

## 🛠 Instalación y ejecución

1. Clonar el repositorio:

```bash
git clone https://github.com/tu-usuario/tu-repo.git
```

2. Entrar al proyecto:

```bash
cd tu-repo
```

3. Construir el proyecto con Maven:

```bash
mvn clean install
```

4. Ejecutar la aplicación:

```bash
mvn spring-boot:run
```

5. Acceder a Swagger UI para probar la API:

```
http://localhost:8080/swagger-ui/index.html
```

---

## 📋 Manejo de errores

La API maneja errores de manera global mediante `GlobalExceptionHandler`:

* **404 Not Found**: Cuando un recurso no existe.
* **400 Bad Request**: Errores de validación en los request bodies.
* **500 Internal Server Error**: Cualquier error no controlado.

El cuerpo de error estándar es:

```json
{
  "timestamp": "2025-11-12T10:00:00Z",
  "status": 404,
  "error": "Not Found",
  "message": "Entidad no encontrada",
  "path": "/clientes/1"
}
```

---

## 📦 Estructura del proyecto

```
src/main/java/com/spring/microservices/project
├── controller
│   ├── ClienteController.java
│   ├── ServicioController.java
│   └── ReservaController.java
├── dto
│   ├── ClienteRequest.java
│   ├── ClienteResponse.java
│   ├── ServicioRequest.java
│   ├── ServicioResponse.java
│   ├── ReservaRequest.java
│   └── ReservaResponse.java
├── exception
│   ├── EntityNotFoundException.java
│   └── GlobalExceptionHandler.java
└── service
    ├── ClienteService.java
    ├── ServicioService.java
    └── ReservaService.java
```

---

## ✅ Contribución

Si deseas contribuir, realiza un **fork** del proyecto, crea una rama con tu feature y abre un **pull request**.

---

## 📄 Licencia

MIT License © 2025

---

## 🔗 Swagger / OpenAPI

La documentación oficial de la API está disponible en:

```
http://localhost:8080/swagger-ui/index.html
```

Puedes importar esta documentación directamente en **Postman** usando la URL del Swagger o el archivo JSON proporcionado.
