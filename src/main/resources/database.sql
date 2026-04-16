-- Crear la base de datos
CREATE DATABASE personajes_db;

-- Usar la base de datos
USE personajes_db;

-- Crear la tabla
CREATE TABLE personajes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    identificacion VARCHAR(50) UNIQUE,
    imagen LONGBLOB,           -- aquí se guarda el archivo
    imagen_tipo VARCHAR(50),   -- image/png, image/jpeg
    rol VARCHAR(100),
    descripcion TEXT,
    fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP
);