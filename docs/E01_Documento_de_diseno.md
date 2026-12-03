<div class="portada">

<p align="center"><img src="img/escudo.png" alt="Escudo de la Universidad de Sonora" width="160"></p>

# Universidad de Sonora

## Proyecto final
## Sistema de mantenimiento y reparación de equipos

**Carrera:** Ingeniería en Sistemas de la Información

**Maestro:** René Francisco Navarro Hernández

**Alumnos:**

Arcangel Gabriel Arballo Diaz

Diego Leyva Mendoza

**Fecha:** 2 de diciembre de 2026

</div>

<div style="page-break-after: always;"></div>

## 1. Definición del problema

En un taller de reparación de equipos pueden presentarse dificultades para llevar un control adecuado de los clientes, los equipos recibidos, las reparaciones realizadas, los técnicos encargados y las piezas utilizadas. Cuando esta información se administra de manera manual o desorganizada, pueden ocurrir errores en los registros, pérdida de información, retrasos en las reparaciones y complicaciones para consultar el historial de cada equipo.

Por esta razón, surge la necesidad de desarrollar un sistema que permita centralizar y organizar la información del taller, facilitando el registro de clientes, equipos, técnicos, reparaciones y piezas, así como el seguimiento de los servicios realizados y sus costos.

## 2. Introducción

El sistema de mantenimiento y reparación de equipos busca organizar y controlar los procesos de servicio realizados a los equipos técnicos. Permitirá administrar los registros de clientes y equipos, asignar técnicos, dar seguimiento a las reparaciones y registrar las piezas o componentes utilizados.

También permitirá conservar información sobre las fechas de ingreso, inicio y finalización, el tiempo estimado de trabajo, el estado de la reparación, el problema reportado por el cliente y los costos generados. De esta manera, se pretende mantener la información centralizada y facilitar la consulta de los servicios realizados.

## 3. Objetivo del proyecto

Desarrollar un sistema de escritorio que permita administrar la información y el seguimiento de las reparaciones de equipos en un taller, centralizando los datos de clientes, equipos, técnicos, servicios y piezas. El sistema busca facilitar el registro y consulta de reparaciones, llevar control de su estado, conservar el historial de piezas sustituidas y apoyar la revisión de los costos de cada servicio.

## 4. Actores del sistema

El sistema está dirigido a un actor principal que administra las operaciones del taller:

| Actor | Responsabilidades |
|---|---|
| Administrador / Encargado del taller | Registrar y consultar clientes y equipos; registrar técnicos; crear y actualizar reparaciones; asignar técnico responsable; registrar piezas utilizadas y motivos de sustitución; consultar estados, historial y costos; administrar la información almacenada. |

En la versión actual del proyecto, las funciones de administración se concentran en un solo tipo de usuario. No se contemplan perfiles separados para clientes o técnicos que accedan directamente al sistema.

## 5. Funcionalidades principales

- **Gestión de clientes:** registrar clientes y consultar sus datos.
- **Gestión de equipos:** registrar equipos vinculados con su propietario, tipo, marca, modelo y descripción.
- **Gestión de técnicos:** registrar información de los técnicos y sus especialidades.
- **Gestión de reparaciones:** registrar el servicio, el problema reportado, fechas, tiempo estimado, estado, técnico responsable y costos.
- **Seguimiento de reparaciones:** consultar si una reparación está pendiente, en proceso o terminada, y revisar sus fechas.
- **Gestión de piezas:** registrar piezas disponibles y documentar las piezas utilizadas en cada reparación, cantidades, precios y motivo del cambio.
- **Consulta de historial:** revisar las reparaciones registradas junto con su cliente, equipo, técnico, fechas y costos.
- **Consulta de informes:** la aplicación genera cuatro informes:
    - *Reparaciones por estado:* cantidad de reparaciones pendientes, en proceso y terminadas.
    - *Reparaciones por técnico:* total de reparaciones de cada técnico y su desglose por estado.
    - *Historial y costos:* reparaciones con cliente, equipo, técnico, fechas, costo de mano de obra y costo total.
    - *Piezas utilizadas:* piezas usadas en cada reparación, con cantidad, precio unitario, subtotal y motivo del cambio.

## 6. Funcionalidades opcionales

Por el momento, el sistema no contempla funcionalidades opcionales adicionales a las establecidas en el alcance del proyecto.

## 7. Requerimientos funcionales

