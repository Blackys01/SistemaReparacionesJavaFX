package com.sistema.reparaciones;

import com.sistema.reparaciones.database.Conexion;
import javafx.scene.control.Alert;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {
    private Conexion conexion;
    private EncriptarPassword encriptarPassword;

    public UsuarioDAO(Conexion conexion) {
        this.conexion = conexion;
        this.encriptarPassword = new EncriptarPassword();
    }

    public boolean insertarAdministrador(String nombreUsuario, String password) {
        String sql = "INSERT INTO usuario(nombre_usuario, password_hash) VALUES(?,?)";
        try {
            Connection conn = conexion.Conectar();
            PreparedStatement ps = conn.prepareStatement(sql);
            String hash = encriptarPassword.generarHash(password);
            ps.setString(1, nombreUsuario);
            ps.setString(2, hash);
            ps.executeUpdate();
            ps.close();
            return true;

        } catch (SQLException e) {
            System.out.println("Error al registrar administrador:" + e.getMessage());
            return false;
        }
    }

    public boolean validarUsuario(String nombreUsuario, String password) {
        String sql = "SELECT password_hash FROM usuario WHERE nombre_usuario = ?";
        try (Connection conn = conexion.Conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombreUsuario);
            try (ResultSet resultado = ps.executeQuery()) {
                if (resultado.next()) {
                    String hash = resultado.getString("password_hash");
                    return encriptarPassword.verificarpassword(password, hash);
                }
                return false;

            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}