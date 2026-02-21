-- SCRIPT INSERT
-- ASIGNATURA: DWES - 2ºDAW 
-- TEMATICA: Taller Mecánico
-- HECHO POR: Yordan Radkov

-- BORRAR DATOS EXISTENTES
TRUNCATE TABLE servicios, vehiculos, clientes, usuarios_roles, usuarios RESTART IDENTITY CASCADE;

-- 1. CLIENTES (10)
INSERT INTO clientes (nombre, apellidos, dni, email, telefono, direccion) VALUES
('Yordan', 'Radkov Ivanov', '12345678A', 'yordan.radkov@email.com', '666777888', 'Calle Mayor 123, Madrid'),
('Moha', 'El Amrani Benítez', '23456789B', 'moha.elamrani@email.com', '677888999', 'Avenida Libertad 45, Barcelona'),
('Lluis', 'Vidal Corbera', '34567890C', 'lluis.vidal@email.com', '688999000', 'Plaza España 7, Valencia'),
('Helena', 'Sousa Ferreira', '45678901D', 'helena.sousa@email.com', '699000111', 'Calle Real 89, Sevilla'),
('Jorge', 'Navarro Castillo', '56789012E', 'jorge.navarro@email.com', '600111222', 'Paseo Marítimo 12, Málaga'),
('Patryk', 'Kowalski Nowak', '67890123F', 'patryk.kowalski@email.com', '611222333', 'Calle Sol 34, Granada'),
('Richart', 'Dubois Laurent', '78901234G', 'richart.dubois@email.com', '622333444', 'Avenida Constitución 56, Bilbao'),
('Carmen', 'Jiménez Moreno', '89012345H', 'carmen.jimenez@email.com', '633444555', 'Calle Luna 78, Zaragoza'),
('Roberto', 'Álvarez Castro', '90123456J', 'roberto.alvarez@email.com', '644555666', 'Plaza Mayor 90, Valladolid'),
('Isabel', 'Romero Ortega', '01234567K', 'isabel.romero@email.com', '655666777', 'Calle Norte 23, Murcia');

-- 2. VEHICULOS (15) Aquí he puesto 2 tipos de matrícula, como en la vida real.
-- Coche mas nuevos con matricula en formato 1234 ABC
INSERT INTO vehiculos (cliente_id, matricula, vin, marca, modelo, anio, kilometraje) VALUES
(1, '1234BBC', '1HGBH41JXMN109186', 'Toyota', 'Corolla', 2020, 45000),
(2, '5678FGH', '2HGFG12887H512345', 'Honda', 'Civic', 2019, 62000),
(3, '9012KLM', '3FADP4EJ3DM123456', 'Ford', 'Focus', 2021, 28000),
(4, '3456NPR', '4T1BF1FK5CU123456', 'Seat', 'León', 2022, 15000),
(5, '7890STW', '5FNRL5H40BB012345', 'Volkswagen', 'Golf', 2023, 8500),
(6, '2468XYZ', '6GKFLRE34DA123456', 'Renault', 'Megane', 2018, 85000),
(7, '1357BCD', '7FARW2H59DE123456', 'Peugeot', '308', 2020, 52000),
(8, '9753FGJ', '8WDDZF4JBGW123456', 'Audi', 'A3', 2021, 38000);

-- Coches viejos de antes de los 2000 con matricula enformato M 1234 AB
INSERT INTO vehiculos (cliente_id, matricula, vin, marca, modelo, anio, kilometraje) VALUES
(8, 'M 1234 AB', '9BWHE41J614012345', 'Opel', 'Astra', 1998, 245000),
(9, 'B 5678 CD', '1GCEC14W0RZ123456', 'Volkswagen', 'Polo', 1996, 312000),
(10, 'VA 9012 FG', '2FABP71W6TX123456', 'Ford', 'Fiesta', 1999, 198000),
(1, 'BI 3456 H', '3N1AB7AP2DL123456', 'Seat', 'Ibiza', 1997, 276000),
(2, 'SE 7890 JK', '4S4BRBAC5D3123456', 'Renault', 'Clio', 1995, 289000),
(3, 'MA 2468 L', '5TDBY5G15FS123456', 'Citroën', 'Saxo', 1998, 234000),
(4, 'GR 1357 MN', '6T1BF1FK8DU123456', 'Peugeot', '205', 1994, 301000);