| ID | Requerimiento |
|---|---|
| RF-01 | El sistema permitirá registrar los datos de los clientes y consultar sus registros. |
| RF-02 | El sistema permitirá registrar equipos asociados a un cliente, incluyendo tipo, marca, modelo y descripción. |
| RF-03 | El sistema permitirá registrar técnicos, su especialidad y teléfono. |
| RF-04 | El sistema permitirá registrar reparaciones de equipos y asignar un técnico responsable. |
| RF-05 | El sistema permitirá registrar las fechas de ingreso, inicio y finalización de cada reparación. |
| RF-06 | El sistema permitirá registrar el tiempo estimado para completar una reparación. |
| RF-07 | El sistema permitirá consultar el estado de cada reparación: pendiente, en proceso o terminada. |
| RF-08 | El sistema permitirá registrar el problema reportado por el cliente y el estado físico del equipo al recibirlo. |
| RF-09 | El sistema permitirá registrar las piezas utilizadas en una reparación, cantidad, motivo del cambio y precio. |
| RF-10 | El sistema permitirá registrar y consultar los costos de mano de obra y el costo total de la reparación. |
| RF-11 | El sistema permitirá consultar el historial de reparaciones con su cliente, equipo, técnico, fechas y costos. |
| RF-12 | El sistema permitirá generar informes de reparaciones por estado, reparaciones por técnico, historial y costos, y piezas utilizadas. |
| RF-13 | El sistema requerirá iniciar sesión para acceder a las funciones del sistema. |

## 8. Requerimientos no funcionales

| Categoría | Requerimiento |
|---|---|
| Seguridad | El sistema requerirá iniciar sesión para acceder a sus funciones. Las contraseñas se almacenan cifradas (bcrypt). |
| Protección de información | La información almacenada deberá mantenerse protegida y solo ser modificada desde el sistema. |
| Rendimiento | Las consultas y operaciones comunes deberán ejecutarse en un tiempo razonable. |
| Usabilidad | La interfaz deberá ser sencilla y clara para facilitar el registro y consulta de información. |
| Disponibilidad | El sistema deberá estar disponible cuando el encargado del taller lo necesite, siempre que la computadora y la base de datos estén funcionando. |
| Manejo de errores | El sistema deberá mostrar mensajes claros cuando ocurra un error y evitar cierres inesperados. |

<div style="page-break-before: always;"></div>

## 9. Modelo conceptual (ERD)

El diagrama muestra las entidades de la base de datos, sus atributos (con llaves primarias y foráneas) y las relaciones entre ellas. El archivo del diagrama se entrega también en `docs/E02_ERD.pdf` y, en formato editable, en `docs/E02_ERD.drawio`.

<img src="img/erd.png" alt="Diagrama entidad-relación" width="80%">

Relaciones (cardinalidad 1 a N): un **cliente** posee varios **equipos**; un **equipo** tiene varias **reparaciones**; un **técnico** se asigna a varias **reparaciones**; una **reparación** contiene varios **detalles** y una **pieza** se utiliza en varios **detalles**. La relación muchos a muchos entre reparación y pieza se resuelve con la tabla `detalle_reparacion`. La tabla `usuario` guarda las credenciales de acceso y no se relaciona con las demás.

<div style="page-break-before: always;"></div>

## 10. Diagrama de clases

El diagrama de clases representa la estructura del sistema desde el punto de vista de la programación, mostrando las clases del modelo, sus atributos, operaciones y relaciones.

<img src="img/clases.png" alt="Diagrama de clases" width="72%">

<div style="page-break-before: always;"></div>

## 11. Arquitectura del sistema

<img src="img/arquitectura.png" alt="Arquitectura del sistema" width="150">

La aplicación es de escritorio y utiliza JavaFX (archivos FXML) para la interfaz. Los controladores atienden los eventos de las pantallas, las clases DAO ejecutan las consultas y transacciones mediante JDBC contra la base de datos PostgreSQL. La interfaz se desarrolló con JavaFX en lugar de Swing, con la autorización del profesor.

<div style="page-break-before: always;"></div>

## 12. Esquema relacional

Las llaves primarias se indican con (PK) y las foráneas con (FK).

| Tabla | Atributos |
|---|---|
| **cliente** | cliente_id (PK), nombre, telefono, correo |
| **equipo** | equipo_id (PK), cliente_id (FK → cliente), tipo_equipo, marca, modelo, descripcion |
| **tecnico** | tecnico_id (PK), nombre, especialidad, telefono |
| **reparacion** | reparacion_id (PK), equipo_id (FK → equipo), tecnico_id (FK → tecnico), fecha_ingreso, fecha_inicio, fecha_finalizacion, tiempo_estimado, estado, tipo_reparacion, problema_reportado, estado_fisico_ingreso, costo_mano_obra, costo_total |
| **pieza** | pieza_id (PK), nombre, descripcion |
| **detalle_reparacion** | detalle_id (PK), reparacion_id (FK → reparacion), pieza_id (FK → pieza), cantidad, motivo_cambio, precio_unitario, subtotal |
| **usuario** | usuario_id (PK), nombre_usuario, password_hash |

