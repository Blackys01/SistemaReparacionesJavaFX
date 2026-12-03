# Sistema de mantenimiento y reparación de equipos

Aplicación de escritorio para llevar el control de un taller de reparación: clientes, equipos, técnicos, reparaciones y piezas utilizadas, con seguimiento de estados, costos e informes.

- **Interfaz:** Java 21 + JavaFX 21 (archivos FXML). *El profesor aceptó JavaFX en lugar de Swing.*
- **Base de datos:** PostgreSQL (acceso con JDBC).
- **Seguridad:** inicio de sesión con contraseñas cifradas con bcrypt (jBCrypt).
- **Construcción:** Maven.

## Contenido del repositorio (entregables)

| ID | Entregable | Ubicación |
|---|---|---|
| E01 | Documento de diseño (requisitos, esquema relacional y diccionario de datos) | `docs/E01_Documento_de_diseno.pdf` y `.md` |
| E02 | Diagrama entidad-relación (ERD) | `docs/E02_ERD.pdf` y archivo editable `docs/E02_ERD.drawio` (abrir en [draw.io](https://app.diagrams.net)) |
| E03 | Esquema relacional | Sección 12 de E01 |
| E04 | Diccionario de datos | Sección 13 de E01 |
| E05 | Script de creación de la base de datos y tablas | `sql/01_create.sql` |
| E06 | Script de inserción de datos de prueba | `sql/02_insert.sql` |
| E07 | Script de pruebas de restricciones de integridad | `sql/03_test.sql` |
| E08 | Código fuente de la aplicación | `src/` y `pom.xml` |
| E09 | Documentación técnica | Este `README.md` |
| E10 | Evidencias de pruebas funcionales | `docs/evidencias/E10_pruebas_funcionales.md` |
| E11 | Evidencias de los informes | `docs/evidencias/E11_informes.md` |

## Requisitos

- JDK 21
- Maven 3.9 o superior (o usar el que trae IntelliJ IDEA)
- PostgreSQL 14 o superior y pgAdmin 4 (o `psql`)

## Puesta en marcha

1. **Crear la base de datos** (conectado a la base `postgres`):
   ```sql
   CREATE DATABASE sistema_reparaciones;
   ```
2. **Crear las tablas.** En un Query Tool conectado a `sistema_reparaciones`, ejecutar `sql/01_create.sql`. También crea el usuario `programador` (contraseña `programador123`) con los permisos necesarios. Si ese usuario ya existía con otra contraseña, cámbiala con
   `ALTER ROLE programador WITH PASSWORD 'programador123';` o indica la tuya en `DB_PASSWORD`.
3. **Insertar los datos de muestra:** ejecutar `sql/02_insert.sql`.
4. **(Opcional) Verificar las restricciones:** ejecutar `sql/03_test.sql`; las 26 filas del resultado deben decir `PASS` y no modifica ningún dato.
5. **Ejecutar la aplicación:** abrir el proyecto en IntelliJ y ejecutar `com.sistema.reparaciones.Main`, o desde la terminal con `mvn javafx:run`.

### Configuración de la conexión

La aplicación lee estas variables de entorno; si no existen, usa el valor por defecto:

| Variable | Valor por defecto |
|---|---|
| `DB_URL` | `jdbc:postgresql://localhost:5432/sistema_reparaciones` |
| `DB_USER` | `programador` |
| `DB_PASSWORD` | `programador123` |

En IntelliJ se pueden definir en *Run > Edit Configurations > Environment variables*, por ejemplo `DB_PASSWORD=mi_clave`.

### Acceso a la aplicación

Usuario `admin` — contraseña `Admin123`. Si aparece "Acceso Denegado" con las credenciales correctas, revisa que la base esté creada y que la conexión (tabla anterior) sea válida: el mensaje es el mismo cuando no se puede conectar.

## Módulos de la aplicación

| Pantalla | Qué permite |
|---|---|
| Clientes | Alta, consulta, modificación y baja de clientes |
| Equipos | CRUD de equipos, ligados a un cliente |
| Técnicos | CRUD de técnicos y su especialidad |
| Piezas | CRUD del catálogo de piezas |
| Reparaciones | CRUD de reparaciones; iniciar, finalizar y administrar las piezas usadas de la reparación seleccionada. Una reparación que tiene piezas usadas registradas no se puede eliminar (lo impide la llave foránea de `detalle_reparacion`) |
| Reportes | Informes (ver más abajo) |

Si una operación falla (dato duplicado, valor fuera de rango, registro con dependencias), la aplicación muestra un mensaje claro y no guarda nada.

## Procesos de negocio

1. **Registrar pieza usada** (*Reparaciones > Piezas usadas...*): agrega o quita una pieza de una reparación y recalcula automáticamente `costo_total = costo_mano_obra + suma de subtotales`. No permite modificar reparaciones ya terminadas.
2. **Iniciar reparación:** solo una reparación *Pendiente* pasa a *En proceso* y se registra la fecha de inicio.
3. **Finalizar reparación:** solo una reparación *En proceso* pasa a *Terminada*, se registra la fecha de finalización. El costo total ya se mantiene actualizado al registrar o quitar piezas.

## Manejo de transacciones

Todas las operaciones que modifican datos usan transacciones JDBC explícitas: `setAutoCommit(false)`, `commit()` al terminar y `rollback()` si ocurre cualquier error. Cuando la base de datos rechaza una operación (por ejemplo, al registrar piezas usadas), el error se convierte en una `DAOException` con un mensaje comprensible que la interfaz muestra al usuario.

Ejemplo (`DetalleReparacionDAO.registrarPiezaUsada`), tres pasos que se confirman o se deshacen juntos:

```java
conn.setAutoCommit(false);
String estado = ReparacionesDAO.estadoBloqueado(conn, reparacionId); // SELECT ... FOR UPDATE
if ("Terminada".equals(estado)) throw new DAOException("No se pueden agregar piezas ...");
// 1) INSERT en detalle_reparacion con subtotal = precio * cantidad
// 2) UPDATE reparacion SET costo_total = costo_mano_obra + SUM(subtotal)
conn.commit();                       // todo bien
// catch -> conn.rollback();         // cualquier fallo: no queda nada a medias
```

Las demás operaciones (altas, modificaciones y bajas de cada módulo, e iniciar y finalizar reparaciones) usan el mismo esquema: si la base rechaza la operación se ejecuta `rollback()` y no se guarda nada.

## Informes

| Informe | Pantalla | Contenido |
|---|---|---|
| Reparaciones por estado | Reportes | Cantidad de reparaciones Pendientes, En proceso y Terminadas |
| Reparaciones por técnico | Reporte por técnico | Por técnico: total y desglose por estado |
| Historial y costos | Historial y costos | Historial de reparaciones con costos de mano de obra y total |
| Piezas utilizadas | Reporte de piezas | Piezas usadas por reparación, con cantidades, precios, subtotales y total |

## Base de datos

7 tablas: `cliente`, `equipo`, `tecnico`, `reparacion`, `pieza`, `detalle_reparacion` y `usuario`. Integridad referencial con llaves foráneas, restricciones `CHECK` (estado, cantidades, costos y tiempo estimado), `UNIQUE` (correo y nombre de usuario) y valores por defecto (costos en 0). El detalle completo está en `docs/E01_Documento_de_diseno.pdf` (secciones 12 a 15).

## Estructura del código

```
src/main/java/com/sistema/reparaciones/
  Main.java, Aplicacion.java      arranque y conexión
  UsuarioDAO.java, EncriptarPassword.java   inicio de sesión (bcrypt)
  controller/                     controladores de las pantallas FXML
  dao/                            acceso a datos, consultas y transacciones
  database/Conexion.java          conexión JDBC
  model/                          clases del modelo
src/main/resources/fxml/          pantallas
sql/                              scripts de la base de datos
docs/                             documento de diseño, ERD y evidencias
```
