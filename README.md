<p align="center">
  <img src="https://img.shields.io/badge/Java-25.0.1-blue?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 25"/>
  <img src="https://img.shields.io/badge/Spring_Boot-3.2.12-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot"/>
  <img src="https://img.shields.io/badge/JUnit-5-red?style=for-the-badge&logo=junit5&logoColor=white" alt="JUnit 5"/>
  <img src="https://img.shields.io/badge/Maven-3.10.2-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven"/>
  <img src="https://img.shields.io/badge/H2_Database-in--memory-blue?style=for-the-badge" alt="H2 Database"/>
  <img src="https://img.shields.io/badge/PostgreSQL-Supabase-336791?style=for-the-badge&logo=postgresql&logoColor=white" alt="PostgreSQL"/>
</p>

<h1 align="center">🛒 POS Librería Universitaria</h1>

<p align="center">
  Sistema de Punto de Venta (POS) desarrollado con <strong>Java + Spring Boot</strong> para la gestión de ventas, control de inventario y generación de reportes.
</p>

<p align="center">
  <a href="#-características-principales">Características</a> •
  <a href="#-requisitos-previos-y-compatibilidad">Requisitos</a> •
  <a href="#-instalación-y-ejecución-local">Instalación</a> •
  <a href="#-guía-de-pruebas-con-postman-api-endpoints">API</a> •
  <a href="#-estructura-del-proyecto-arquitectura-por-capas">Arquitectura</a>
</p>

---

## 📋 Características Principales

*   🛡️ **Seguridad:** Autenticación básica (Basic Auth) y control de acceso basado en roles (`ADMINISTRADOR` y `CAJERO`). Contraseñas encriptadas con BCrypt.
*   📦 **Inventario:** Control automático de stock con validación de existencias.
*   🔄 **Transaccionalidad:** Uso de `@Transactional` para garantizar la integridad de los datos (principio ACID). Si una venta falla, no se descuenta el stock.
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

1.  **Clonar el repositorio:**
    ```bash
    git clone https://github.com/henryllama09/ADA7CS.git
    cd ADA7CS
Compilar y ejecutar pruebas unitarias:

bash
mvn clean test
Levantar el servidor:

bash
mvn spring-boot:run
El servidor se iniciará en http://localhost:8080. (Mantén esta terminal abierta).

🗄️ Base de Datos (H2 en Memoria)
Para agilizar las pruebas, el sistema utiliza H2 en memoria que se recrea con datos de prueba al arrancar.

Consola Web de H2:

URL: http://localhost:8080/h2-consola

JDBC URL: jdbc:h2:mem:posdb

Usuario: sa

Contraseña: (dejar en blanco)

Nota: En application.properties están comentadas las líneas para conectar a PostgreSQL en Supabase para producción.

🧪 Guía de Pruebas con Postman (API Endpoints)
Configura el método, la URL y la pestaña Authorization (tipo Basic Auth).

👥 Usuarios de Prueba
Rol	Usuario	Contraseña
Administrador	admin	admin123
Cajero	cajero	cajero123
1. Consultar Reporte de Inventario (Solo Admin)
Método: GET

URL: http://localhost:8080/api/reportes/inventario

Auth: Basic Auth (admin / admin123)

Resultado: JSON con la lista de productos. (Si usas cajero, dará 403 Forbidden).

2. Registrar una Venta (Cajero o Admin)
Método: POST

URL: http://localhost:8080/api/ventas

Auth: Basic Auth (cajero / cajero123)

Body (raw -> JSON):

json
{
    "clienteId": 1,
    "detalles": [
        {
            "productoId": 1,
            "cantidad": 2
        }
    ]
}
Resultado: JSON con la venta registrada, estado "ACTIVA" y total 500.00.

3. Probar Validación de Stock (Fallo esperado)
Método: POST

URL: http://localhost:8080/api/ventas

Auth: Basic Auth (cajero / cajero123)

Body (raw -> JSON):

json
{
    "clienteId": 1,
    "detalles": [
        {
            "productoId": 1,
            "cantidad": 100
        }
    ]
}
Resultado: 400 Bad Request con el mensaje {"error": "Stock insuficiente para: Cien Años de Soledad"}. (El inventario no se descuenta).

4. Cancelar una Venta
Método: PUT

URL: http://localhost:8080/api/ventas/1/cancelar (Reemplaza "1" por el ID de la venta).

Auth: Basic Auth (cajero / cajero123)

Body: Ninguno.

Resultado: JSON con estado "CANCELADA" y stock revertido.
