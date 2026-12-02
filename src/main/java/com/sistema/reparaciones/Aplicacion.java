package com.sistema.reparaciones;
import com.sistema.reparaciones.controller.LoginController;
import com.sistema.reparaciones.database.Conexion;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class Aplicacion extends Application {
    @Override
    public void start(Stage ventana) throws Exception {
        FXMLLoader cargar = new FXMLLoader();
        cargar.setLocation(getClass().getResource("/fxml/Login.fxml"));
        Parent raiz = cargar.load();
        Scene contenedor = new Scene(raiz);
        ventana.setScene(contenedor);
        String url = valor("DB_URL", "jdbc:postgresql://localhost:5432/sistema_reparaciones");
        System.out.println("URL"+ url);
        String usuario = valor("DB_USER", "programador");
        System.out.println("user"+ usuario);
        String password = valor("DB_PASSWORD", "programador123");
        System.out.println("password configurada"+ (password != null) );
        Conexion conexion = new Conexion(url, usuario, password);
        LoginController controller = cargar.getController();
        controller.setConexion(conexion);
        ventana.show();

        }

    // Lee una variable de entorno; si no existe usa el valor por defecto
    // (el mismo que crea 01_crear_base_y_tablas.sql).
    private static String valor(String variable, String porDefecto) {
        String v = System.getenv(variable);
        return (v == null || v.isBlank()) ? porDefecto : v;
    }

    }

