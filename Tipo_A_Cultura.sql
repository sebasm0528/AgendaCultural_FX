-- Práctica tipo A: Agenda de eventos culturales
-- Ejecutar una vez en MySQL 8.0.16+; no borra bases ni tablas existentes.
CREATE DATABASE IF NOT EXISTS repaso_cultura CHARACTER SET utf8mb4;
USE repaso_cultura;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    password CHAR(64) NOT NULL
);

CREATE TABLE eventos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(80) NOT NULL,
    lugar VARCHAR(100) NOT NULL,
    aforo INT NOT NULL CHECK (aforo BETWEEN 1 AND 500),
    categoria VARCHAR(20) NOT NULL
        CHECK (categoria IN ('Música', 'Teatro', 'Exposición'))
);

-- Credenciales ficticias para práctica local. No usar SHA2 sin sal en producción.
INSERT INTO usuarios (usuario, password) VALUES
    ('cultura', SHA2('cultura123', 256)),
    ('agenda', SHA2('agenda123', 256));

INSERT INTO eventos (titulo, lugar, aforo, categoria) VALUES
    ('Concierto de cuerdas', 'Sala Norte', 120, 'Música'),
    ('Noche de teatro', 'Teatro Central', 80, 'Teatro'),
    ('Muestra de fotografía', 'Galería Azul', 50, 'Exposición'),
    ('Recital de piano', 'Auditorio Sur', 100, 'Música'),
    ('Escena abierta', 'Sala Principal', 60, 'Teatro');

SELECT id, usuario FROM usuarios;
SELECT * FROM eventos ORDER BY id;
