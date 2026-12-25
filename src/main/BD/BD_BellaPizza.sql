#Creación de la BD
CREATE DATABASE bella_pizza;

#Uso la BD creada anteriormente
USE bella_pizza;

#Creación de la tabla usuarios
CREATE TABLE usuarios (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    usuario VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    activo BOOLEAN DEFAULT TRUE
);

#Creación de la tabla pizzas
CREATE TABLE pizzas (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255),
    precio DECIMAL(8,2) NOT NULL,
    imagen VARCHAR(255),
    activa BOOLEAN DEFAULT TRUE
);

#Creación de la tabla pedidos
CREATE TABLE pedidos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_usuario INT NOT NULL REFERENCES usuarios(id),
    id_pizza INT NOT NULL REFERENCES pizzas(id),
    fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
    cantidad INT NOT NULL,
    precio DECIMAL(8,2) NOT NULL,
    importe DECIMAL(8,2) NOT NULL,
    estado VARCHAR(30) DEFAULT 'Pendiente'
);

#Creación del usuario propietario
INSERT INTO usuarios (nombre, usuario, email, password, tipo, activo)
VALUES ('David', 'dstAdmin', 'admin@bellapizza.com',
        'admin123', 'Propietario', TRUE);


#Inserto usuarios a mi bd
INSERT INTO usuarios (nombre, usuario, email, password, tipo, activo)
VALUES
('Carlos Rodríguez', 'carlosr', 'carlos@gmail.com', '1234', 'Cliente', TRUE),
('Lucía Fernández', 'luciaf', 'lucia@gmail.com', '1234', 'Cliente', TRUE),
('Marcos Pérez', 'marcosp', 'marcos@gmail.com', '1234', 'Cliente', TRUE),
('Ana López', 'anal', 'ana@gmail.com', '1234', 'Cliente', TRUE),
('Sergio Martínez', 'sergiom', 'sergio@gmail.com', '1234', 'Cliente', TRUE),
('Paula González', 'paulag', 'paula@gmail.com', '1234', 'Cliente', TRUE),
('Diego Sánchez', 'diegos', 'diego@gmail.com', '1234', 'Cliente', FALSE);


#Inserto las pizzas 
INSERT INTO pizzas (nombre, descripcion, precio, imagen, activa)
VALUES
('Margarita', 'Tomate, mozzarella y albahaca fresca', 8.50, 'margarita.png', TRUE),
('Carbonara', 'Nata, bacon, champiñones y mozzarella', 10.50, 'carbonara.png', TRUE),
('Cuatro Quesos', 'Mozzarella, gorgonzola, parmesano y emmental', 11.00, 'cuatro_quesos.png', TRUE),
('Barbacoa', 'Carne picada, bacon, salsa barbacoa y mozzarella', 12.00, 'barbacoa.png', TRUE),
('Pepperoni', 'Pepperoni, tomate y mozzarella', 10.00, 'pepperoni.png', TRUE),
('Vegetal', 'Pimiento, cebolla, champiñones, tomate y aceitunas', 9.50, 'vegetal.png', TRUE),
('Hawaiana', 'Jamón cocido, piña y mozzarella', 10.00, 'hawaiana.png', TRUE),
('Prosciutto', 'Jamón cocido, mozzarella y tomate', 9.00, 'prosciutto.png', TRUE),
('Diavola', 'Salami picante, guindilla, tomate y mozzarella', 11.50, 'diavola.png', TRUE),
('Trufada', 'Crema de trufa, champiñones y parmesano', 13.50, 'trufada.png', FALSE);


#Inserto pedidos
INSERT INTO pedidos (id_usuario, id_pizza, fecha, cantidad, precio, importe, estado)
VALUES
(6, 1, '2026-11-20 13:15:00', 2, 8.50, 17.00, 'Entregado'),
(7, 4, '2026-11-20 14:30:00', 1, 12.00, 12.00, 'Entregado'),
(8, 2, '2026-11-21 20:15:00', 2, 10.50, 21.00, 'Entregado'),
(9, 5, '2026-11-21 21:00:00', 1, 10.00, 10.00, 'Entregado'),
(10, 3, '2026-11-22 13:45:00', 3, 11.00, 33.00, 'Entregado'),
(11, 6, '2026-11-22 14:20:00', 1, 9.50, 9.50, 'Entregado'),
(6, 7, '2026-11-24 20:00:00', 2, 10.00, 20.00, 'Preparando'),
(7, 9, '2026-11-24 20:30:00', 1, 11.50, 11.50, 'Pendiente'),
(8, 1, '2026-11-25 13:00:00', 3, 8.50, 25.50, 'Entregado'),
(9, 8, '2026-11-25 14:15:00', 2, 9.00, 18.00, 'Pendiente'),
(10, 4, '2026-11-26 20:00:00', 1, 12.00, 12.00, 'Preparando'),
(11, 2, '2026-11-26 21:15:00', 2, 10.50, 21.00, 'Pendiente'),
(6, 5, '2026-11-27 12:30:00', 1, 10.00, 10.00, 'Pendiente'),
(7, 3, '2026-11-27 13:00:00', 2, 11.00, 22.00, 'Pendiente'),
(8, 6, '2026-11-27 13:45:00', 1, 9.50, 9.50, 'Pendiente');

select * from usuarios;
select * from pedidos;
select * from pizzas;


