package com.sistema.reparaciones.dao;

import com.sistema.reparaciones.database.Conexion;
import com.sistema.reparaciones.model.DetalleReparacion;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DetalleReparacionDAO {
    private Conexion conexion;

    public DetalleReparacionDAO(Conexion conexion) {
        this.conexion = conexion;
    }

    public ArrayList<DetalleReparacion> obtenerPorReparacion(int reparacionId) {
        ArrayList<DetalleReparacion> lista = new ArrayList<>();
        String sql = "SELECT d.detalle_id, d.reparacion_id, d.pieza_id, p.nombre, d.cantidad, " +
                "d.motivo_cambio, d.precio_unitario, d.subtotal " +
                "FROM detalle_reparacion d INNER JOIN pieza p ON d.pieza_id = p.pieza_id " +
                "WHERE d.reparacion_id = ? ORDER BY d.detalle_id";
        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, reparacionId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new DetalleReparacion(
                            rs.getInt("detalle_id"), rs.getInt("reparacion_id"), rs.getInt("pieza_id"),
                            rs.getString("nombre"), rs.getInt("cantidad"), rs.getString("motivo_cambio"),
                            rs.getBigDecimal("precio_unitario"), rs.getBigDecimal("subtotal")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    /**
     * PROCESO DE NEGOCIO 1: registrar una pieza usada en una reparacion.
     * En UNA sola transaccion: (1) bloquea la reparacion y valida que no este terminada,
     * (2) inserta el detalle con su subtotal y (3) recalcula el costo_total de la reparacion.
     * Si cualquier paso falla se hace rollback de todo.
     */
    public void registrarPiezaUsada(int reparacionId, int piezaId, int cantidad,
                                    String motivoCambio, BigDecimal precioUnitario) {
        Connection conn = null;
        try {
            conn = conexion.Conectar();
            conn.setAutoCommit(false);

            String estado = ReparacionesDAO.estadoBloqueado(conn, reparacionId);
            if ("Terminada".equals(estado)) {
                throw new DAOException("No se pueden agregar piezas a una reparación que ya está Terminada.");
            }

            String sql = "INSERT INTO detalle_reparacion " +
                    "(reparacion_id, pieza_id, cantidad, motivo_cambio, precio_unitario, subtotal) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, reparacionId);
                ps.setInt(2, piezaId);
                ps.setInt(3, cantidad);
                ps.setString(4, motivoCambio);
                ps.setBigDecimal(5, precioUnitario);
                ps.setBigDecimal(6, precioUnitario.multiply(BigDecimal.valueOf(cantidad)));
                ps.executeUpdate();
            }

            ReparacionesDAO.recalcularTotal(conn, reparacionId);
            conn.commit();
        } catch (SQLException e) {
            ReparacionesDAO.rollbackSilencioso(conn);
            throw DAOException.de(e);
        } catch (DAOException e) {
            ReparacionesDAO.rollbackSilencioso(conn);
            throw e;
        } finally {
            ReparacionesDAO.cerrarSilencioso(conn);
        }
    }

    /** Elimina una pieza de la reparacion y recalcula el costo_total en la misma transaccion. */
    public void eliminarPiezaUsada(int detalleId) {
        Connection conn = null;
        try {
            conn = conexion.Conectar();
            conn.setAutoCommit(false);

            int reparacionId;
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT reparacion_id FROM detalle_reparacion WHERE detalle_id = ?")) {
                ps.setInt(1, detalleId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        throw new DAOException("El detalle ya no existe.");
                    }
                    reparacionId = rs.getInt(1);
                }
            }

            String estado = ReparacionesDAO.estadoBloqueado(conn, reparacionId);
            if ("Terminada".equals(estado)) {
                throw new DAOException("No se pueden quitar piezas de una reparación que ya está Terminada.");
            }

            try (PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM detalle_reparacion WHERE detalle_id = ?")) {
                ps.setInt(1, detalleId);
                ps.executeUpdate();
            }

            ReparacionesDAO.recalcularTotal(conn, reparacionId);
            conn.commit();
        } catch (SQLException e) {
            ReparacionesDAO.rollbackSilencioso(conn);
            throw DAOException.de(e);
        } catch (DAOException e) {
            ReparacionesDAO.rollbackSilencioso(conn);
            throw e;
        } finally {
            ReparacionesDAO.cerrarSilencioso(conn);
        }
    }

    /** Informe: piezas utilizadas en cada reparacion (con subtotales). */
    public ArrayList<String[]> obtenerReportePiezas() {
        ArrayList<String[]> resultados = new ArrayList<>();
        String sql = "SELECT r.reparacion_id, CONCAT(e.marca, ' ', e.modelo) AS equipo, p.nombre AS pieza, " +
                "d.cantidad, d.precio_unitario, d.subtotal, d.motivo_cambio " +
                "FROM detalle_reparacion d " +
                "INNER JOIN reparacion r ON d.reparacion_id = r.reparacion_id " +
                "INNER JOIN equipo e ON r.equipo_id = e.equipo_id " +
                "INNER JOIN pieza p ON d.pieza_id = p.pieza_id " +
                "ORDER BY r.reparacion_id, d.detalle_id";
        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                resultados.add(new String[]{
                        String.valueOf(rs.getInt("reparacion_id")),
                        rs.getString("equipo"),
                        rs.getString("pieza"),
                        String.valueOf(rs.getInt("cantidad")),
                        rs.getBigDecimal("precio_unitario").toString(),
                        rs.getBigDecimal("subtotal").toString(),
                        rs.getString("motivo_cambio")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultados;
    }

}
