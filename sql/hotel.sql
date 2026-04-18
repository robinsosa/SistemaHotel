-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 09-04-2026 a las 07:41:38
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `hotel`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `clientes`
--

CREATE TABLE `clientes` (
  `id` int(11) NOT NULL,
  `id_usuario` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `apellido` varchar(100) NOT NULL,
  `dni` varchar(8) NOT NULL,
  `telefono` varchar(9) NOT NULL,
  `correo` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `clientes`
--

INSERT INTO `clientes` (`id`, `id_usuario`, `nombre`, `apellido`, `dni`, `telefono`, `correo`) VALUES
(1, 3, 'Jerson', 'Pasache', '69854712', '963258741', 'JersonPasache658@gmail.com'),
(2, 2, 'Diana', 'Flores', '20000001', '900000004', 'diana@gmail.com'),
(3, 2, 'Eduardo', 'Mora', '20000002', '900000005', 'eduardo@gmail.com'),
(4, 2, 'Fernanda', 'Ruiz', '20000003', '900000006', 'fernanda@gmail.com'),
(5, 2, 'Gustavo', 'Peña', '20000004', '900000007', 'gustavo@gmail.com'),
(6, 3, 'Hilda', 'Torres', '30000001', '911110008', 'hilda@gmail.com'),
(8, 3, 'Jimena', 'Cruz', '30000003', '900000010', 'jimena@gmail.com'),
(10, 4, 'Laura', 'Mendez', '40000002', '900000012', 'laura@gmail.com'),
(11, 4, 'Miguel', 'Salas', '40000003', '900000013', 'miguel@gmail.com'),
(12, 4, 'Natalia', 'Rojas', '40000004', '900000014', 'natalia@gmail.com'),
(13, 5, 'Oscar', 'Vargas', '50000001', '900000015', 'oscar@gmail.com'),
(14, 5, 'Patricia', 'Reyes', '50000002', '900000016', 'patricia@gmail.com'),
(15, 5, 'Rodrigo', 'Paredes', '50000003', '900000017', 'rodrigo@gmail.com'),
(16, 6, 'Sandra', 'Campos', '60000001', '900000018', 'sandra@gmail.com'),
(17, 6, 'Tomas', 'Herrera', '60000002', '900000019', 'tomas@gmail.com'),
(18, 6, 'Ursula', 'Diaz', '60000003', '900000020', 'ursula@gmail.com'),
(19, 6, 'Victor', 'Medina', '60000004', '900000021', 'victor@gmail.com'),
(20, 7, 'Wendy', 'Aguirre', '70000001', '900000022', 'wendy@gmail.com'),
(21, 7, 'Xavier', 'Fuentes', '70000002', '900000023', 'xavier@gmail.com'),
(22, 7, 'Yasmin', 'Ibarra', '70000003', '900000024', 'yasmin@gmail.com'),
(23, 3, 'Jesus', 'Santos', '87456921', '963874596', 'jesusdantos@gmail.com'),
(24, 5, 'Pablo', 'Castro', '63985669', '985874963', 'pablocastro989@gamil.com'),
(25, 5, 'Elmer', 'Sosa', '65896698', '963987496', 'Elmersosa@gmail.com'),
(26, 3, 'Kidd', 'keo', '02545892', '987896398', 'jorguevegas@gamil.com'),
(27, 3, 'Jorgue', 'vegas', '02587496', '986592469', 'jorguevegas@gamil.com'),
(28, 7, 'Allex', 'Flores', '65893256', '987456963', 'allexflores@gmail.com'),
(29, 4, 'sandy', 'sanhez', '62874562', '987456321', 'sandy@gamil.com'),
(30, 3, 'gio', 'santos', '69856985', '969858965', 'gillosantos@gamil.com');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `habitaciones`
--

CREATE TABLE `habitaciones` (
  `id` int(11) NOT NULL,
  `tipo` varchar(50) NOT NULL,
  `piso` int(11) NOT NULL,
  `numero` int(11) NOT NULL,
  `estado` varchar(20) DEFAULT 'disponible'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `habitaciones`
--

INSERT INTO `habitaciones` (`id`, `tipo`, `piso`, `numero`, `estado`) VALUES
(1, 'Simple', 1, 101, 'disponible'),
(2, 'Doble', 2, 201, 'disponible'),
(3, 'simple', 1, 1, 'ocupada'),
(4, 'Simple', 1, 102, 'ocupada'),
(5, 'Doble', 2, 202, 'ocupada'),
(6, 'Suite', 3, 301, 'ocupada'),
(7, 'Simple', 1, 103, 'ocupada'),
(8, 'Doble', 2, 203, 'ocupada'),
(9, 'Suite', 3, 302, 'disponible'),
(10, 'Simple', 1, 104, 'ocupada'),
(11, 'Doble', 2, 204, 'disponible'),
(12, 'Suite', 3, 303, 'ocupada'),
(13, 'Simple', 1, 105, 'ocupada'),
(14, 'Doble', 2, 205, 'ocupada'),
(15, 'Suite', 3, 304, 'ocupada'),
(16, 'Simple', 1, 106, 'ocupada'),
(17, 'Doble', 2, 206, 'ocupada'),
(18, 'Suite', 3, 305, 'ocupada'),
(19, 'Simple', 1, 107, 'ocupada'),
(20, 'Doble', 2, 207, 'ocupada'),
(21, 'Suite', 3, 306, 'ocupada'),
(22, 'Simple', 1, 108, 'ocupada'),
(23, 'Doble', 2, 208, 'ocupada'),
(24, 'Suite', 3, 307, 'ocupada'),
(25, 'simple', 1, 4, 'ocupada'),
(26, 'Doble', 1, 8, 'ocupada'),
(27, 'simple', 2, 11, 'ocupada'),
(28, 'simple', 1, 9, 'ocupada'),
(32, 'simple', 2, 16, 'ocupada'),
(33, 'doble', 2, 18, 'ocupada'),
(35, 'simple', 2, 14, 'ocupada'),
(36, 'simple', 2, 98, 'ocupada');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pagos`
--

CREATE TABLE `pagos` (
  `id` int(11) NOT NULL,
  `id_reserva` int(11) NOT NULL,
  `tipo` varchar(50) NOT NULL,
  `fecha` date NOT NULL,
  `monto` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `pagos`
--

INSERT INTO `pagos` (`id`, `id_reserva`, `tipo`, `fecha`, `monto`) VALUES
(1, 1, 'YAPE', '2026-04-02', 240.00),
(2, 2, 'efectivo', '2026-04-02', 360.00),
(3, 3, 'tarjeta', '2026-04-03', 360.00),
(4, 4, 'transferencia', '2026-04-04', 360.00),
(5, 5, 'efectivo', '2026-04-05', 360.00),
(6, 6, 'tarjeta', '2026-04-03', 360.00),
(8, 8, 'Efectivo', '2026-04-05', 360.00),
(10, 10, 'tarjeta', '2026-04-05', 360.00),
(11, 11, 'transferencia', '2026-04-06', 360.00),
(12, 12, 'efectivo', '2026-04-07', 360.00),
(13, 13, 'tarjeta', '2026-04-05', 360.00),
(14, 14, 'efectivo', '2026-04-06', 360.00),
(15, 15, 'transferencia', '2026-04-07', 360.00),
(16, 16, 'efectivo', '2026-04-06', 360.00),
(17, 17, 'tarjeta', '2026-04-07', 360.00),
(18, 18, 'transferencia', '2026-04-08', 360.00),
(19, 19, 'efectivo', '2026-04-09', 360.00),
(20, 20, 'tarjeta', '2026-04-07', 360.00),
(21, 21, 'efectivo', '2026-04-08', 360.00),
(22, 22, 'transferencia', '2026-04-09', 360.00),
(23, 23, 'YAPE', '2026-04-04', 360.00),
(24, 24, 'BBVA', '2026-04-05', 480.00),
(25, 25, 'YAPE', '2026-04-05', 720.00),
(26, 26, 'Efectivo', '2026-04-05', 600.00),
(27, 27, 'YAPE', '2026-04-05', 600.00),
(28, 28, 'BBVA', '2026-04-05', 120.00),
(29, 29, 'BBVA', '2026-04-06', 120.00),
(30, 30, 'Tarjeta', '2026-04-09', 120.00);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `reservas`
--

CREATE TABLE `reservas` (
  `id` int(11) NOT NULL,
  `id_cliente` int(11) NOT NULL,
  `id_habitacion` int(11) NOT NULL,
  `fecha_reserva` date NOT NULL,
  `fecha_ingreso` date NOT NULL,
  `fecha_salida` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `reservas`
--

INSERT INTO `reservas` (`id`, `id_cliente`, `id_habitacion`, `fecha_reserva`, `fecha_ingreso`, `fecha_salida`) VALUES
(1, 1, 3, '2026-04-02', '2026-04-03', '2026-04-05'),
(2, 2, 4, '2026-04-01', '2026-04-02', '2026-04-05'),
(3, 3, 5, '2026-04-01', '2026-04-03', '2026-04-06'),
(4, 4, 6, '2026-04-01', '2026-04-04', '2026-04-07'),
(5, 5, 7, '2026-04-01', '2026-04-05', '2026-04-08'),
(6, 6, 8, '2026-04-02', '2026-04-03', '2026-04-06'),
(8, 8, 10, '2026-04-02', '2026-04-05', '2026-04-08'),
(10, 10, 12, '2026-04-03', '2026-04-05', '2026-04-10'),
(11, 11, 13, '2026-04-03', '2026-04-06', '2026-04-09'),
(12, 12, 14, '2026-04-03', '2026-04-07', '2026-04-10'),
(13, 13, 15, '2026-04-04', '2026-04-05', '2026-04-08'),
(14, 14, 16, '2026-04-04', '2026-04-06', '2026-04-09'),
(15, 15, 17, '2026-04-04', '2026-04-07', '2026-04-10'),
(16, 16, 18, '2026-04-05', '2026-04-06', '2026-04-09'),
(17, 17, 19, '2026-04-05', '2026-04-07', '2026-04-10'),
(18, 18, 20, '2026-04-05', '2026-04-08', '2026-04-11'),
(19, 19, 21, '2026-04-05', '2026-04-09', '2026-04-12'),
(20, 20, 22, '2026-04-06', '2026-04-07', '2026-04-10'),
(21, 21, 23, '2026-04-06', '2026-04-08', '2026-04-11'),
(22, 22, 24, '2026-04-06', '2026-04-09', '2026-04-12'),
(23, 23, 25, '2026-04-04', '2026-04-05', '2026-04-08'),
(24, 24, 26, '2026-04-05', '2026-04-06', '2026-04-10'),
(25, 25, 27, '2026-04-05', '2026-04-06', '2026-04-12'),
(26, 26, 28, '2026-04-05', '2026-04-06', '2026-04-11'),
(27, 27, 32, '2026-04-05', '2026-04-06', '2026-04-11'),
(28, 28, 33, '2026-04-05', '2026-04-06', '2026-04-07'),
(29, 29, 35, '2026-04-06', '2026-04-06', '2026-04-07'),
(30, 30, 36, '2026-04-09', '2026-04-10', '2026-04-11');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuarios`
--

CREATE TABLE `usuarios` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `usuario` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL,
  `cargo` varchar(50) NOT NULL,
  `estado` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `usuarios`
--

INSERT INTO `usuarios` (`id`, `nombre`, `usuario`, `password`, `cargo`, `estado`) VALUES
(1, 'Robin Admin', 'admin', 'admin123', 'admin', 1),
(2, 'Jose Guillermo', 'empleado1', 'jose123', 'gerente', 1),
(3, 'Julio', 'yulion', 'yulion123', 'empleado', 1),
(4, 'Enzo Martínez', 'enzo', 'enzo123', 'empleado', 1),
(5, 'Lenna Castillo', 'lenna', 'lenna123', 'empleado', 1),
(6, 'Piero Sánchez', 'piero', 'piero123', 'empleado', 1),
(7, 'Franklin Torres', 'franklin', 'franklin123', 'empleado', 1);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `clientes`
--
ALTER TABLE `clientes`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `dni` (`dni`),
  ADD KEY `id_usuario` (`id_usuario`);

--
-- Indices de la tabla `habitaciones`
--
ALTER TABLE `habitaciones`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `numero` (`numero`);

--
-- Indices de la tabla `pagos`
--
ALTER TABLE `pagos`
  ADD PRIMARY KEY (`id`),
  ADD KEY `id_reserva` (`id_reserva`);

--
-- Indices de la tabla `reservas`
--
ALTER TABLE `reservas`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `reserva_unica` (`id_habitacion`,`fecha_ingreso`,`fecha_salida`),
  ADD KEY `id_cliente` (`id_cliente`);

--
-- Indices de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `usuario` (`usuario`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `clientes`
--
ALTER TABLE `clientes`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=31;

--
-- AUTO_INCREMENT de la tabla `habitaciones`
--
ALTER TABLE `habitaciones`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=37;

--
-- AUTO_INCREMENT de la tabla `pagos`
--
ALTER TABLE `pagos`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=31;

--
-- AUTO_INCREMENT de la tabla `reservas`
--
ALTER TABLE `reservas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=31;

--
-- AUTO_INCREMENT de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `clientes`
--
ALTER TABLE `clientes`
  ADD CONSTRAINT `clientes_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id`);

--
-- Filtros para la tabla `pagos`
--
ALTER TABLE `pagos`
  ADD CONSTRAINT `pagos_ibfk_1` FOREIGN KEY (`id_reserva`) REFERENCES `reservas` (`id`);

--
-- Filtros para la tabla `reservas`
--
ALTER TABLE `reservas`
  ADD CONSTRAINT `reservas_ibfk_1` FOREIGN KEY (`id_cliente`) REFERENCES `clientes` (`id`),
  ADD CONSTRAINT `reservas_ibfk_2` FOREIGN KEY (`id_habitacion`) REFERENCES `habitaciones` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
