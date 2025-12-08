-- Script de base de datos para el sistema de seguridad
-- Ejecutar en PostgreSQL

-- Crear base de datos
CREATE DATABASE seguridad;

-- Conectar a la base de datos
\c seguridad

-- Tabla de roles
CREATE TABLE roles (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

-- Tabla de usuarios
CREATE TABLE usuarios (
    id BIGSERIAL PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    habilitado BOOLEAN DEFAULT TRUE
);

-- Tabla intermedia para la relación muchos a muchos entre usuarios y roles
CREATE TABLE roles_usuarios (
    usuario_id BIGINT NOT NULL,
    rol_id BIGINT NOT NULL,
    PRIMARY KEY (usuario_id, rol_id),
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (rol_id) REFERENCES roles(id) ON DELETE CASCADE
);

-- Tabla de empleados
CREATE TABLE empleados (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100),
    documento VARCHAR(20) UNIQUE,
    cargo VARCHAR(50),
    telefono VARCHAR(20),
    email VARCHAR(100)
);

-- Insertar roles
INSERT INTO roles (nombre) VALUES 
    ('ROLE_ADMIN'),
    ('ROLE_USER'),
    ('ROLE_SUPERVISOR');

-- Insertar usuarios (contraseñas sin encriptar, la aplicación las encriptará en el primer inicio)
INSERT INTO usuarios (usuario, contrasena, habilitado) VALUES 
    ('admin', 'admin123', TRUE),
    ('usuario1', 'user123', TRUE),
    ('usuario2', 'pass456', TRUE);

-- Asignar roles a usuarios
-- Admin tiene rol ADMIN
INSERT INTO roles_usuarios (usuario_id, rol_id) VALUES 
    (1, 1);

-- Usuario1 tiene rol USER
INSERT INTO roles_usuarios (usuario_id, rol_id) VALUES 
    (2, 2);

-- Usuario2 tiene rol SUPERVISOR
INSERT INTO roles_usuarios (usuario_id, rol_id) VALUES 
    (3, 3);

-- Insertar datos de ejemplo en empleados
INSERT INTO empleados (nombre, apellido, documento, cargo, telefono, email) VALUES 
    ('Juan', 'Pérez', '12345678', 'Desarrollador Senior', '555-0001', 'juan.perez@empresa.com'),
    ('María', 'García', '87654321', 'Analista de Sistemas', '555-0002', 'maria.garcia@empresa.com'),
    ('Carlos', 'López', '11223344', 'Gerente de Proyectos', '555-0003', 'carlos.lopez@empresa.com');

-- Verificar datos
SELECT * FROM roles;
SELECT * FROM usuarios;
SELECT * FROM roles_usuarios;
SELECT * FROM empleados;
