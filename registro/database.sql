CREATE DATABASE IF NOT EXISTS gimnasio_db;
USE gimnasio_db;

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    rut VARCHAR(20) NOT NULL UNIQUE,
    edad INT NOT NULL,
    telefono VARCHAR(20),
    contrasena VARCHAR(255) NOT NULL,
    plan ENUM('basico', 'premium', 'vip') NOT NULL,
    descrip TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Usuario administrador por defecto (opcional)
-- Rut: 1-9, Contraseña: admin
INSERT INTO usuarios (nombre, apellido, rut, edad, telefono, contrasena, plan, descrip)
VALUES ('Admin', 'Sistema', '1-9', 30, '00000000', 'admin', 'vip', 'Administrador del sistema');

