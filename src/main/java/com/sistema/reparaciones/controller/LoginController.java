package com.sistema.reparaciones.controller;
import com.sistema.reparaciones.database.Conexion;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import com.sistema.reparaciones.UsuarioDAO;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import com.sistema.reparaciones.controller.PrincipalController;
public class LoginController {
    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private Button btnIniciarSesion;


    @FXML
    private void iniciarSesion() {
        String nombreUsuario = txtUsuario.getText().trim();
        String password = txtPassword.getText();
 UsuarioDAO usuarioDAO = new UsuarioDAO(conexion);
        if (usuarioDAO.validarUsuario(nombreUsuario,password)) {
            try {
                FXMLLoader cargar = new FXMLLoader(getClass().getResource("/fxml/Principal.fxml"));
                Parent raiz = cargar.load();
                PrincipalController principalController = cargar.getController();
                principalController.setConexion(conexion);
                Stage ventana = (Stage) btnIniciarSesion.getScene().getWindow();
                ventana.setScene(new Scene(raiz));
                ventana.setTitle("Sistema de reparaciones");
            }catch (IOException e){
                mostrarAlerta("Error", "No se pudo  abrir la ventana principal", Alert.AlertType.ERROR);
                e.printStackTrace();
            }
        }else{
            mostrarAlerta("Datos","Acceso Denegado", Alert.AlertType.WARNING);
        }


    }
    private Conexion conexion;
    public void setConexion(Conexion conexion) {
        this.conexion = conexion;

    }
    // se hiso este metodo para no estar creando las alertas una por una
    public void mostrarAlerta(String titulo,String mensaje,Alert.AlertType tipo){
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();


    }
}