## 13. Diccionario de datos

Los identificadores (`*_id`) son de tipo `integer` y se generan automáticamente (`GENERATED BY DEFAULT AS IDENTITY`). **NN** significa `NOT NULL`.

### cliente
| Columna | Tipo | Restricciones | Descripción |
|---|---|---|---|
| cliente_id | integer | PK, NN | Identificador único del cliente |
| nombre | varchar(100) | NN | Nombre completo del cliente |
| telefono | varchar(15) | | Número telefónico |
| correo | varchar(100) | UNIQUE | Correo electrónico |

### equipo
| Columna | Tipo | Restricciones | Descripción |
|---|---|---|---|
| equipo_id | integer | PK, NN | Identificador único del equipo |
| cliente_id | integer | FK → cliente, NN | Cliente propietario |
| tipo_equipo | varchar(50) | NN | Tipo de equipo (laptop, impresora, etc.) |
| marca | varchar(50) | NN | Marca |
| modelo | varchar(50) | NN | Modelo |
| descripcion | varchar(255) | | Información adicional |

### tecnico
| Columna | Tipo | Restricciones | Descripción |
|---|---|---|---|
| tecnico_id | integer | PK, NN | Identificador del técnico |
| nombre | varchar(100) | NN | Nombre del técnico |
| especialidad | varchar(100) | NN | Área de especialización |
| telefono | varchar(15) | | Número telefónico |

<div style="page-break-before: always;"></div>

### reparacion
| Columna | Tipo | Restricciones | Descripción |
|---|---|---|---|
| reparacion_id | integer | PK, NN | Identificador de la reparación |
| equipo_id | integer | FK → equipo, NN | Equipo que se repara |
| tecnico_id | integer | FK → tecnico, NN | Técnico responsable |
| fecha_ingreso | date | NN | Fecha en que se recibió el equipo |
| fecha_inicio | date | | Fecha en que inició la reparación |
| fecha_finalizacion | date | | Fecha en que terminó |
| tiempo_estimado | integer | NN, CHECK > 0 | Días estimados de reparación |
| estado | varchar(20) | NN, CHECK IN ('Pendiente','En proceso','Terminada') | Estado actual |
| tipo_reparacion | varchar(100) | NN | Tipo de servicio (reparación, mantenimiento) |
| problema_reportado | varchar(250) | NN | Falla descrita por el cliente |
| estado_fisico_ingreso | varchar(255) | NN | Condición física al recibirlo |
| costo_mano_obra | numeric(10,2) | NN, DEFAULT 0, CHECK >= 0 | Costo de la mano de obra |
| costo_total | numeric(10,2) | NN, DEFAULT 0, CHECK >= 0 | Mano de obra + piezas usadas (se recalcula automáticamente) |

### pieza
| Columna | Tipo | Restricciones | Descripción |
|---|---|---|---|
| pieza_id | integer | PK, NN | Identificador de la pieza |
| nombre | varchar(100) | NN | Nombre de la pieza |
| descripcion | varchar(255) | | Características |

### detalle_reparacion
| Columna | Tipo | Restricciones | Descripción |
|---|---|---|---|
| detalle_id | integer | PK, NN | Identificador del detalle |
| reparacion_id | integer | FK → reparacion, NN | Reparación en la que se usó la pieza |
| pieza_id | integer | FK → pieza, NN | Pieza utilizada |
| cantidad | integer | NN, CHECK > 0 | Cantidad de piezas |
| motivo_cambio | varchar(255) | NN | Motivo de la sustitución |
| precio_unitario | numeric(10,2) | NN, CHECK >= 0 | Precio por pieza |
| subtotal | numeric(10,2) | NN, CHECK >= 0 | cantidad × precio_unitario |

### usuario
| Columna | Tipo | Restricciones | Descripción |
|---|---|---|---|
| usuario_id | integer | PK, NN | Identificador del usuario |
| nombre_usuario | varchar(50) | NN, UNIQUE | Nombre con el que inicia sesión |
| password_hash | text | NN | Contraseña cifrada con bcrypt |

<div style="page-break-before: always;"></div>

## 14. Integridad referencial (llaves foráneas)

Todas las llaves foráneas usan el comportamiento por omisión de PostgreSQL (`NO ACTION`): no se puede borrar un registro que todavía es referenciado ni registrar un hijo cuyo padre no existe.

| Tabla hija | Llave foránea | Tabla padre | Qué garantiza |
|---|---|---|---|
| equipo | cliente_id | cliente | Todo equipo pertenece a un cliente existente |
| reparacion | equipo_id | equipo | Toda reparación corresponde a un equipo existente |
| reparacion | tecnico_id | tecnico | Toda reparación tiene un técnico existente |
| detalle_reparacion | reparacion_id | reparacion | Todo detalle pertenece a una reparación existente |
| detalle_reparacion | pieza_id | pieza | Toda pieza usada existe en el catálogo |

