CREATE DATABASE tekumaid;
USE tekumaid;
CREATE TABLE Producto(
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    marca VARCHAR(50) NOT NULL,
    precio INT NOT NULL,
    stock INT NOT NULL,
    tipo VARCHAR(10) NOT NULL,   
    socket VARCHAR(20) NULL,     -- CPU
    vram INT NULL,               -- GPU
    chipset VARCHAR(20) NULL,    -- MoBo
    gb INT NULL                  -- RAM
);

CREATE TABLE Usuario(
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(50) NOT NULL,
    PASSWORD VARCHAR(100) NOT NULL
);
    
INSERT INTO Producto (nombre, marca, precio, stock, tipo, socket) VALUES
('Ryzen 5 5600', 'AMD', 120000, 10, 'CPU', 'AM4');

INSERT INTO Producto (nombre, marca, precio, stock, tipo, vram) VALUES
('RTX 3060', 'NVIDIA', 280000, 5, 'GPU', 12);

INSERT INTO Producto (nombre, marca, precio, stock, tipo, chipset) VALUES
('B550M', 'Gigabyte', 90000, 8, 'MoBo', 'B550');

INSERT INTO Producto (nombre, marca, precio, stock, tipo, gb) VALUES
('Fury Beast', 'Kingston', 45000, 20, 'RAM', 16);

INSERT INTO Usuario(nombre, PASSWORD) VALUES ('teku', 'maid');

SELECT * FROM Producto;

SELECT * FROM Usuario;
