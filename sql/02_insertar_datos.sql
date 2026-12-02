-- =====================================================================
-- 02_insertar_datos.sql
-- Datos de muestra. Ejecutar DESPUÉS de 01_crear_base_y_tablas.sql,
-- en un Query Tool conectado a la base "sistema_reparaciones".
--
-- Usuario de la aplicación: "admin". La contraseña se guarda cifrada con
-- bcrypt; el hash de abajo es el mismo que ya usa el proyecto, así que la
-- contraseña de acceso no cambia.
-- =====================================================================

INSERT INTO public.cliente (cliente_id, nombre, telefono, correo) VALUES
(1, 'Diego Leyva Mendoza',    '6621234567', 'diego@gmail.com'),
(2, 'Arcangel Arballo Diaz',  '6627654321', 'arcangel@gmail.com'),
(3, 'Carlos Ramirez Flores',  '6629876543', 'carlos@gmail.com');

INSERT INTO public.equipo (equipo_id, cliente_id, tipo_equipo, marca, modelo, descripcion) VALUES
(1, 1, 'Laptop',      'HP',     'Pavilion 15',   'Laptop para uso personal'),
(2, 1, 'Computadora', 'Dell',   'OptiPlex 7090', 'Computadora de escritorio'),
(3, 2, 'Laptop',      'Lenovo', 'IdeaPad 3',     'Laptop para trabajo escolar'),
(4, 3, 'Impresora',   'Epson',  'EcoTank L3250', 'Impresora multifuncional');

INSERT INTO public.tecnico (tecnico_id, nombre, especialidad, telefono) VALUES
(1, 'Miguel Hernandez', 'Reparacion de computadoras',  '6621112233'),
(2, 'Jose Martinez',    'Mantenimiento de impresoras', '6624445566');

INSERT INTO public.pieza (pieza_id, nombre, descripcion) VALUES
(1, 'Memoria RAM 8GB',   'Memoria RAM DDR4 de 8GB'),
(2, 'Disco SSD 480GB',   'Unidad de almacenamiento SSD'),
(3, 'Fuente de poder',   'Fuente de alimentacion para computadora'),
(4, 'Cartucho de tinta', 'Cartucho compatible con impresora Epson'),
(5, 'Bateria de laptop', 'Bateria de repuesto para laptop'),
(6, 'Pasta termica',     'Pasta termica para procesador');

-- costo_total = costo_mano_obra + suma de subtotales de sus detalles
INSERT INTO public.reparacion
    (reparacion_id, equipo_id, tecnico_id, fecha_ingreso, fecha_inicio, fecha_finalizacion,
     tiempo_estimado, estado, tipo_reparacion, problema_reportado, estado_fisico_ingreso,
     costo_mano_obra, costo_total) VALUES
(1, 1, 1, '2026-10-10', '2026-10-10', '2026-10-12', 3, 'Terminada',  'Reparacion',
    'La laptop presenta problemas de encendido', 'Equipo con desgaste exterior',        500.00, 1600.00),
(2, 2, 1, '2026-11-10', '2026-11-11', NULL,         5, 'En proceso', 'Mantenimiento',
    'La computadora presenta lentitud',          'Equipo en buen estado fisico',        350.00, 1150.00),
(3, 3, 1, '2026-11-14', NULL,         NULL,         4, 'Pendiente',  'Reparacion',
    'La laptop no reconoce el disco',            'Equipo con carcasa desgastada',         0.00,    0.00),
(4, 4, 2, '2026-10-15', '2026-10-15', '2026-10-16', 2, 'Terminada',  'Reparacion',
    'La impresora presenta problemas de impresion', 'Equipo en buen estado fisico',     250.00,  610.00);

INSERT INTO public.detalle_reparacion
    (detalle_id, reparacion_id, pieza_id, cantidad, motivo_cambio, precio_unitario, subtotal) VALUES
(1, 1, 1, 1, 'Memoria anterior con fallas',   450.00, 450.00),
(2, 1, 2, 1, 'Disco anterior dañado',         650.00, 650.00),
(3, 2, 3, 1, 'Reemplazo de fuente de poder',  800.00, 800.00),
(4, 4, 4, 2, 'Reposicion de tinta agotada',   180.00, 360.00);

INSERT INTO public.usuario (usuario_id, nombre_usuario, password_hash) VALUES
(1, 'admin', '$2a$10$HSd0TmaKXgDk5NykxSisOOj0TsZlmSuM4w4DZvci1QWWUag04V212');

-- Reiniciar las secuencias para que los nuevos registros no choquen con los IDs insertados
SELECT setval(pg_get_serial_sequence('public.cliente',            'cliente_id'),    (SELECT MAX(cliente_id)    FROM public.cliente));
SELECT setval(pg_get_serial_sequence('public.equipo',             'equipo_id'),     (SELECT MAX(equipo_id)     FROM public.equipo));
SELECT setval(pg_get_serial_sequence('public.tecnico',            'tecnico_id'),    (SELECT MAX(tecnico_id)    FROM public.tecnico));
SELECT setval(pg_get_serial_sequence('public.pieza',              'pieza_id'),      (SELECT MAX(pieza_id)      FROM public.pieza));
SELECT setval(pg_get_serial_sequence('public.reparacion',         'reparacion_id'), (SELECT MAX(reparacion_id) FROM public.reparacion));
SELECT setval(pg_get_serial_sequence('public.detalle_reparacion', 'detalle_id'),    (SELECT MAX(detalle_id)    FROM public.detalle_reparacion));
SELECT setval(pg_get_serial_sequence('public.usuario',            'usuario_id'),    (SELECT MAX(usuario_id)    FROM public.usuario));
