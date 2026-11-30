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
        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, especialidad);
            ps.setString(3, telefono);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void actualizarTecnico(int tecnicoId, String nombre, String especialidad, String telefono) {
        String sql = "UPDATE tecnico SET nombre = ?, especialidad = ?, telefono = ? WHERE tecnico_id = ?";
        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, especialidad);
            ps.setString(3, telefono);
            ps.setInt(4, tecnicoId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void eliminarTecnico(int tecnicoId) {
        String sql = "DELETE FROM tecnico WHERE tecnico_id = ?";
        try (Connection conn = conexion.Conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, tecnicoId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}