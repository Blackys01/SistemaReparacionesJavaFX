-- =====================================================================
-- 03_test.sql
-- Pruebas de las restricciones de integridad de la base de datos.
--
-- Ejecutar DESPUÉS de 01_create.sql y 02_insert.sql, en un Query Tool
-- conectado a la base "sistema_reparaciones".
--
-- Cada prueba intenta una operación y compara el resultado con el esperado:
--   * ERROR 23503 = viola una llave foránea (FOREIGN KEY)
--   * ERROR 23505 = viola una restricción UNIQUE
--   * ERROR 23514 = viola una restricción CHECK
--   * ERROR 23502 = viola NOT NULL
--   * OK          = la operación válida se acepta
-- Cada prueba se deshace automáticamente, por lo que NO se modifica ningún dato. El resultado final es la tabla de resumen
-- (columna "resultado" = PASS cuando la base se comportó como se esperaba).
-- =====================================================================

DROP TABLE IF EXISTS pg_temp.resultados;
DROP FUNCTION IF EXISTS pg_temp.probar(text, text, text, text);

CREATE TEMP TABLE resultados (
    n         serial,
    categoria text,
    prueba    text,
    esperado  text,
    obtenido  text,
    resultado text
);

-- Ejecuta una sentencia, captura el SQLSTATE obtenido y lo compara con el esperado.
-- Cada sentencia se ejecuta dentro de un sub-bloque que SIEMPRE se deshace (incluso
-- cuando la operación es válida), así que las pruebas nunca modifican los datos.
CREATE FUNCTION pg_temp.probar(p_categoria text, p_prueba text, p_sql text, p_esperado text)
RETURNS void AS $$
DECLARE
    v_obtenido text;
BEGIN
    BEGIN
        EXECUTE p_sql;
        RAISE EXCEPTION 'prueba terminada' USING ERRCODE = 'XX999';   -- fuerza el deshacer
    EXCEPTION WHEN OTHERS THEN
        IF SQLSTATE = 'XX999' THEN
            v_obtenido := 'OK';          -- la sentencia se aceptó
        ELSE
            v_obtenido := SQLSTATE;      -- la base la rechazó con este código
        END IF;
    END;
    INSERT INTO resultados (categoria, prueba, esperado, obtenido, resultado)
    VALUES (p_categoria, p_prueba, p_esperado, v_obtenido,
            CASE WHEN v_obtenido = p_esperado THEN 'PASS' ELSE 'FAIL' END);
END;
$$ LANGUAGE plpgsql;


-- ---------------------------------------------------------------------
-- 1) LLAVES FORÁNEAS (integridad referencial)
-- ---------------------------------------------------------------------
SELECT pg_temp.probar('FOREIGN KEY', 'Equipo con cliente inexistente',
    $q$INSERT INTO equipo (cliente_id, tipo_equipo, marca, modelo) VALUES (9999, 'Laptop', 'X', 'Y')$q$, '23503');
SELECT pg_temp.probar('FOREIGN KEY', 'Reparación con equipo inexistente',
    $q$INSERT INTO reparacion (equipo_id, tecnico_id, fecha_ingreso, tiempo_estimado, estado, tipo_reparacion, problema_reportado, estado_fisico_ingreso)
       VALUES (9999, 1, CURRENT_DATE, 2, 'Pendiente', 'Reparacion', 'p', 'e')$q$, '23503');
SELECT pg_temp.probar('FOREIGN KEY', 'Reparación con técnico inexistente',
    $q$INSERT INTO reparacion (equipo_id, tecnico_id, fecha_ingreso, tiempo_estimado, estado, tipo_reparacion, problema_reportado, estado_fisico_ingreso)
       VALUES (1, 9999, CURRENT_DATE, 2, 'Pendiente', 'Reparacion', 'p', 'e')$q$, '23503');
SELECT pg_temp.probar('FOREIGN KEY', 'Detalle con reparación inexistente',
    $q$INSERT INTO detalle_reparacion (reparacion_id, pieza_id, cantidad, motivo_cambio, precio_unitario, subtotal)
       VALUES (9999, 1, 1, 'm', 10, 10)$q$, '23503');
