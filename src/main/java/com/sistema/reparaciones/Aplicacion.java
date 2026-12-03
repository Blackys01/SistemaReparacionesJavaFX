
package com.sistema.reparaciones;

import com.sistema.reparaciones.controller.LoginController;
import com.sistema.reparaciones.database.Conexion;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Aplicacion extends Application {
    @Override
    public void start(Stage ventana) throws Exception {
        FXMLLoader cargar = new FXMLLoader();
        cargar.setLocation(getClass().getResource("/fxml/Login.fxml"));
        Parent raiz = cargar.load();
        Scene contenedor = new Scene(raiz);
        // Obtener credenciales desde las variables de entorno
        String url = System.getenv("DB_URL");
        String usuario = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");
        // Comprobar que las variables estén configuradas
        if (url == null || usuario == null || password == null) {
            throw new IllegalStateException(
                    "Faltan las variables de entorno de la base de datos."
            );
        }
        // Crear conexión
        Conexion conexion = new Conexion(url, usuario, password);
        LoginController controller = cargar.getController();
        controller.setConexion(conexion);
        ventana.setScene(contenedor);
        ventana.show();
    }
}
