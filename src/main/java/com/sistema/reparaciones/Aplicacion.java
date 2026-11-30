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
        String url = System.getenv("DB_URL" );
        System.out.println("URL"+ url);
        String usuario = System.getenv("DB_USER");
        System.out.println("user"+ usuario);
        String password = System.getenv("DB_PASSWORD");
        System.out.println("password configurada"+ (password != null) );
        Conexion conexion = new Conexion(url, usuario, password);
        LoginController controller = cargar.getController();
        controller.setConexion(conexion);
        ventana.show();

        }

    }

