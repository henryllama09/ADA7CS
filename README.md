# 🛒 POS Librería Universitaria

Sistema de Punto de Venta (POS) desarrollado con **Java + Spring Boot** para la gestión de ventas, control de inventario y generación de reportes.

## 📋 Características Principales

*   🛡️ **Seguridad:** Autenticación básica (Basic Auth) y control de acceso basado en roles (`ADMINISTRADOR` y `CAJERO`). Contraseñas encriptadas con BCrypt.
*   📦 **Inventario:** Control automático de stock con validación de existencias.
*   🔄 **Transaccionalidad:** Uso de `@Transactional` para garantizar la integridad de los datos. Si una venta falla, no se descuenta el stock.
*   💰 **Ventas:** Registro y cancelación de ventas con reversión automática de inventario.
*   📊 **Reportes:** Consultas de inventario y ventas (solo para administradores).

---

## 🛠️ Requisitos Previos y Compatibilidad

Para ejecutar este proyecto, asegúrate de tener instalado:

| Herramienta | Versión | Notas |
| :--- | :--- | :--- |
| **Java (JDK)** | **25.0.1** (probado) | Aunque se usa la VM de Java 25, el `pom.xml` compila con reglas de **Java 17** para máxima compatibilidad. |
| **Maven** | 3.8+ | Gestor de dependencias. |
| **Postman** | Última versión | O usar **Thunder Client** en VS Code. |

---

## 🚀 Instalación y Ejecución Local

**1. Obtener el código (Elige una opción):**

*   **Opción A (Clonar con Git):**

*   **Opción B (Descargar ZIP):** 
    Selecciona **"Download ZIP"**, descomprime el archivo en tu computadora y abre una terminal dentro de esa carpeta.

**2. Levantar el servidor:**
```bash
mvn spring-boot:run
```
El servidor se iniciará en `http://localhost:8080`. *(Mantén esta terminal abierta para las pruebas en Postman).*

---

## 🧪 Pruebas Unitarias Automatizadas

El proyecto cuenta con una suite de pruebas automatizadas para garantizar la calidad del código y la lógica de negocio, cumpliendo con el **Requerimiento No Funcional 06 (RNF-06)**. Se utilizan las librerías **JUnit 5** y **Mockito** para simular la base de datos y aislar la lógica.

**Módulo evaluado:** `ServicioVenta` (Núcleo transaccional).

**Casos de prueba implementados:**
*   ✅ Registrar venta exitosa (Validación de cálculo de totales).
*   ✅ Descuento correcto de stock en la entidad `Producto`.
*   ✅ Rechazo de venta por stock insuficiente (Lanza `ExcepcionStock`).

**Código de la prueba principal (`src/test/java/libreria/servicio/ServicioVentaTest.java`):**

**¿Cómo ejecutar las pruebas?**
En la terminal (en la raíz del proyecto), ejecuta:
```bash
mvn clean test
```
*Si todo está correcto, verás un mensaje de `BUILD SUCCESS` y el reporte de las pruebas superadas en la consola.*

---

## 🗄️ Base de Datos (H2 en Memoria)

Para agilizar las pruebas, el sistema utiliza **H2 en memoria** que se recrea con datos de prueba al arrancar el servidor.

**Consola Web de H2:**
*   **URL:** `http://localhost:8080/h2-consola`
*   **JDBC URL:** `jdbc:h2:mem:posdb`
*   **Usuario:** `sa`
*   **Contraseña:** *(dejar en blanco)*

> **Nota:** En `application.properties` están comentadas las líneas para conectar a **PostgreSQL en Supabase** para producción.

---

## 🧪 Guía de Pruebas con Postman (API Endpoints)

Configura el método, la URL y la pestaña **Authorization** (tipo **Basic Auth**).
     *Los Métodos se encuentran en el lado izquierdo de la URL*

### 👥 Usuarios de Prueba
| Rol | Usuario | Contraseña |
| :--- | :--- | :--- |
| **Administrador** | `admin` | `admin123` |
| **Cajero** | `cajero` | `cajero123` |

### 1. Consultar Reporte de Inventario (Solo Admin)
*   **Método:** `GET`
*   **URL:** `http://localhost:8080/api/reportes/inventario`
*   **Auth:** Basic Auth (`admin` / `admin123`)
*   **Resultado:** JSON con la lista de productos. *(Si usas `cajero`, dará `403 Forbidden`).*

### 2. Registrar una Venta (Cajero o Admin)
*   **Método:** `POST`
*   **URL:** `http://localhost:8080/api/ventas`
*   **Auth:** Basic Auth (`cajero` / `cajero123`)
*   **Body (raw -> JSON):**

```json
{
    "clienteId": 1,
    "detalles": [
        {
            "productoId": 1,
            "cantidad": 2
        }
    ]
}
```
*   **Resultado:** JSON con la venta registrada, estado `"ACTIVA"` y total `500.00`.

### 3. Probar Validación de Stock (Fallo esperado)
*   **Método:** `POST`
*   **URL:** `http://localhost:8080/api/ventas`
*   **Auth:** Basic Auth (`cajero` / `cajero123`)
*   **Body (raw -> JSON):**

```json
{
    "clienteId": 1,
    "detalles": [
        {
            "productoId": 1,
            "cantidad": 100
        }
    ]
}
```
*   **Resultado:** `400 Bad Request` con el mensaje `{"error": "Stock insuficiente para: Cien Años de Soledad"}`. *(El inventario no se descuenta).*

### 4. Cancelar una Venta
*   **Método:** `PUT`
*   **URL:** `http://localhost:8080/api/ventas/1/cancelar` *(Reemplaza "1" por el ID de la venta).*
*   **Auth:** Basic Auth (`cajero` / `cajero123`)
*   **Body:** Ninguno.
*   **Resultado:** JSON con estado `"CANCELADA"` y stock revertido.

---

## 🧱 Estructura del Proyecto (Arquitectura por Capas)

```text
ADA7CS/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/libreria/
    │   │   ├── configuracion/       # Seguridad y configuraciones
    │   │   ├── dominio/             # Entidades JPA 
    │   │   ├── repositorio/         # Interfaces Spring Data JPA
    │   │   ├── servicio/            # Lógica de negocio (@Transactional)
    │   │   ├── controlador/         # Endpoints REST
    │   │   ├── transferencia/       # DTOs (PeticionVenta)
    │   │   └── excepciones/         # Manejo centralizado de errores
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/libreria/
            └── servicio/            # Pruebas unitarias
                └── ServicioVentaTest.java
```

---

## 🧑‍💻 Prácticas de Construcción Aplicadas

*   **Refactorización:** Extract Method, Move Method, Factory Method.
*   **Calidad:** JUnit 5 y Mockito para pruebas unitarias (`mvn test`).
*   **Estándares:** Google Java Format, nombres en español para lógica y estándares en inglés para frameworks.
*   **Control de Versiones:** Conventional Commits.
*        Versiones anteriores:
               `https://github.com/henryllama09/ADA6CS`
               `https://github.com/Senryushiba/ADA4SC`
*   **Compatibilidad:** Lombok 1.18.42 configurado para soportar compilación en JDK 25.

---
<p align="center">
  <i>Proyecto desarrollado para la asignatura de Construcción de Software.</i>
</p>
