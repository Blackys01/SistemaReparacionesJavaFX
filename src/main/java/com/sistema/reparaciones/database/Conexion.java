package com.sistema.reparaciones.database;


import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;


public class Conexion {
    private String url;
    private String usuario;
    private String password;

    public Conexion(String url, String usuario, String password) {
        this.url = url;
        this.usuario = usuario;
        this.password = password;
    }

    private Connection conn;

    // intenta establecer la conexion
    public Connection Conectar() throws SQLException {
        conn = DriverManager.getConnection(url, usuario, password);
        return conn;
    }

    //comprueba si se consiguio establecer la conexion y muestra el resultado
    public void probarConexion() {
        try {
            conn = Conectar();
            if (conn != null) {
                System.out.println("hay conexion");
            } else {
                System.out.println("no hay conexion");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //cierra la conexion
    public void cerrarConexion() {
        try {
            if (conn != null) {
                conn.close();
                System.out.println("conexion cerrada");
                conn = null;

            } else {
                System.out.println("No hay conexion activa por cerrar");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}





