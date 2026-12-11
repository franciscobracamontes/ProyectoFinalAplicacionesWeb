# Proyecto Final - Sistema de Gestión de Citas Médicas

Proyecto final desarrollado para la materia de Aplicaciones Web.

El sistema permite administrar pacientes y citas médicas mediante una aplicación web desarrollada con Java, JSP, Servlets, SQL Server y Bootstrap 5.

## Funcionalidades

- Inicio y cierre de sesión.
- Manejo de sesiones mediante `HttpSession`.
- Protección de rutas mediante `Filter`.
- Páginas personalizadas para errores 404 y 500.
- CRUD completo de pacientes.
- CRUD completo de citas médicas.
- Cancelación lógica de citas.
- Validación de información en cliente y servidor.
- Conexión a SQL Server mediante JDBC.
- Uso de `PreparedStatement`.
- API REST con respuestas JSON.
- Métodos GET, POST, PUT y DELETE.
- Códigos HTTP 200, 201, 400 y 404.
- Consumo asíncrono de la API mediante `fetch()`.
- Interfaz responsiva con Bootstrap 5.

## Tecnologías utilizadas

- Java 17
- Jakarta EE
- JSP
- Servlets
- Apache Tomcat 10
- Maven
- SQL Server
- JDBC
- Gson
- JavaScript
- Fetch API
- Bootstrap 5
- Git
- GitHub

## Base de datos

La base de datos utilizada se llama:

`ProyectoFinalCitas`

El repositorio incluye dos archivos SQL:

`ProyectoFinalCitas.sql`

Este archivo crea la base de datos, las tablas, relaciones y datos iniciales necesarios para ejecutar el sistema.

`CrearUsuarioProyecto.sql`

Este archivo crea el login de SQL Server `proyecto_app`, lo relaciona con la base de datos `ProyectoFinalCitas` y le asigna permisos de lectura y escritura.

Las principales tablas son:

- usuarios
- pacientes
- medicos
- especialidades
- medico_especialidad
- citas

El modelo incluye relaciones uno a muchos y muchos a muchos.

## Usuario de prueba de la aplicación

Usuario:

`admin`

Contraseña:

`admin123`

## Conexión a SQL Server

La aplicación utiliza el siguiente usuario de SQL Server:

Usuario:

`proyecto_app`

Contraseña:

`ProyectoApp123!`

Este usuario se crea ejecutando el archivo:

`CrearUsuarioProyecto.sql`

## API REST

Recurso principal:

`/api/citas`

Operaciones disponibles:

- GET: consultar citas.
- POST: crear una cita.
- PUT: actualizar una cita.
- DELETE: cancelar una cita.

La API utiliza JSON mediante Gson.

## Seguridad

Las páginas privadas están protegidas mediante `HttpSession` y un filtro de autenticación.

Las consultas a la base de datos utilizan `PreparedStatement` para evitar la concatenación directa de parámetros en las sentencias SQL.

## Ejecución

1. Abrir SQL Server Management Studio.
2. Ejecutar `ProyectoFinalCitas.sql` para crear la base de datos, tablas, relaciones y datos iniciales.
3. Ejecutar `CrearUsuarioProyecto.sql` para crear el usuario de SQL Server utilizado por la aplicación.
4. Verificar la configuración de conexión en `ConexionBD.java`.
5. Compilar el proyecto con Maven.
6. Desplegarlo en Apache Tomcat 10.
7. Abrir la aplicación en el navegador.
8. Iniciar sesión con el usuario de prueba `admin` y contraseña `admin123`.

## Autor

Francisco Javier Bracamontes Avendaño

Proyecto académico.
