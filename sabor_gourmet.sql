-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: localhost
-- Tiempo de generación: 11-11-2025 a las 22:39:24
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
-- Base de datos: `sabor_gourmet`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `Bitacora`
--

CREATE TABLE `Bitacora` (
  `idBitacora` int(11) NOT NULL,
  `idUsuario` int(11) NOT NULL,
  `accion` varchar(255) NOT NULL,
  `fechaHora` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `Bitacora`
--

INSERT INTO `Bitacora` (`idBitacora`, `idUsuario`, `accion`, `fechaHora`) VALUES
(1, 1, 'Administrador creó un nuevo usuario', '2025-11-11 00:02:42'),
(2, 2, 'Mozo registró un pedido', '2025-11-11 00:02:42'),
(3, 3, 'Cajero generó una factura', '2025-11-11 00:02:42'),
(4, 4, 'Cocinero marcó pedido como servido', '2025-11-11 00:02:42'),
(5, 5, 'Mozo actualizó estado de mesa', '2025-11-11 00:02:42');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `Cliente`
--

CREATE TABLE `Cliente` (
  `idCliente` int(11) NOT NULL,
  `dni` varchar(15) NOT NULL,
  `nombres` varchar(100) NOT NULL,
  `apellidos` varchar(100) NOT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `correo` varchar(100) DEFAULT NULL,
  `estado` enum('activo','inactivo') DEFAULT 'activo'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `Cliente`
--

INSERT INTO `Cliente` (`idCliente`, `dni`, `nombres`, `apellidos`, `telefono`, `correo`, `estado`) VALUES
(1, '74582136', 'Juan', 'Pérez Gómez', '999123456', 'juanperez@gmail.com', 'activo'),
(2, '76325498', 'María', 'López Ruiz', '987456321', 'marialopez@gmail.com', 'activo'),
(3, '73214587', 'Carlos', 'Torres Vega', '956789123', 'carltv@gmail.com', 'activo'),
(4, '71598234', 'Ana', 'Castro Díaz', '945678234', 'anacastro@gmail.com', 'activo'),
(5, '72634590', 'Luis', 'Fernández Ríos', '954321678', 'luisfr@gmail.com', 'activo');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `Compra`
--

CREATE TABLE `Compra` (
  `idCompra` int(11) NOT NULL,
  `idProveedor` int(11) NOT NULL,
  `fechaCompra` datetime DEFAULT current_timestamp(),
  `total` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `Compra`
--

INSERT INTO `Compra` (`idCompra`, `idProveedor`, `fechaCompra`, `total`) VALUES
(1, 1, '2025-11-11 00:02:42', 400.00),
(2, 2, '2025-11-11 00:02:42', 500.00),
(3, 3, '2025-11-11 00:02:42', 300.00),
(4, 4, '2025-11-11 00:02:42', 350.00),
(5, 5, '2025-11-11 00:02:42', 450.00);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `DetalleCompra`
--

CREATE TABLE `DetalleCompra` (
  `idDetalleCompra` int(11) NOT NULL,
  `idCompra` int(11) NOT NULL,
  `idInsumo` int(11) NOT NULL,
  `cantidad` decimal(10,2) NOT NULL,
  `precioUnitario` decimal(10,2) NOT NULL,
  `subtotal` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `DetalleCompra`
--

INSERT INTO `DetalleCompra` (`idDetalleCompra`, `idCompra`, `idInsumo`, `cantidad`, `precioUnitario`, `subtotal`) VALUES
(1, 1, 1, 10.00, 20.00, 200.00),
(2, 2, 2, 10.00, 25.00, 250.00),
(3, 3, 3, 20.00, 5.00, 100.00),
(4, 4, 5, 10.00, 8.00, 80.00),
(5, 5, 4, 15.00, 6.00, 90.00);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `DetalleFactura`
--

CREATE TABLE `DetalleFactura` (
  `idDetalleFactura` int(11) NOT NULL,
  `idFactura` int(11) NOT NULL,
  `concepto` varchar(100) NOT NULL,
  `monto` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `DetalleFactura`
--

INSERT INTO `DetalleFactura` (`idDetalleFactura`, `idFactura`, `concepto`, `monto`) VALUES
(1, 1, 'Consumo mesa 2', 51.00),
(2, 2, 'Consumo mesa 3', 25.00),
(3, 3, 'Consumo mesa 1', 32.00),
(4, 4, 'Consumo mesa 5', 30.00),
(5, 5, 'Consumo mesa 1', 40.00);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `DetallePedido`
--

CREATE TABLE `DetallePedido` (
  `idDetallePedido` int(11) NOT NULL,
  `idPedido` int(11) NOT NULL,
  `idPlato` int(11) NOT NULL,
  `cantidad` int(11) NOT NULL,
  `subtotal` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `DetallePedido`
--

INSERT INTO `DetallePedido` (`idDetallePedido`, `idPedido`, `idPlato`, `cantidad`, `subtotal`) VALUES
(1, 1, 2, 1, 35.00),
(2, 1, 5, 2, 16.00),
(3, 2, 1, 1, 25.00),
(4, 3, 3, 1, 32.00),
(5, 4, 4, 2, 30.00);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `Factura`
--

CREATE TABLE `Factura` (
  `idFactura` int(11) NOT NULL,
  `idPedido` int(11) NOT NULL,
  `fechaEmision` datetime DEFAULT current_timestamp(),
  `total` decimal(10,2) NOT NULL,
  `metodoPago` enum('efectivo','tarjeta','yape') DEFAULT 'efectivo',
  `estado` enum('pendiente','pagado') DEFAULT 'pendiente'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `Factura`
--

INSERT INTO `Factura` (`idFactura`, `idPedido`, `fechaEmision`, `total`, `metodoPago`, `estado`) VALUES
(1, 1, '2025-11-11 00:02:42', 51.00, 'efectivo', 'pagado'),
(2, 2, '2025-11-11 00:02:42', 25.00, 'tarjeta', 'pendiente'),
(3, 3, '2025-11-11 00:02:42', 32.00, 'yape', 'pagado'),
(4, 4, '2025-11-11 00:02:42', 30.00, 'efectivo', 'pagado'),
(5, 5, '2025-11-11 00:02:42', 40.00, 'tarjeta', 'pendiente');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `Insumo`
--

CREATE TABLE `Insumo` (
  `idInsumo` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `unidadMedida` varchar(50) DEFAULT NULL,
  `stock` decimal(10,2) DEFAULT 0.00,
  `stockMinimo` decimal(10,2) DEFAULT 0.00,
  `precioCompra` decimal(10,2) DEFAULT 0.00,
  `estado` enum('activo','inactivo') DEFAULT 'activo'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `Insumo`
--

INSERT INTO `Insumo` (`idInsumo`, `nombre`, `unidadMedida`, `stock`, `stockMinimo`, `precioCompra`, `estado`) VALUES
(1, 'Pescado', 'kg', 50.00, 10.00, 20.00, 'activo'),
(2, 'Carne de res', 'kg', 40.00, 10.00, 25.00, 'activo'),
(3, 'Arroz', 'kg', 100.00, 20.00, 5.00, 'activo'),
(4, 'Limón', 'kg', 30.00, 5.00, 6.00, 'activo'),
(5, 'Leche evaporada', 'lt', 20.00, 5.00, 8.00, 'activo');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `Mesa`
--

CREATE TABLE `Mesa` (
  `idMesa` int(11) NOT NULL,
  `numero` int(11) NOT NULL,
  `capacidad` int(11) NOT NULL,
  `estado` enum('disponible','ocupada','reservada','mantenimiento') DEFAULT 'disponible'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `Mesa`
--

INSERT INTO `Mesa` (`idMesa`, `numero`, `capacidad`, `estado`) VALUES
(1, 1, 4, 'disponible'),
(2, 2, 2, 'ocupada'),
(3, 3, 6, 'reservada'),
(4, 4, 4, 'mantenimiento'),
(5, 5, 8, 'disponible');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `Pedido`
--

CREATE TABLE `Pedido` (
  `idPedido` int(11) NOT NULL,
  `idCliente` int(11) DEFAULT NULL,
  `idMesa` int(11) DEFAULT NULL,
  `fechaHora` datetime DEFAULT current_timestamp(),
  `estado` enum('pendiente','en preparación','servido','cerrado') DEFAULT 'pendiente'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `Pedido`
--

INSERT INTO `Pedido` (`idPedido`, `idCliente`, `idMesa`, `fechaHora`, `estado`) VALUES
(1, 1, 2, '2025-11-11 00:02:42', 'pendiente'),
(2, 2, 3, '2025-11-11 00:02:42', 'en preparación'),
(3, 3, 1, '2025-11-11 00:02:42', 'servido'),
(4, 4, 5, '2025-11-11 00:02:42', 'cerrado'),
(5, 5, 1, '2025-11-11 00:02:42', 'pendiente');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `Plato`
--

CREATE TABLE `Plato` (
  `idPlato` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `tipo` enum('entrada','fondo','postre','bebida') NOT NULL,
  `precio` decimal(10,2) NOT NULL,
  `descripcion` text DEFAULT NULL,
  `estado` enum('activo','inactivo') DEFAULT 'activo'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `Plato`
--

INSERT INTO `Plato` (`idPlato`, `nombre`, `tipo`, `precio`, `descripcion`, `estado`) VALUES
(1, 'Ceviche Clásico', 'entrada', 25.00, 'Pescado fresco con limón y cebolla morada', 'activo'),
(2, 'Lomo Saltado', 'fondo', 35.00, 'Clásico plato peruano con carne, papas y arroz', 'activo'),
(3, 'Arroz con Mariscos', 'fondo', 32.00, 'Arroz amarillo con variedad de mariscos', 'activo'),
(4, 'Suspiro Limeño', 'postre', 15.00, 'Postre tradicional con manjar y merengue', 'activo'),
(5, 'Chicha Morada', 'bebida', 8.00, 'Refresco tradicional peruano', 'activo');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `PlatoInsumo`
--

CREATE TABLE `PlatoInsumo` (
  `idPlatoInsumo` int(11) NOT NULL,
  `idPlato` int(11) NOT NULL,
  `idInsumo` int(11) NOT NULL,
  `cantidadUsada` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `PlatoInsumo`
--

INSERT INTO `PlatoInsumo` (`idPlatoInsumo`, `idPlato`, `idInsumo`, `cantidadUsada`) VALUES
(1, 1, 1, 0.20),
(2, 1, 4, 0.10),
(3, 2, 2, 0.25),
(4, 3, 3, 0.30),
(5, 4, 5, 0.15);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `Proveedor`
--

CREATE TABLE `Proveedor` (
  `idProveedor` int(11) NOT NULL,
  `ruc` varchar(20) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `correo` varchar(100) DEFAULT NULL,
  `direccion` varchar(200) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `Proveedor`
--

INSERT INTO `Proveedor` (`idProveedor`, `ruc`, `nombre`, `telefono`, `correo`, `direccion`) VALUES
(1, '20123456789', 'Pesquera del Mar SAC', '987654321', 'contacto@pesquera.com', 'Av. Mar 123, Lima'),
(2, '20567890123', 'Carnes Andinas EIRL', '912345678', 'ventas@carnesandinas.pe', 'Jr. Cusco 456, Arequipa'),
(3, '20987654321', 'Distribuidora El Grano', '934567890', 'info@elgrano.pe', 'Av. Grau 789, Trujillo'),
(4, '20876543210', 'Lácteos del Sur SAC', '945678901', 'ventas@lacteosdelsur.pe', 'Av. Industrial 321, Lima'),
(5, '20456789012', 'Frutas Tropicales SRL', '956789012', 'contacto@frutastropicales.pe', 'Calle Lima 987, Piura');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `Usuario`
--

CREATE TABLE `Usuario` (
  `idUsuario` int(11) NOT NULL,
  `nombreUsuario` varchar(50) NOT NULL,
  `contraseña` varchar(255) NOT NULL,
  `rol` enum('admin','mozo','cajero','cocinero') NOT NULL,
  `estado` enum('activo','inactivo') DEFAULT 'activo'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `Usuario`
--

INSERT INTO `Usuario` (`idUsuario`, `nombreUsuario`, `contraseña`, `rol`, `estado`) VALUES
(1, 'admin', 'admin123', 'admin', 'activo'),
(2, 'mozo1', 'mozo123', 'mozo', 'activo'),
(3, 'cajero1', 'cajero123', 'cajero', 'activo'),
(4, 'cocinero1', 'cocinero123', 'cocinero', 'activo'),
(5, 'mozo2', 'mozo321', 'mozo', 'activo');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `Bitacora`
--
ALTER TABLE `Bitacora`
  ADD PRIMARY KEY (`idBitacora`),
  ADD KEY `idUsuario` (`idUsuario`);

--
-- Indices de la tabla `Cliente`
--
ALTER TABLE `Cliente`
  ADD PRIMARY KEY (`idCliente`),
  ADD UNIQUE KEY `dni` (`dni`);

--
-- Indices de la tabla `Compra`
--
ALTER TABLE `Compra`
  ADD PRIMARY KEY (`idCompra`),
  ADD KEY `idProveedor` (`idProveedor`);

--
-- Indices de la tabla `DetalleCompra`
--
ALTER TABLE `DetalleCompra`
  ADD PRIMARY KEY (`idDetalleCompra`),
  ADD KEY `idCompra` (`idCompra`),
  ADD KEY `idInsumo` (`idInsumo`);

--
-- Indices de la tabla `DetalleFactura`
--
ALTER TABLE `DetalleFactura`
  ADD PRIMARY KEY (`idDetalleFactura`),
  ADD KEY `idFactura` (`idFactura`);

--
-- Indices de la tabla `DetallePedido`
--
ALTER TABLE `DetallePedido`
  ADD PRIMARY KEY (`idDetallePedido`),
  ADD KEY `idPedido` (`idPedido`),
  ADD KEY `idPlato` (`idPlato`);

--
-- Indices de la tabla `Factura`
--
ALTER TABLE `Factura`
  ADD PRIMARY KEY (`idFactura`),
  ADD KEY `idPedido` (`idPedido`);

--
-- Indices de la tabla `Insumo`
--
ALTER TABLE `Insumo`
  ADD PRIMARY KEY (`idInsumo`);

--
-- Indices de la tabla `Mesa`
--
ALTER TABLE `Mesa`
  ADD PRIMARY KEY (`idMesa`),
  ADD UNIQUE KEY `numero` (`numero`);

--
-- Indices de la tabla `Pedido`
--
ALTER TABLE `Pedido`
  ADD PRIMARY KEY (`idPedido`),
  ADD KEY `idCliente` (`idCliente`),
  ADD KEY `idMesa` (`idMesa`);

--
-- Indices de la tabla `Plato`
--
ALTER TABLE `Plato`
  ADD PRIMARY KEY (`idPlato`);

--
-- Indices de la tabla `PlatoInsumo`
--
ALTER TABLE `PlatoInsumo`
  ADD PRIMARY KEY (`idPlatoInsumo`),
  ADD KEY `idPlato` (`idPlato`),
  ADD KEY `idInsumo` (`idInsumo`);

--
-- Indices de la tabla `Proveedor`
--
ALTER TABLE `Proveedor`
  ADD PRIMARY KEY (`idProveedor`),
  ADD UNIQUE KEY `ruc` (`ruc`);

--
-- Indices de la tabla `Usuario`
--
ALTER TABLE `Usuario`
  ADD PRIMARY KEY (`idUsuario`),
  ADD UNIQUE KEY `nombreUsuario` (`nombreUsuario`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `Bitacora`
--
ALTER TABLE `Bitacora`
  MODIFY `idBitacora` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `Cliente`
--
ALTER TABLE `Cliente`
  MODIFY `idCliente` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `Compra`
--
ALTER TABLE `Compra`
  MODIFY `idCompra` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `DetalleCompra`
--
ALTER TABLE `DetalleCompra`
  MODIFY `idDetalleCompra` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `DetalleFactura`
--
ALTER TABLE `DetalleFactura`
  MODIFY `idDetalleFactura` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `DetallePedido`
--
ALTER TABLE `DetallePedido`
  MODIFY `idDetallePedido` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `Factura`
--
ALTER TABLE `Factura`
  MODIFY `idFactura` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `Insumo`
--
ALTER TABLE `Insumo`
  MODIFY `idInsumo` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `Mesa`
--
ALTER TABLE `Mesa`
  MODIFY `idMesa` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `Pedido`
--
ALTER TABLE `Pedido`
  MODIFY `idPedido` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `Plato`
--
ALTER TABLE `Plato`
  MODIFY `idPlato` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `PlatoInsumo`
--
ALTER TABLE `PlatoInsumo`
  MODIFY `idPlatoInsumo` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `Proveedor`
--
ALTER TABLE `Proveedor`
  MODIFY `idProveedor` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT de la tabla `Usuario`
--
ALTER TABLE `Usuario`
  MODIFY `idUsuario` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `Bitacora`
--
ALTER TABLE `Bitacora`
  ADD CONSTRAINT `Bitacora_ibfk_1` FOREIGN KEY (`idUsuario`) REFERENCES `Usuario` (`idUsuario`);

--
-- Filtros para la tabla `Compra`
--
ALTER TABLE `Compra`
  ADD CONSTRAINT `Compra_ibfk_1` FOREIGN KEY (`idProveedor`) REFERENCES `Proveedor` (`idProveedor`);

--
-- Filtros para la tabla `DetalleCompra`
--
ALTER TABLE `DetalleCompra`
  ADD CONSTRAINT `DetalleCompra_ibfk_1` FOREIGN KEY (`idCompra`) REFERENCES `Compra` (`idCompra`),
  ADD CONSTRAINT `DetalleCompra_ibfk_2` FOREIGN KEY (`idInsumo`) REFERENCES `Insumo` (`idInsumo`);

--
-- Filtros para la tabla `DetalleFactura`
--
ALTER TABLE `DetalleFactura`
  ADD CONSTRAINT `DetalleFactura_ibfk_1` FOREIGN KEY (`idFactura`) REFERENCES `Factura` (`idFactura`);

--
-- Filtros para la tabla `DetallePedido`
--
ALTER TABLE `DetallePedido`
  ADD CONSTRAINT `DetallePedido_ibfk_1` FOREIGN KEY (`idPedido`) REFERENCES `Pedido` (`idPedido`),
  ADD CONSTRAINT `DetallePedido_ibfk_2` FOREIGN KEY (`idPlato`) REFERENCES `Plato` (`idPlato`);

--
-- Filtros para la tabla `Factura`
--
ALTER TABLE `Factura`
  ADD CONSTRAINT `Factura_ibfk_1` FOREIGN KEY (`idPedido`) REFERENCES `Pedido` (`idPedido`);

--
-- Filtros para la tabla `Pedido`
--
ALTER TABLE `Pedido`
  ADD CONSTRAINT `Pedido_ibfk_1` FOREIGN KEY (`idCliente`) REFERENCES `Cliente` (`idCliente`),
  ADD CONSTRAINT `Pedido_ibfk_2` FOREIGN KEY (`idMesa`) REFERENCES `Mesa` (`idMesa`);

--
-- Filtros para la tabla `PlatoInsumo`
--
ALTER TABLE `PlatoInsumo`
  ADD CONSTRAINT `PlatoInsumo_ibfk_1` FOREIGN KEY (`idPlato`) REFERENCES `Plato` (`idPlato`),
  ADD CONSTRAINT `PlatoInsumo_ibfk_2` FOREIGN KEY (`idInsumo`) REFERENCES `Insumo` (`idInsumo`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
