package com.sistema.reparaciones.dao;
import com.sistema.reparaciones.database.Conexion;
import com.sistema.reparaciones.model.Tecnico;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
public class TecnicoDAO {
    private Conexion conexion;
    public TecnicoDAO(Conexion conexion) {
        this.conexion = conexion;
    }
    public ArrayList<Tecnico> obtenerTecnicos() {
        ArrayList<Tecnico> tecnicos = new ArrayList<>();
        String sql = "SELECT * FROM tecnico ORDER BY tecnico_id";
        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("tecnico_id");
                String nombre = rs.getString("nombre");
                String especialidad = rs.getString("especialidad");
                String telefono = rs.getString("telefono");
                Tecnico tecnico = new Tecnico(id, nombre, especialidad, telefono);
                tecnicos.add(tecnico);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tecnicos;
    }
    public void insertarTecnico(String nombre, String especialidad, String telefono) {
        String sql = "INSERT INTO tecnico (nombre, especialidad, telefono) VALUES (?, ?, ?)";
        Connection conn = null;
        try {
            conn = conexion.Conectar();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, nombre);
                ps.setString(2, especialidad);
                ps.setString(3, telefono);
                ps.executeUpdate();
            }
            conn.commit();
            System.out.println("Transacción de inserción de técnico confirmada.");
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                    System.out.println("Transacción de inserción de técnico revertida.");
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
    public void actualizarTecnico(int tecnicoId, String nombre, String especialidad, String telefono) {
        String sql = "UPDATE tecnico SET nombre = ?, especialidad = ?, telefono = ? WHERE tecnico_id = ?";
        Connection conn = null;
        try {
            conn = conexion.Conectar();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, nombre);
                ps.setString(2, especialidad);
                ps.setString(3, telefono);
                ps.setInt(4, tecnicoId);
                ps.executeUpdate();
            }
            conn.commit();
            System.out.println("Transacción de actualización de técnico confirmada.");
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                    System.out.println("Transacción de actualización de técnico revertida.");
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
    public void eliminarTecnico(int tecnicoId) {
        String sql = "DELETE FROM tecnico WHERE tecnico_id = ?";
        Connection conn = null;
        try {
            conn = conexion.Conectar();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, tecnicoId);
                ps.executeUpdate();
            }
            conn.commit();
            System.out.println("Transacción de eliminación de técnico confirmada.");
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                    System.out.println("Transacción de eliminación de técnico revertida.");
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