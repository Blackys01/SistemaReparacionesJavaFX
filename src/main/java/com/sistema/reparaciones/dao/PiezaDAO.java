package com.sistema.reparaciones.dao;

import com.sistema.reparaciones.database.Conexion;
import com.sistema.reparaciones.model.Pieza;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PiezaDAO {
    private Conexion conexion;

    public PiezaDAO(Conexion conexion) {
        this.conexion = conexion;
    }

    public ArrayList<Pieza> obtenerPiezas() {
        ArrayList<Pieza> piezas = new ArrayList<>();
        String sql = "SELECT pieza_id, nombre, descripcion FROM pieza ORDER BY pieza_id";
        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                piezas.add(new Pieza(rs.getInt("pieza_id"), rs.getString("nombre"), rs.getString("descripcion")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return piezas;
    }

    public void insertarPieza(String nombre, String descripcion) {
        ejecutar("INSERT INTO pieza (nombre, descripcion) VALUES (?, ?)", nombre, descripcion, null);
    }

    public void actualizarPieza(int piezaId, String nombre, String descripcion) {
        ejecutar("UPDATE pieza SET nombre = ?, descripcion = ? WHERE pieza_id = ?", nombre, descripcion, piezaId);
    }

    public void eliminarPieza(int piezaId) {
        ejecutar("DELETE FROM pieza WHERE pieza_id = ?", null, null, piezaId);
    }

    // Ejecuta una sola sentencia dentro de una transaccion (commit / rollback)
    private void ejecutar(String sql, String nombre, String descripcion, Integer id) {
        Connection conn = null;
        try {
            conn = conexion.Conectar();
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                if (sql.startsWith("DELETE")) {
                    ps.setInt(1, id);
                } else {
                    ps.setString(1, nombre);
                    ps.setString(2, descripcion);
                    if (id != null) {
                        ps.setInt(3, id);
                    }
                }
                ps.executeUpdate();
            }
            conn.commit();
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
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
