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
            e.printStackTrace();
        }
        return reparaciones;
    }
    public void insertarReparacion(int equipoId, int tecnicoId, java.time.LocalDate fechaIngreso, java.time.LocalDate fechaInicio, java.time.LocalDate fechaFinalizacion, int tiempoEstimado, String estado, String tipoReparacion, String problemaReportado, String estadoFisicoIngreso, java.math.BigDecimal costoManoObra, java.math.BigDecimal costoTotal) {
        String sql = "INSERT INTO reparacion (equipo_id, tecnico_id, fecha_ingreso, fecha_inicio, fecha_finalizacion, tiempo_estimado, estado, tipo_reparacion, problema_reportado, estado_fisico_ingreso, costo_mano_obra, costo_total) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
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
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void actualizarReparacion(int reparacionId, int equipoId, int tecnicoId, java.time.LocalDate fechaIngreso, java.time.LocalDate fechaInicio, java.time.LocalDate fechaFinalizacion, int tiempoEstimado, String estado, String tipoReparacion, String problemaReportado, String estadoFisicoIngreso, java.math.BigDecimal costoManoObra, java.math.BigDecimal costoTotal) {
        String sql = "UPDATE reparacion SET equipo_id = ?, tecnico_id = ?, fecha_ingreso = ?, fecha_inicio = ?, fecha_finalizacion = ?, tiempo_estimado = ?, estado = ?, tipo_reparacion = ?, problema_reportado = ?, estado_fisico_ingreso = ?, costo_mano_obra = ?, costo_total = ? WHERE reparacion_id = ?";
        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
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
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void eliminarReparacion(int reparacionId) {
        String sql = "DELETE FROM reparacion WHERE reparacion_id = ?";
        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, reparacionId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}