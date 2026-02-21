-- SCRIPT CREATE
-- ASIGNATURA: DWES - 2ºDAW 
-- TEMATICA: Taller Mecánico
-- HECHO POR: Yordan Radkov
-- Un Total de 6 tablas: 3 de datos normales y 3 para poder hacer seguridad y JWT

-- Eliminar tablas si existen
DROP TABLE IF EXISTS servicios CASCADE;
DROP TABLE IF EXISTS vehiculos CASCADE;
DROP TABLE IF EXISTS clientes CASCADE;
DROP TABLE IF EXISTS usuarios_roles CASCADE;
DROP TABLE IF EXISTS usuarios CASCADE;
DROP TABLE IF EXISTS roles CASCADE;

-- CREACIÓN DE TABLAS -- =====================================================


-- TABLA: CLIENTES
CREATE TABLE clientes (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    apellidos VARCHAR(255) NOT NULL,
    dni VARCHAR(9) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE,
    telefono VARCHAR(20) NOT NULL,
    direccion VARCHAR(500),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- TABLA: VEHICULOS
CREATE TABLE vehiculos (
    id BIGSERIAL PRIMARY KEY,
    cliente_id BIGINT NOT NULL REFERENCES clientes(id) ON DELETE CASCADE,
    matricula VARCHAR(15) UNIQUE NOT NULL,
    vin VARCHAR(17) UNIQUE NOT NULL,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    anio INTEGER NOT NULL,
    kilometraje INTEGER DEFAULT 0,
    fecha_alta TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    -- Restricciones para que no se pueda poner un año que no tiene sentido y para que los km de un coche sean positivos
    CONSTRAINT chk_anio_valido CHECK (anio >= 1985 AND anio < 2027),
    CONSTRAINT chk_kilometraje_positivo CHECK (kilometraje >= 0)
);

-- TABLA: USUARIOS
CREATE TABLE usuarios (
    id BIGSERIAL PRIMARY KEY,
    nickname VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- TABLA: ROLES
CREATE TABLE roles (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(50) UNIQUE NOT NULL
);

-- Insertar roles predefinidos
INSERT INTO roles (nombre) VALUES 
    ('ROLE_ADMIN'),
    ('ROLE_MECANICO'),
    ('ROLE_CLIENTE');

-- TABLA: USUARIOS_ROLES (Relación N:M)
CREATE TABLE usuarios_roles (
    id BIGSERIAL PRIMARY KEY,
    usuario_id BIGINT NOT NULL REFERENCES usuarios(id) ON DELETE CASCADE,
    rol_id BIGINT NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
    
    -- Restricción para evitar duplicados
    CONSTRAINT uk_usuario_rol UNIQUE (usuario_id, rol_id)
);

-- TABLA: SERVICIOS
CREATE TABLE servicios (
    id BIGSERIAL PRIMARY KEY,
    vehiculo_id BIGINT NOT NULL REFERENCES vehiculos(id) ON DELETE CASCADE,
    mecanico_id BIGINT NOT NULL REFERENCES usuarios(id),
    tipo_servicio VARCHAR(20) NOT NULL,
    descripcion TEXT NOT NULL,
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    horas_trabajadas DECIMAL(5,2) DEFAULT 0,
    tarifa_hora DECIMAL(8,2) NOT NULL DEFAULT 45.00,
    estado VARCHAR(30) NOT NULL DEFAULT 'PENDIENTE',
    total_mano_obra DECIMAL(10,2) GENERATED ALWAYS AS (horas_trabajadas * tarifa_hora) STORED,
    
    -- Restricciones para que las horas trabajadas y la tarifa se numero positivo y los tipos y estado de un servicio encajen con los indicados
    CONSTRAINT chk_horas_trabajadas CHECK (horas_trabajadas >= 0),
    CONSTRAINT chk_tarifa_hora CHECK (tarifa_hora > 0),
    CONSTRAINT chk_tipo_servicio CHECK (tipo_servicio IN ('REVISION', 'REPARACION', 'ITV')),
    CONSTRAINT chk_estado_servicio CHECK (estado IN ('PENDIENTE', 'EN_PROCESO', 'COMPLETADO', 'FACTURADO'))
);