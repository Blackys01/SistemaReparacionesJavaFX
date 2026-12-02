# Sistema de mantenimiento y reparación de equipos

Aplicación de escritorio (Java 21 + JavaFX) con base de datos PostgreSQL.

## Puesta en marcha
1. Crear la base: `CREATE DATABASE sistema_reparaciones;`
2. En un Query Tool conectado a esa base ejecutar, en orden:
   `sql/01_crear_base_y_tablas.sql` y después `sql/02_insertar_datos.sql`.
3. Ejecutar `com.sistema.reparaciones.Main`. La conexión usa las variables de entorno
   `DB_URL`, `DB_USER` y `DB_PASSWORD`; si no existen usa
   `jdbc:postgresql://localhost:5432/sistema_reparaciones`, `programador` / `programador123`
   (el usuario que crea el script 01).

## Módulos
Clientes, Equipos, Técnicos, Piezas y Reparaciones (CRUD completo), piezas usadas por reparación,
y 4 informes: reparaciones por estado, por técnico, historial y costos, y piezas utilizadas.

## Procesos de negocio (cada uno es una transacción)
1. **Registrar pieza usada** (Reparaciones > Piezas usadas...): bloquea la reparación, valida que no esté
   Terminada, inserta el detalle con su subtotal y recalcula `costo_total = mano de obra + piezas`.
   Quitar una pieza hace lo mismo a la inversa.
2. **Iniciar reparación**: valida que esté Pendiente, la pasa a "En proceso" y registra `fecha_inicio`.
3. **Finalizar reparación**: valida que esté En proceso, la pasa a "Terminada", registra
   `fecha_finalizacion` y recalcula `costo_total`.

## Manejo de transacciones
Todas las operaciones que modifican datos usan `setAutoCommit(false)`, `commit()` al terminar y
`rollback()` si ocurre cualquier error (ver `ReparacionesDAO` y `DetalleReparacionDAO`). El error se
relanza como `DAOException` con un mensaje claro que la interfaz muestra al usuario; así nunca se
informa de un guardado exitoso que no ocurrió. Eliminar una reparación borra en la misma
transacción sus piezas usadas y la reparación (ambas cosas o ninguna).
