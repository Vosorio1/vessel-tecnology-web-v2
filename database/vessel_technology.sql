-- ============================================================
-- BASE DE DATOS: VESSEL TECHNOLOGY SAS
-- Sistema Integrado: Inventario, Contabilidad, Operaciones
-- Evidencias: GA7-220501096-AA5-EV01, EV02, EV03, EV04
-- Fecha: 2024
-- ============================================================

CREATE DATABASE IF NOT EXISTS vessel_technology 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

USE vessel_technology;

-- ============================================================
-- TABLA: USUARIOS (Autenticacion - EV01)
-- ============================================================
CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    nombre_completo VARCHAR(100) NOT NULL,
    rol ENUM('admin', 'operario', 'contador', 'inventario') DEFAULT 'operario',
    estado ENUM('activo', 'inactivo') DEFAULT 'activo',
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ultimo_acceso DATETIME NULL
) ENGINE=InnoDB;

-- Usuario admin por defecto (password: admin123)
INSERT INTO usuarios (username, password, email, nombre_completo, rol) 
VALUES ('admin', '202cb962ac59075b964b07152d234b70', 'admin@vesseltech.com', 'Administrador Principal', 'admin')
ON DUPLICATE KEY UPDATE id=id;

-- ============================================================
-- TABLA: INVENTARIO (Modulo Inventario - EV03)
-- ============================================================
CREATE TABLE IF NOT EXISTS inventario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo_producto VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    categoria ENUM('repuestos', 'equipos', 'consumibles', 'herramientas') NOT NULL,
    cantidad_stock INT NOT NULL DEFAULT 0,
    cantidad_minima INT DEFAULT 10,
    precio_unitario DECIMAL(10,2) NOT NULL,
    ubicacion_almacen VARCHAR(50),
    proveedor VARCHAR(100),
    estado ENUM('disponible', 'bajo_stock', 'agotado') DEFAULT 'disponible',
    fecha_ingreso DATE NOT NULL,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

INSERT INTO inventario (codigo_producto, nombre, descripcion, categoria, cantidad_stock, precio_unitario, ubicacion_almacen, proveedor, fecha_ingreso) VALUES
('VT-001', 'Valvula de presion 2"', 'Valvula industrial para control de presion', 'repuestos', 45, 125000.00, 'Estante A1', 'InduValve SAS', '2024-01-15'),
('VT-002', 'Sensor de temperatura', 'Sensor RTD PT100 para motores', 'equipos', 12, 890000.00, 'Estante B3', 'SensorTech Ltda', '2024-02-20'),
('VT-003', 'Aceite hidraulico 20L', 'Aceite ISO VG 46 para sistemas hidraulicos', 'consumibles', 200, 85000.00, 'Zona Liquidos', 'LubriMax', '2024-03-10'),
('VT-004', 'Bomba centrifuga 5HP', 'Bomba industrial para fluidos', 'equipos', 3, 2500000.00, 'Estante C1', 'PumpWorld Inc', '2024-01-05');

-- ============================================================
-- TABLA: CONTABILIDAD (Modulo Contabilidad - EV03)
-- ============================================================
CREATE TABLE IF NOT EXISTS contabilidad (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tipo_transaccion ENUM('ingreso', 'egreso', 'traslado') NOT NULL,
    concepto VARCHAR(200) NOT NULL,
    monto DECIMAL(12,2) NOT NULL,
    categoria ENUM('ventas', 'compras', 'nomina', 'servicios', 'mantenimiento', 'otros') NOT NULL,
    fecha_transaccion DATE NOT NULL,
    referencia VARCHAR(50),
    metodo_pago ENUM('efectivo', 'transferencia', 'cheque', 'credito') DEFAULT 'transferencia',
    estado ENUM('pendiente', 'completado', 'anulado') DEFAULT 'completado',
    responsable VARCHAR(100),
    observaciones TEXT,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

INSERT INTO contabilidad (tipo_transaccion, concepto, monto, categoria, fecha_transaccion, referencia, responsable) VALUES
('ingreso', 'Venta servicios mantenimiento naval', 8500000.00, 'ventas', '2024-04-01', 'FAC-001', 'Carlos Mendez'),
('egreso', 'Compra repuestos valvulas', 5625000.00, 'compras', '2024-04-02', 'OC-001', 'Ana Rodriguez'),
('egreso', 'Nomina operarios abril', 12000000.00, 'nomina', '2024-04-05', 'NOM-004', 'Maria Lopez'),
('ingreso', 'Consultoria ingenieria marina', 3200000.00, 'servicios', '2024-04-10', 'FAC-002', 'Carlos Mendez');

-- ============================================================
-- TABLA: OPERACIONES (Modulo Operaciones - EV03)
-- ============================================================
CREATE TABLE IF NOT EXISTS operaciones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo_operacion VARCHAR(20) NOT NULL UNIQUE,
    tipo_operacion ENUM('mantenimiento', 'reparacion', 'instalacion', 'inspeccion', 'fabricacion') NOT NULL,
    nombre_embarcacion VARCHAR(100) NOT NULL,
    cliente VARCHAR(100) NOT NULL,
    descripcion TEXT NOT NULL,
    fecha_inicio DATE NOT NULL,
    fecha_fin_estimada DATE,
    fecha_fin_real DATE,
    estado ENUM('planificada', 'en_proceso', 'completada', 'cancelada') DEFAULT 'planificada',
    prioridad ENUM('baja', 'media', 'alta', 'urgente') DEFAULT 'media',
    responsable VARCHAR(100),
    costo_estimado DECIMAL(12,2),
    costo_real DECIMAL(12,2),
    ubicacion VARCHAR(100),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

INSERT INTO operaciones (codigo_operacion, tipo_operacion, nombre_embarcacion, cliente, descripcion, fecha_inicio, fecha_fin_estimada, estado, prioridad, responsable, costo_estimado, ubicacion) VALUES
('OP-2024-001', 'mantenimiento', 'Buque Pacifico', 'Naviera del Caribe', 'Mantenimiento preventivo motor principal', '2024-04-01', '2024-04-05', 'completada', 'alta', 'Juan Perez', 15000000.00, 'Taller Principal'),
('OP-2024-002', 'reparacion', 'Lancha Veloz II', 'Pesqueros del Norte', 'Reparacion sistema hidraulico de winch', '2024-04-10', '2024-04-12', 'en_proceso', 'urgente', 'Luis Garcia', 8500000.00, 'Muelle 3'),
('OP-2024-003', 'instalacion', 'Yate Estrella', 'Marina Club', 'Instalacion sistema de navegacion GPS', '2024-04-15', '2024-04-18', 'planificada', 'media', 'Ana Torres', 4200000.00, 'Taller Secundario');
