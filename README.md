🛒 POS Librería Universitaria - Proyecto ADA 7
Sistema de Punto de Venta (POS) desarrollado en Java con Spring Boot para la gestión de ventas, control de inventario y generación de reportes de una librería universitaria. Este proyecto aplica prácticas de construcción de software, arquitectura por capas, refactorización y pruebas automatizadas.

📋 Características Principales
Seguridad: Autenticación básica (Basic Auth) y control de acceso basado en roles (ADMINISTRADOR y CAJERO). Contraseñas encriptadas con BCrypt.

Inventario: Control automático de stock con validación de existencias.

Transaccionalidad: Uso de @Transactional para garantizar la integridad de los datos (principio ACID). Si una venta falla, no se descuenta el stock.

Ventas: Registro y cancelación de ventas con reversión automática de inventario.

Reportes: Consultas de inventario y ventas (solo para administradores).

🛠️ Requisitos Previos y Compatibilidad
Para ejecutar este proyecto, asegúrate de tener instalado:

Java Development Kit (JDK): Se ha compilado y probado exitosamente utilizando JDK 25.0.1 (Eclipse Adoptium). Nota: Aunque se usa la máquina virtual de Java 25, el proyecto está configurado en el pom.xml para compilar con las reglas de Java 17 (<release>17</release>), garantizando máxima compatibilidad.

Maven: Gestor de dependencias (usualmente viene integrado en IDEs como VS Code o IntelliJ).

Postman (o Thunder Client en VS Code): Para probar los endpoints de la API REST.

🚀 Instalación y Ejecución Local
Clonar el repositorio:

bash
git clone <URL_DE_TU_REPOSITORIO>
cd ADA7CS
Compilar y ejecutar pruebas unitarias:
Para asegurarte de que todo esté correcto (esto descargará las dependencias y procesará Lombok correctamente), ejecuta:

bash
mvn clean test
Levantar el servidor:

bash
mvn spring-boot:run
El servidor se iniciará en http://localhost:8080. (Mantén esta terminal abierta durante las pruebas).

🗄️ Base de Datos (H2 en Memoria)
Para agilizar las pruebas y el desarrollo local, el sistema utiliza una base de datos H2 en memoria que se destruye al apagar el servidor y se vuelve a crear con datos de prueba al arrancar.

Consola Web de H2:
Puedes ver las tablas y datos ingresando a: http://localhost:8080/h2-consola

URL JDBC: jdbc:h2:mem:posdb

Usuario: sa

Contraseña: (dejar en blanco)

(En el archivo application.properties se encuentran comentadas las líneas para conectar a PostgreSQL en Supabase para un entorno de producción).

🧪 Guía de Pruebas con Postman (API Endpoints)
Para probar la API, abre Postman, crea una nueva petición y configura el método, la URL y la pestaña Authorization (tipo Basic Auth).

👥 Usuarios de Prueba
Administrador: admin / admin123

Cajero: cajero / cajero123

1. Consultar Reporte de Inventario (Solo Admin)
Método: GET

URL: http://localhost:8080/api/reportes/inventario

Auth: Basic Auth (admin / admin123)

Resultado: JSON con la lista de productos (Si usas cajero, dará error 403 Forbidden).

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

URL: http://localhost:8080/api/ventas/1/cancelar (Reemplaza "1" por el ID de la venta que creaste).

Auth: Basic Auth (cajero / cajero123)

Body: Ninguno.

Resultado: JSON de la venta con el estado "CANCELADA" y el stock revertido.

🧱 Estructura del Proyecto (Arquitectura por Capas)
configuracion/: Clases de seguridad y configuraciones generales.

dominio/: Entidades JPA (Modelo de dominio rico, ej. Producto.descontarStock()).

repositorio/: Interfaces para el acceso a datos (Spring Data JPA).

servicio/: Lógica de negocio transaccional (@Transactional).

controlador/: Endpoints REST expuestos.

transferencia/: DTOs para peticiones (ej. PeticionVenta).

excepciones/: Manejo centralizado de errores.

🧑‍💻 Prácticas de Construcción Aplicadas
Refactorización: Extract Method, Move Method, Factory Method.

Calidad: JUnit 5 y Mockito para pruebas unitarias (mvn test).

Estándares: Google Java Format, nombres en español para lógica y estándares en inglés para frameworks.

Control de Versiones: Conventional Commits.

Compatibilidad: Lombok 1.18.42 configurado para soportar compilación en JDK 25.

Proyecto desarrollado para la asignatura de Construcción de Software.
