# Taller Mecánico API

API REST para la gestión de un taller mecánico: clientes, vehículos, servicios y seguridad con JWT y roles.

## Tabla de contenidos
- [Descripción](#descripción)
- [Funcionalidades principales](#funcionalidades-principales)
- [Tecnologías utilizadas](#tecnologías-utilizadas)
- [Modelo de datos (ER)](#modelo-de-datos-er)
- [Base de datos](#base-de-datos)
- [Control de acceso por roles](#control-de-acceso-por-roles)
- [Instalación y ejecución desde GitHub](#instalación-y-ejecución-desde-github)
- [Conexión a PostgreSQL con SQLTools](#conexión-a-postgresql-con-sqltools)
- [Documentación y pruebas de API](#documentación-y-pruebas-de-api)
- [Estructura del proyecto](#estructura-del-proyecto)

## Descripción
Este proyecto expone una API REST para operar sobre:
- `clientes`
- `vehiculos`
- `servicios`
- `usuarios`/`roles` (autenticación y autorización)

La API utiliza JWT para autenticar peticiones y roles para controlar permisos por endpoint.

## Funcionalidades principales
- Autenticación con JWT (`/api/usuarios/login`).
- Registro de usuarios (`/api/usuarios/nuevo`).
- CRUD de clientes.
- CRUD de vehículos.
- CRUD de servicios.
- Listado de servicios con paginación, ordenación y filtros (`/api/v1/servicios`).
- Consultas agrupadas de servicios:
  - `/api/v1/servicios/count-by-mecanico`
  - `/api/v1/servicios/count-by-estado`
  - `/api/v1/servicios/horas-by-mecanico`

## Tecnologías utilizadas
- Java 21
- Spring Boot 3.5.x
- Spring Web
- Spring Data JPA
- Spring Security
- JWT (`jjwt`)
- Bean Validation
- MapStruct
- Lombok
- PostgreSQL 15
- Docker / Docker Compose
- OpenAPI/Swagger (springdoc)

## Modelo de datos (ER)
> Sustituye la ruta de la imagen cuando la tengas en el repositorio.

![Diagrama ER](docs/img/diagrama-er.png)

## Base de datos
La base de datos se inicializa automáticamente al levantar Docker Compose con scripts SQL ubicados en:
- `sql/init/01_create_database.sql`
- `sql/init/02_insert_data.sql`

### Entidades/tablas principales
- `clientes`
- `vehiculos`
- `servicios`
- `usuarios`
- `roles`
- `usuarios_roles`

### Configuración de conexión
- Host: `localhost`
- Puerto: `5432`
- Database: `taller_mecanico`
- Usuario: `taller_user`
- Password: `taller_pass`

## Control de acceso por roles
- `ROLE_ADMIN`:
  - Acceso total a la API.
- `ROLE_MECANICO`:
  - Operaciones sobre `servicios`.
  - Lectura de `vehiculos`.
- `ROLE_CLIENTE`:
  - Consulta de recursos propios (`/yo`, `/mios`) en clientes, vehículos y servicios.

## Instalación y ejecución desde GitHub

## 1) Requisitos previos
- Git
- Docker (Linux) o Docker Desktop (Windows)
- Docker Compose (plugin `docker compose`)
- Java 21
- Visual Studio Code (recomendado)

Comprobaciones rápidas:
```bash
git --version
docker --version
docker compose version
java -version
```

## 2) Clonar el repositorio
```bash
git clone https://github.com/Yordaw/API-RESTful-Taller-Mecanico.git
cd /taller_mecanico
```

## 3) Levantar PostgreSQL con Docker Compose
### Windows
```bash
docker-compose up -d
```

### Ubuntu/Linux
```bash
sudo docker compose up -d
```

> Los scripts de creación e inserción se ejecutan automáticamente al iniciar el contenedor.

## 4) Verificar que el contenedor está activo
### Windows/Linux
```bash
docker ps
```

### Ubuntu/Linux (si aplica)
```bash
sudo docker ps
```

## 5) Iniciar la API (Spring Boot)
Desde la carpeta `taller_mecanico`:

### Con Maven Wrapper (recomendado)
```bash
./mvnw spring-boot:run
```
En Windows PowerShell:
```powershell
.\mvnw.cmd spring-boot:run
```

La aplicación quedará disponible en:
- API: `http://localhost:8090`
- Swagger UI: `http://localhost:8090/swagger-ui/index.html`

## 6) Reinicio limpio de base de datos (si algo falla)
### Windows/Linux
```bash
docker-compose down -v
docker-compose up -d
```

### Ubuntu/Linux (si aplica)
```bash
sudo docker compose down -v
sudo docker compose up -d
```

## Conexión a PostgreSQL con SQLTools
Extensiones recomendadas en VS Code:
- SQLTools
- SQLTools PostgreSQL/Cockroach Driver

Parámetros de conexión:
- Connection Name: `Taller Mecánico`
- Database Type: `PostgreSQL`
- Group: `PostgreSQL`
- Server Address: `localhost`
- Port: `5432`
- Database: `taller_mecanico`
- Username: `taller_user`
- Password: `taller_pass`

Consulta de prueba:
```sql
SELECT * FROM clientes;
```

## Documentación y pruebas de API
- Swagger UI: `http://localhost:8090/swagger-ui/index.html`
- Archivos de pruebas HTTP incluidos:
  - `test_Rest.http`
  - `test_Rest_Patrones.http`
  - `test_Rest_Agrupadas.http`

## Usuarios de prueba
- Admin
  - Usuario: `admin`
  - Password: `password123`
- Mecánicos
  - Usuario: `pedro_mecanico` / Password: `password123`
  - Usuario: `javier_mecanico` / Password: `password123`
  - Usuario: `antonio_mecanico` / Password: `password123`
- Cliente
  - Usuario: `yordan_cliente`
  - Password: `password123`

## Estructura del proyecto
```text
taller_mecanico/
├─ src/main/java/...               # Código fuente (controllers, services, repositories, security)
├─ src/main/resources/
│  └─ application.properties       # Configuración de aplicación
├─ sql/init/
│  ├─ 01_create_database.sql       # DDL
│  └─ 02_insert_data.sql           # Datos semilla
├─ docker-compose.yml              # PostgreSQL
├─ test_Rest.http                  # Pruebas CRUD y auth
├─ test_Rest_Patrones.http         # Paginación/filtros
├─ test_Rest_Agrupadas.http        # Consultas agrupadas
└─ pom.xml                         # Dependencias Maven
```