-- 3. USUARIOS (5) Aquí como tenemos el bcrypt hace falta meter la contraseña cifrada y por eso he elegido poner la misma para todos, para no marear
-- Para estos datos de prueba, pongo la contraseña "password123" para todos los usuarios.
-- En BCrypt "password123" equivale a -> $2a$10$aUkmkaEK5gPWW3jBTda.zOT7JZjyBUDLKNfQ2ygfQyvhjmSEuoTUe
INSERT INTO usuarios (nickname, password, email, activo) VALUES
('admin', '$2a$10$aUkmkaEK5gPWW3jBTda.zOT7JZjyBUDLKNfQ2ygfQyvhjmSEuoTUe', 'admin@taller.com', TRUE),
('pedro_mecanico', '$2a$10$aUkmkaEK5gPWW3jBTda.zOT7JZjyBUDLKNfQ2ygfQyvhjmSEuoTUe', 'pedro.lopez@taller.com', TRUE),
('javier_mecanico', '$2a$10$aUkmkaEK5gPWW3jBTda.zOT7JZjyBUDLKNfQ2ygfQyvhjmSEuoTUe', 'javier.martinez@taller.com', TRUE),
('antonio_mecanico', '$2a$10$aUkmkaEK5gPWW3jBTda.zOT7JZjyBUDLKNfQ2ygfQyvhjmSEuoTUe', 'antonio.garcia@taller.com', TRUE),
('yordan_cliente', '$2a$10$aUkmkaEK5gPWW3jBTda.zOT7JZjyBUDLKNfQ2ygfQyvhjmSEuoTUe', 'yordan.radkov@email.com', TRUE);

-- 4. USUARIOS_ROLES (5)
-- ROLE_ADMIN = 1, ROLE_MECANICO = 2, ROLE_CLIENTE = 3
INSERT INTO usuarios_roles (usuario_id, rol_id) VALUES
(1, 1),
(2, 2),
(3, 2),
(4, 2),
(5, 3);

-- 5. SERVICIOS (10)
INSERT INTO servicios (vehiculo_id, mecanico_id, tipo_servicio, descripcion, fecha, horas_trabajadas, tarifa_hora, estado) VALUES
(1, 2, 'REPARACION', 'Cambio de pastillas de freno delanteras y revisión sistema de frenado', '2026-01-15 10:15:00', 2.25, 45.00, 'COMPLETADO'),
(2, 3, 'REVISION', 'Mantenimiento completo: cambio aceite, filtros, bujías y revisión general', '2026-01-18 09:45:00', 2.50, 45.00, 'COMPLETADO'),
(3, 4, 'REPARACION', 'Sustitución de relé de intermitentes y revisión sistema eléctrico', '2026-01-22 11:15:00', 1.50, 45.00, 'COMPLETADO'),
(4, 2, 'REVISION', 'Revisión de 15.000 km: aceite, filtros, frenos, neumáticos, luces', '2026-01-25 14:45:00', 1.75, 45.00, 'FACTURADO'),
(5, 3, 'REPARACION', 'Diagnóstico de ruido motor, revisión correa distribución y auxiliar', '2026-02-05 10:20:00', 3.00, 48.00, 'EN_PROCESO'),
(6, 4, 'REPARACION', 'Diagnóstico sistema eléctrico, revisión batería y alternador', '2026-02-06 15:15:00', 1.50, 45.00, 'EN_PROCESO'),
(7, 2, 'ITV', 'Revisión pre-ITV completa', '2026-02-08 09:00:00', 1.00, 40.00, 'COMPLETADO'),
(8, 3, 'REPARACION', 'Reparación abolladuras puerta trasera y repintado', '2026-02-09 11:30:00', 4.50, 50.00, 'EN_PROCESO'),
(9, 4, 'REVISION', 'Cambio de aceite y filtros', '2026-02-10 14:00:00', 0.75, 45.00, 'PENDIENTE'),
(10, 2, 'REPARACION', 'Cambio de 4 neumáticos + equilibrado + alineación', '2026-02-11 10:00:00', 2.00, 45.00, 'PENDIENTE');


