-- Database: streamflix_db

-- DROP DATABASE IF EXISTS streamflix_db;

CREATE DATABASE streamflix_db
    WITH
    OWNER = postgres
    ENCODING = 'UTF8'
    LC_COLLATE = 'Spanish_Peru.1252'
    LC_CTYPE = 'Spanish_Peru.1252'
    LOCALE_PROVIDER = 'libc'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1
    IS_TEMPLATE = False;
    
    
    
CREATE TABLE Peliculas (
    pelicula_id SERIAL PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    genero VARCHAR(100),           -- Característica clave para el Árbol de Decisión
    ano_lanzamiento INT,           -- Otra característica para futura expansión de IA
    director VARCHAR(255)
);


CREATE TABLE Usuarios (
    usuario_id SERIAL PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    preferencia_genero VARCHAR(100) -- Característica clave para la comparación en Java
);

CREATE TABLE Ratings (
    rating_id SERIAL PRIMARY KEY,
    usuario_id INT REFERENCES Usuarios(usuario_id), -- Clave Foránea a Usuarios
    pelicula_id INT REFERENCES Peliculas(pelicula_id), -- Clave Foránea a Peliculas
    calificacion NUMERIC(2, 1) NOT NULL,            -- Calificación de 1.0 a 5.0
    fecha_visualizacion DATE,
    -- Asegura que un usuario solo califique una película una vez
    CONSTRAINT unique_rating UNIQUE (usuario_id, pelicula_id)
);

INSERT INTO Peliculas (titulo, genero, ano_lanzamiento, director) VALUES
('El Código del Infinito', 'Ciencia Ficción', 2023, 'Ana Ruiz'), -- ID 1 (CF)
('Susurros del Tiempo', 'Drama', 2022, 'Carlos Soto'),          -- ID 2 (Drama)
('La Gran Estafa', 'Comedia', 2021, 'Elena García'),            -- ID 3 (Comedia)
('Odisea Espacial', 'Ciencia Ficción', 2024, 'Ana Ruiz'),       -- ID 4 (CF)
('Crimen en la Noche', 'Misterio', 2023, 'Jorge Vidal');        -- ID 5 (Misterio)


INSERT INTO Usuarios (nombre, preferencia_genero) VALUES
('UserA', 'Ciencia Ficción'),  -- ID 1 (El usuario que usaremos en el Servlet)
('UserB', 'Drama'),           -- ID 2
('UserC', 'Comedia'),         -- ID 3
('UserD', 'Ciencia Ficción');  -- ID 4 (Similitud con UserA para Filtrado Colaborativo)


INSERT INTO Ratings (usuario_id, pelicula_id, calificacion, fecha_visualizacion) VALUES
(1, 1, 5.0, '2025-01-10'), -- UserA (CF) ama la peli de CF (ID 1)
(1, 4, 4.5, '2025-01-20'), -- UserA (CF) ama otra peli de CF (ID 4)
(2, 2, 4.8, '2025-02-05'), -- UserB (Drama) ama la peli de Drama (ID 2)
(3, 3, 4.0, '2025-02-15'), -- UserC (Comedia) le gusta la peli de Comedia (ID 3)
(4, 1, 4.2, '2025-03-01'), -- UserD (CF) también le gusta la peli de CF (ID 1)
(4, 2, 2.0, '2025-03-10'); -- UserD (CF) NO le gusta la peli de Drama (ID 2)