SELECT pg_temp.probar('FOREIGN KEY', 'Detalle con pieza inexistente',
    $q$INSERT INTO detalle_reparacion (reparacion_id, pieza_id, cantidad, motivo_cambio, precio_unitario, subtotal)
       VALUES (1, 9999, 1, 'm', 10, 10)$q$, '23503');
SELECT pg_temp.probar('FOREIGN KEY', 'No se puede borrar un cliente que tiene equipos',
    $q$DELETE FROM cliente WHERE cliente_id = 1$q$, '23503');
SELECT pg_temp.probar('FOREIGN KEY', 'No se puede borrar un equipo que tiene reparaciones',
    $q$DELETE FROM equipo WHERE equipo_id = 1$q$, '23503');
SELECT pg_temp.probar('FOREIGN KEY', 'No se puede borrar un técnico con reparaciones',
    $q$DELETE FROM tecnico WHERE tecnico_id = 1$q$, '23503');
SELECT pg_temp.probar('FOREIGN KEY', 'No se puede borrar una pieza ya usada',
    $q$DELETE FROM pieza WHERE pieza_id = 1$q$, '23503');
SELECT pg_temp.probar('FOREIGN KEY', 'No se puede borrar una reparación con piezas registradas',
    $q$DELETE FROM reparacion WHERE reparacion_id = 1$q$, '23503');

-- ---------------------------------------------------------------------
-- 2) UNIQUE
-- ---------------------------------------------------------------------
SELECT pg_temp.probar('UNIQUE', 'Correo de cliente duplicado',
    $q$INSERT INTO cliente (nombre, correo) VALUES ('Otro cliente', 'diego@gmail.com')$q$, '23505');
SELECT pg_temp.probar('UNIQUE', 'Nombre de usuario duplicado',
    $q$INSERT INTO usuario (nombre_usuario, password_hash) VALUES ('admin', 'x')$q$, '23505');

-- ---------------------------------------------------------------------
-- 3) NOT NULL
-- ---------------------------------------------------------------------
SELECT pg_temp.probar('NOT NULL', 'Cliente sin nombre',
    $q$INSERT INTO cliente (nombre) VALUES (NULL)$q$, '23502');
SELECT pg_temp.probar('NOT NULL', 'Reparación sin problema reportado',
    $q$INSERT INTO reparacion (equipo_id, tecnico_id, fecha_ingreso, tiempo_estimado, estado, tipo_reparacion, problema_reportado, estado_fisico_ingreso)
       VALUES (1, 1, CURRENT_DATE, 2, 'Pendiente', 'Reparacion', NULL, 'e')$q$, '23502');

-- ---------------------------------------------------------------------
-- 4) CHECK (restricciones generales de dominio)
-- ---------------------------------------------------------------------
SELECT pg_temp.probar('CHECK', 'tiempo_estimado = 0',
    $q$INSERT INTO reparacion (equipo_id, tecnico_id, fecha_ingreso, tiempo_estimado, estado, tipo_reparacion, problema_reportado, estado_fisico_ingreso)
       VALUES (1, 1, CURRENT_DATE, 0, 'Pendiente', 'Reparacion', 'p', 'e')$q$, '23514');
SELECT pg_temp.probar('CHECK', 'tiempo_estimado negativo',
    $q$INSERT INTO reparacion (equipo_id, tecnico_id, fecha_ingreso, tiempo_estimado, estado, tipo_reparacion, problema_reportado, estado_fisico_ingreso)
       VALUES (1, 1, CURRENT_DATE, -3, 'Pendiente', 'Reparacion', 'p', 'e')$q$, '23514');
SELECT pg_temp.probar('CHECK', 'estado fuera de (Pendiente, En proceso, Terminada)',
    $q$INSERT INTO reparacion (equipo_id, tecnico_id, fecha_ingreso, tiempo_estimado, estado, tipo_reparacion, problema_reportado, estado_fisico_ingreso)
       VALUES (1, 1, CURRENT_DATE, 2, 'Cancelada', 'Reparacion', 'p', 'e')$q$, '23514');
