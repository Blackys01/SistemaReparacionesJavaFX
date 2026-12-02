package com.sistema.reparaciones.dao;
import com.sistema.reparaciones.database.Conexion;
import com.sistema.reparaciones.model.Equipo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
public class EquipoDAO {
    private Conexion conexion;
    public EquipoDAO(Conexion conexion) {
        this.conexion = conexion;
    }
    public ArrayList<Equipo> obtenerEquipos() {
        ArrayList<Equipo> equipos = new ArrayList<>();
        String sql = "SELECT e.equipo_id, e.cliente_id, c.nombre AS nombre_cliente, e.tipo_equipo, e.marca, e.modelo, e.descripcion FROM equipo e INNER JOIN cliente c ON e.cliente_id = c.cliente_id";
        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int equipoId = rs.getInt("equipo_id");
                int clienteId = rs.getInt("cliente_id");
                String tipoEquipo = rs.getString("tipo_equipo");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                String descripcion = rs.getString("descripcion");
                String nombreCliente = rs.getString("nombre_cliente");
                Equipo equipo = new Equipo(equipoId, clienteId, tipoEquipo, marca, modelo, descripcion);
                equipo.setNombreCliente(nombreCliente);
                equipos.add(equipo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return equipos;
    }
    public void insertarEquipo(int clienteId, String tipoEquipo, String marca, String modelo, String descripcion) {
        String sql = "INSERT INTO equipo (cliente_id, tipo_equipo, marca, modelo, descripcion) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = conexion.Conectar();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, clienteId);
                ps.setString(2, tipoEquipo);
                ps.setString(3, marca);
                ps.setString(4, modelo);
                ps.setString(5, descripcion);
                ps.executeUpdate();
            }
            conn.commit();
            System.out.println("Transacción de inserción de equipo confirmada.");
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                    System.out.println("Transacción de inserción de equipo revertida.");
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
                e.printStackTrace();
            }
        }
    }
    public void actualizarEquipo(int equipoId, int clienteId, String tipoEquipo, String marca, String modelo, String descripcion) {
        String sql = "UPDATE equipo SET cliente_id = ?, tipo_equipo = ?, " +
                "marca = ?, modelo = ?, descripcion = ? WHERE equipo_id = ?";
        Connection conn = null;
        try {
            conn = conexion.Conectar();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, clienteId);
                ps.setString(2, tipoEquipo);
                ps.setString(3, marca);
                ps.setString(4, modelo);
                ps.setString(5, descripcion);
                ps.setInt(6, equipoId);
                ps.executeUpdate();
            }
            conn.commit();
            System.out.println("Transacción de actualización de equipo confirmada.");
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                    System.out.println("Transacción de actualización de equipo revertida.");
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
                e.printStackTrace();
            }
        }
    }
    public void eliminarEquipo(int equipoId) {
        String sql = "DELETE FROM equipo WHERE equipo_id = ?";
        Connection conn = null;
        try {
            conn = conexion.Conectar();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, equipoId);
                ps.executeUpdate();
            }
            conn.commit();
            System.out.println("Transacción de eliminación de equipo confirmada.");
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                    System.out.println("Transacción de eliminación de equipo revertida.");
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
                e.printStackTrace();
            }
        }
    }
}