package com.sistema.reparaciones.controller;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.sistema.reparaciones.database.Conexion;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
public class PrincipalController {
    @FXML private Button btnClientes;
    @FXML private Button btnEquipos;
    @FXML private Button btnTecnicos;
    @FXML private Button btnReparaciones;
    @FXML private Button btnReportes;
    @FXML private Button btnReporteTecnico;
    @FXML private Button btnHistorial;
    @FXML private Button btnPiezas;
    @FXML private Button btnReportePiezas;
    private Conexion conexion;
    public void setConexion(Conexion conexion) {
        this.conexion = conexion;
    }
    @FXML
    private void abrirClientes() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Cliente.fxml"));
            Parent root = loader.load();
            ClienteController controller = loader.getController();
            controller.configurarConexion(conexion);
            Stage ventanaPrincipal = (Stage) btnClientes.getScene().getWindow();
            controller.configurarVentanaPrincipal(ventanaPrincipal);
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Clientes");
            stage.show();
            ventanaPrincipal.hide();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void abrirEquipos() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Equipo.fxml"));
            Parent root = loader.load();
            EquipoController controller = loader.getController();
            controller.configurarConexion(conexion);
            Stage ventanaPrincipal = (Stage) btnEquipos.getScene().getWindow();
            controller.configurarVentanaPrincipal(ventanaPrincipal);
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Equipos");
            stage.show();
            ventanaPrincipal.hide();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void abrirTecnicos() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Tecnico.fxml"));
            Parent root = loader.load();
            TecnicoController controller = loader.getController();
            controller.configurarConexion(conexion);
            Stage ventanaPrincipal = (Stage) btnTecnicos.getScene().getWindow();
            controller.configurarVentanaPrincipal(ventanaPrincipal);
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Técnicos");
            stage.show();
            ventanaPrincipal.hide();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void abrirReparaciones() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Reparaciones.fxml"));
            Parent root = loader.load();
            ReparacionesController controller = loader.getController();
            controller.configurarConexion(conexion);
            Stage ventanaPrincipal = (Stage) btnReparaciones.getScene().getWindow();
            controller.configurarVentanaPrincipal(ventanaPrincipal);
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Reparaciones");
            stage.show();
            ventanaPrincipal.hide();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void abrirReporteEstado() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/ReporteEstado.fxml"));
            Parent root = loader.load();
            ReporteEstadoController controller = loader.getController();
            controller.configurarConexion(conexion);
            Stage ventanaPrincipal = (Stage) btnReportes.getScene().getWindow();
            // Pasar la referencia de la ventana principal
            controller.configurarVentanaPrincipal(ventanaPrincipal);
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Reporte de reparaciones por estado");
            stage.show();
            ventanaPrincipal.hide();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void abrirReporteTecnico() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/ReporteTecnico.fxml"));
            Parent root = loader.load();
            ReporteTecnicoController controller = loader.getController();
            controller.configurarConexion(conexion);
            Stage ventanaPrincipal = (Stage) btnReporteTecnico.getScene().getWindow();
            controller.configurarVentanaPrincipal(ventanaPrincipal);
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Reporte de reparaciones por técnico");
            stage.show();
            ventanaPrincipal.hide();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void abrirHistorial() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/HistorialReparaciones.fxml"));
            Parent root = loader.load();
            HistorialReparacionesController controller = loader.getController();
            controller.configurarConexion(conexion);
            Stage ventanaPrincipal = (Stage) btnHistorial.getScene().getWindow();
            controller.configurarVentanaPrincipal(ventanaPrincipal);
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Historial de reparaciones y costos");
            stage.show();
            ventanaPrincipal.hide();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void abrirPiezas() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Pieza.fxml"));
            Parent root = loader.load();
            PiezaController controller = loader.getController();
            controller.configurarConexion(conexion);
            Stage ventanaPrincipal = (Stage) btnPiezas.getScene().getWindow();
            controller.configurarVentanaPrincipal(ventanaPrincipal);
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Piezas");
            stage.show();
            ventanaPrincipal.hide();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void abrirReportePiezas() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/ReportePiezas.fxml"));
            Parent root = loader.load();
            ReportePiezasController controller = loader.getController();
            controller.configurarConexion(conexion);
            Stage ventanaPrincipal = (Stage) btnReportePiezas.getScene().getWindow();
            controller.configurarVentanaPrincipal(ventanaPrincipal);
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Reporte de piezas utilizadas");
            stage.show();
            ventanaPrincipal.hide();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