SELECT pg_temp.probar('CHECK', 'costo_mano_obra negativo',
    $q$INSERT INTO reparacion (equipo_id, tecnico_id, fecha_ingreso, tiempo_estimado, estado, tipo_reparacion, problema_reportado, estado_fisico_ingreso, costo_mano_obra)
       VALUES (1, 1, CURRENT_DATE, 2, 'Pendiente', 'Reparacion', 'p', 'e', -50)$q$, '23514');
SELECT pg_temp.probar('CHECK', 'costo_total negativo',
    $q$INSERT INTO reparacion (equipo_id, tecnico_id, fecha_ingreso, tiempo_estimado, estado, tipo_reparacion, problema_reportado, estado_fisico_ingreso, costo_total)
       VALUES (1, 1, CURRENT_DATE, 2, 'Pendiente', 'Reparacion', 'p', 'e', -1)$q$, '23514');
SELECT pg_temp.probar('CHECK', 'cantidad = 0 en detalle',
    $q$INSERT INTO detalle_reparacion (reparacion_id, pieza_id, cantidad, motivo_cambio, precio_unitario, subtotal)
       VALUES (1, 1, 0, 'm', 10, 0)$q$, '23514');
SELECT pg_temp.probar('CHECK', 'precio_unitario negativo',
    $q$INSERT INTO detalle_reparacion (reparacion_id, pieza_id, cantidad, motivo_cambio, precio_unitario, subtotal)
       VALUES (1, 1, 1, 'm', -10, 10)$q$, '23514');
SELECT pg_temp.probar('CHECK', 'subtotal negativo',
    $q$INSERT INTO detalle_reparacion (reparacion_id, pieza_id, cantidad, motivo_cambio, precio_unitario, subtotal)
       VALUES (1, 1, 1, 'm', 10, -10)$q$, '23514');

-- ---------------------------------------------------------------------
-- 5) Operaciones VÁLIDAS (deben aceptarse)
-- ---------------------------------------------------------------------
SELECT pg_temp.probar('VÁLIDO', 'Insertar cliente nuevo',
    $q$INSERT INTO cliente (nombre, telefono, correo) VALUES ('Cliente de prueba', '6620000000', 'prueba@correo.com')$q$, 'OK');
SELECT pg_temp.probar('VÁLIDO', 'Insertar reparación válida',
    $q$INSERT INTO reparacion (equipo_id, tecnico_id, fecha_ingreso, tiempo_estimado, estado, tipo_reparacion, problema_reportado, estado_fisico_ingreso)
       VALUES (1, 1, CURRENT_DATE, 2, 'Pendiente', 'Reparacion', 'p', 'e')$q$, 'OK');
SELECT pg_temp.probar('VÁLIDO', 'Insertar detalle válido',
    $q$INSERT INTO detalle_reparacion (reparacion_id, pieza_id, cantidad, motivo_cambio, precio_unitario, subtotal)
       VALUES (3, 5, 2, 'Prueba', 100, 200)$q$, 'OK');

-- ---------------------------------------------------------------------
-- 6) DEFAULT: costo_mano_obra y costo_total valen 0 si no se indican
-- ---------------------------------------------------------------------
SELECT pg_temp.probar('DEFAULT', 'costo_mano_obra y costo_total valen 0 por omisión',
    $q$DO $d$
       DECLARE v_mano numeric; v_total numeric;
       BEGIN
           INSERT INTO reparacion (equipo_id, tecnico_id, fecha_ingreso, tiempo_estimado, estado, tipo_reparacion, problema_reportado, estado_fisico_ingreso)
           VALUES (1, 1, CURRENT_DATE, 2, 'Pendiente', 'Reparacion', 'p', 'e')
           RETURNING costo_mano_obra, costo_total INTO v_mano, v_total;
           IF v_mano <> 0 OR v_total <> 0 THEN
               RAISE EXCEPTION 'el DEFAULT no se aplicó' USING ERRCODE = 'XX001';
           END IF;
       END
       $d$$q$, 'OK');

-- Resultado: todas las filas deben decir PASS
SELECT n, categoria, prueba, esperado, obtenido, resultado FROM resultados ORDER BY n;
