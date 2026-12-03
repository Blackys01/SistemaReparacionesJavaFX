package com.sistema.reparaciones.dao;

import com.sistema.reparaciones.database.Conexion;
import com.sistema.reparaciones.model.Reparaciones;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ReparacionesDAO {
    private Conexion conexion;

    public ReparacionesDAO(Conexion conexion) {
        this.conexion = conexion;
    }

    public ArrayList<Reparaciones> obtenerReparaciones() {
        ArrayList<Reparaciones> reparaciones = new ArrayList<>();
        String sql = "SELECT * FROM reparacion";
        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Reparaciones reparacion = new Reparaciones(
                        rs.getInt("reparacion_id"),
                        rs.getInt("equipo_id"),
                        rs.getInt("tecnico_id"),
                        rs.getDate("fecha_ingreso").toLocalDate(),
                        rs.getDate("fecha_inicio") != null ? rs.getDate("fecha_inicio").toLocalDate() : null,
                        rs.getDate("fecha_finalizacion") != null ? rs.getDate("fecha_finalizacion").toLocalDate() : null,
                        rs.getInt("tiempo_estimado"),
                        rs.getString("estado"),
                        rs.getString("tipo_reparacion"),
                        rs.getString("problema_reportado"),
                        rs.getString("estado_fisico_ingreso"),
                        rs.getBigDecimal("costo_mano_obra"),
                        rs.getBigDecimal("costo_total")
                );
                reparaciones.add(reparacion);
            }
        } catch (SQLException e) {
            throw DAOException.de(e);
        }
        return reparaciones;
    }

    public void insertarReparacion(int equipoId, int tecnicoId, java.time.LocalDate fechaIngreso,
                                   java.time.LocalDate fechaInicio, java.time.LocalDate fechaFinalizacion,
                                   int tiempoEstimado, String estado, String tipoReparacion, String problemaReportado,
                                   String estadoFisicoIngreso, java.math.BigDecimal costoManoObra, java.math.BigDecimal costoTotal) {
        String sql = "INSERT INTO reparacion (equipo_id, tecnico_id, fecha_ingreso," +
                " fecha_inicio, fecha_finalizacion, tiempo_estimado, estado, tipo_reparacion, problema_reportado," +
                " estado_fisico_ingreso, costo_mano_obra, costo_total) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = conexion.Conectar();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, equipoId);
                ps.setInt(2, tecnicoId);
                ps.setDate(3, java.sql.Date.valueOf(fechaIngreso));
                ps.setDate(4, fechaInicio != null ? java.sql.Date.valueOf(fechaInicio) : null);
                ps.setDate(5, fechaFinalizacion != null ? java.sql.Date.valueOf(fechaFinalizacion) : null);
                ps.setInt(6, tiempoEstimado);
                ps.setString(7, estado);
                ps.setString(8, tipoReparacion);
                ps.setString(9, problemaReportado);
                ps.setString(10, estadoFisicoIngreso);
                ps.setBigDecimal(11, costoManoObra);
                ps.setBigDecimal(12, costoTotal);
                ps.executeUpdate();
            }
            conn.commit();
            System.out.println("Transacción confirmada.");
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                    System.out.println("Transacción revertida.");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            throw DAOException.de(e);
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                throw DAOException.de(e);
            }
        }
    }

    public void actualizarReparacion(int reparacionId, int equipoId, int tecnicoId, java.time.LocalDate fechaIngreso,
                                     java.time.LocalDate fechaInicio, java.time.LocalDate fechaFinalizacion,
                                     int tiempoEstimado, String estado, String tipoReparacion, String problemaReportado,
                                     String estadoFisicoIngreso, java.math.BigDecimal costoManoObra, java.math.BigDecimal costoTotal) {
        String sql = "UPDATE reparacion SET equipo_id = ?, tecnico_id = ?, fecha_ingreso = ?, fecha_inicio = ?, " +
                "fecha_finalizacion = ?, tiempo_estimado = ?, estado = ?, tipo_reparacion = ?, problema_reportado = ?," +
                " estado_fisico_ingreso = ?, costo_mano_obra = ?, costo_total = ? WHERE reparacion_id = ?";
        Connection conn = null;
        try {
            conn = conexion.Conectar();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, equipoId);
                ps.setInt(2, tecnicoId);
                ps.setDate(3, java.sql.Date.valueOf(fechaIngreso));
                ps.setDate(4, fechaInicio != null ? java.sql.Date.valueOf(fechaInicio) : null);
                ps.setDate(5, fechaFinalizacion != null ? java.sql.Date.valueOf(fechaFinalizacion) : null);
                ps.setInt(6, tiempoEstimado);
                ps.setString(7, estado);
                ps.setString(8, tipoReparacion);
                ps.setString(9, problemaReportado);
                ps.setString(10, estadoFisicoIngreso);
                ps.setBigDecimal(11, costoManoObra);
                ps.setBigDecimal(12, costoTotal);
                ps.setInt(13, reparacionId);
                ps.executeUpdate();
            }
            conn.commit();
            System.out.println("Transacción de actualización confirmada.");
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                    System.out.println("Transacción de actualización revertida.");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();

        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void eliminarReparacion(int reparacionId) {
        String sql = "DELETE FROM reparacion WHERE reparacion_id = ?";
        Connection conn = null;
        try {
            conn = conexion.Conectar();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, reparacionId);
                ps.executeUpdate();
            }
            conn.commit();
            System.out.println("Transacción de eliminación confirmada.");
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                    System.out.println("Transacción de eliminación revertida.");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    public ArrayList<String[]> obtenerReparacionesPorEstado() {
        ArrayList<String[]> resultados = new ArrayList<>();
        String sql = "SELECT estado, COUNT(*) AS cantidad " +
                "FROM reparacion " +
                "GROUP BY estado " +
                "ORDER BY estado";
        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String estado = rs.getString("estado");
                String cantidad = String.valueOf(rs.getInt("cantidad"));

                resultados.add(new String[]{estado, cantidad});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultados;
    }
    public ArrayList<String[]> obtenerReparacionesPorTecnico() {
        ArrayList<String[]> resultados = new ArrayList<>();
        String sql = "SELECT tecnico_id, " +
                "COUNT(*) AS total, " +
                "COUNT(*) FILTER (WHERE estado = 'Pendiente') AS pendientes, " +
                "COUNT(*) FILTER (WHERE estado = 'En proceso') AS en_proceso, " +
                "COUNT(*) FILTER (WHERE estado = 'Terminada') AS terminadas, " +
                "COUNT(*) FILTER (WHERE estado = 'Cancelada') AS canceladas " +
                "FROM reparacion " +
                "GROUP BY tecnico_id " +
                "ORDER BY tecnico_id";
        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                resultados.add(new String[]{
                        String.valueOf(rs.getInt("tecnico_id")),
                        String.valueOf(rs.getInt("total")),
                        String.valueOf(rs.getInt("pendientes")),
                        String.valueOf(rs.getInt("en_proceso")),
                        String.valueOf(rs.getInt("terminadas")),
                        String.valueOf(rs.getInt("canceladas"))
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultados;
    }
    public ArrayList<String[]> obtenerHistorialReparaciones() {
        ArrayList<String[]> resultados = new ArrayList<>();
        String sql = "SELECT r.reparacion_id, " +
                "c.nombre AS cliente, " +
                "CONCAT(e.marca, ' ', e.modelo) AS equipo, " +
                "t.nombre AS tecnico, " +
                "r.tipo_reparacion, " +
                "r.fecha_ingreso, " +
                "r.fecha_finalizacion, " +
                "r.estado, " +
                "r.costo_mano_obra, " +
                "r.costo_total " +
                "FROM reparacion r " +
                "INNER JOIN equipo e ON r.equipo_id = e.equipo_id " +
                "INNER JOIN cliente c ON e.cliente_id = c.cliente_id " +
                "INNER JOIN tecnico t ON r.tecnico_id = t.tecnico_id " +
                "ORDER BY r.reparacion_id";

        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                resultados.add(new String[]{
                        String.valueOf(rs.getInt("reparacion_id")),
                        rs.getString("cliente"),
                        rs.getString("equipo"),
                        rs.getString("tecnico"),
                        rs.getString("tipo_reparacion"),
                        rs.getDate("fecha_ingreso") != null
                                ? rs.getDate("fecha_ingreso").toString() : "",
                        rs.getDate("fecha_finalizacion") != null
                                ? rs.getDate("fecha_finalizacion").toString() : "",
                        rs.getString("estado"),
                        rs.getBigDecimal("costo_mano_obra") != null
                                ? rs.getBigDecimal("costo_mano_obra").toString() : "0",
                        rs.getBigDecimal("costo_total") != null
                                ? rs.getBigDecimal("costo_total").toString() : "0"
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultados;
    }
    public static String estadoBloqueado(Connection conn, int reparacionId)
            throws SQLException {
        String sql = "SELECT estado FROM reparacion " +
                "WHERE reparacion_id = ? FOR UPDATE";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, reparacionId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new DAOException("La reparación no existe.");
                }
                return rs.getString("estado");
            }
        }
    }
    public static void recalcularTotal(Connection conn, int reparacionId)
            throws SQLException {
        String sql = "UPDATE reparacion SET costo_total = " +
                "costo_mano_obra + COALESCE((" +
                "SELECT SUM(subtotal) FROM detalle_reparacion " +
                "WHERE reparacion_id = ?), 0) " +
                "WHERE reparacion_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, reparacionId);
            ps.setInt(2, reparacionId);
            ps.executeUpdate();
        }
    }
    public static void rollbackSilencioso(Connection conn) {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    public static void cerrarSilencioso(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}