Ejemplos de cómo se aplican (se pueden comprobar en `sql/03_test.sql`):

```sql
-- Rechazado (23503): el cliente 9999 no existe
INSERT INTO equipo (cliente_id, tipo_equipo, marca, modelo) VALUES (9999, 'Laptop', 'X', 'Y');

-- Rechazado (23503): el cliente 1 tiene equipos registrados
DELETE FROM cliente WHERE cliente_id = 1;
```

## 15. Restricciones generales de dominio

- **DEFAULT:** `reparacion.costo_mano_obra` y `reparacion.costo_total` valen 0 si no se indican.
- **CHECK:** `tiempo_estimado > 0`; `estado` solo acepta `'Pendiente'`, `'En proceso'` o `'Terminada'`; `costo_mano_obra >= 0`; `costo_total >= 0`; `cantidad > 0`; `precio_unitario >= 0`; `subtotal >= 0`.
- **UNIQUE:** `cliente.correo` y `usuario.nombre_usuario`.
- **NOT NULL:** en los datos obligatorios de cada tabla (ver diccionario).

```sql
-- Rechazado (23514): el tiempo estimado debe ser mayor a 0
INSERT INTO reparacion (equipo_id, tecnico_id, fecha_ingreso, tiempo_estimado, estado,
                        tipo_reparacion, problema_reportado, estado_fisico_ingreso)
VALUES (1, 1, CURRENT_DATE, 0, 'Pendiente', 'Reparacion', 'p', 'e');

-- Aceptado: los costos toman el valor por omisión 0
INSERT INTO reparacion (equipo_id, tecnico_id, fecha_ingreso, tiempo_estimado, estado,
                        tipo_reparacion, problema_reportado, estado_fisico_ingreso)
VALUES (1, 1, CURRENT_DATE, 2, 'Pendiente', 'Reparacion', 'p', 'e');
```

<div style="page-break-before: always;"></div>

## 16. Procesos de negocio y manejo de transacciones

La aplicación implementa tres procesos de negocio, que se encuentran en la pantalla **Reparaciones**:

1. **Registrar pieza usada en una reparación** (*Piezas usadas*): bloquea la reparación (`SELECT ... FOR UPDATE`), valida que no esté terminada, inserta el detalle con su subtotal (`precio_unitario × cantidad`) y recalcula `costo_total = costo_mano_obra + suma de subtotales`. Quitar una pieza hace lo mismo a la inversa.
2. **Iniciar reparación:** solo una reparación *Pendiente* pasa a *En proceso* y se registra la fecha de inicio (la fecha actual).
3. **Finalizar reparación:** solo una reparación *En proceso* pasa a *Terminada* y se registra la fecha de finalización (la fecha actual). El costo total ya se mantiene actualizado por el proceso 1.

### Manejo de transacciones

Todas las operaciones que modifican datos (altas, modificaciones y bajas de cada módulo, y los tres procesos anteriores) se ejecutan en una transacción JDBC explícita: `setAutoCommit(false)`, `commit()` si todo sale bien y `rollback()` si ocurre cualquier error. Los errores de la base de datos se convierten en un mensaje comprensible para el usuario.

Ejemplo: `DetalleReparacionDAO.registrarPiezaUsada`. Los dos cambios (insertar el detalle y actualizar el costo total) se confirman juntos o no se aplica ninguno:

```java
conn.setAutoCommit(false);                                    // inicia la transacción
String estado = ReparacionesDAO.estadoBloqueado(conn, id);    // SELECT ... FOR UPDATE
if ("Terminada".equals(estado)) throw new DAOException("No se pueden agregar piezas ...");
// 1) INSERT INTO detalle_reparacion (..., subtotal = precio_unitario * cantidad)
// 2) ReparacionesDAO.recalcularTotal(conn, id);   // costo_total = costo_mano_obra + SUM(subtotal)
conn.commit();                                                // todo bien: se confirma
// catch (SQLException | DAOException e) -> rollback(): no queda nada a medias
```

<div style="page-break-inside: avoid;">

## 17. Scripts de la base de datos

| Archivo | Contenido |
|---|---|
| `sql/01_create.sql` | Crea el usuario de la aplicación, las 7 tablas con sus llaves, restricciones y valores por defecto, y los permisos |
| `sql/02_insert.sql` | Inserta los datos de muestra en todas las tablas |
| `sql/03_test.sql` | Pruebas de las restricciones (llaves foráneas, UNIQUE, NOT NULL, CHECK, DEFAULT); deben dar PASS en las 26 pruebas |

</div>
