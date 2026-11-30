
package com.sistema.reparaciones.controller;

import com.sistema.reparaciones.dao.ReparacionesDAO;
import com.sistema.reparaciones.database.Conexion;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.util.ArrayList;

public class ReporteTecnicoController {
    @FXML
    private TableView<String[]> tablaReporte;
    @FXML
    private TableColumn<String[], String> colTecnico;
    @FXML
    private TableColumn<String[], String> colTotal;
    @FXML
    private TableColumn<String[], String> colPendientes;
    @FXML
    private TableColumn<String[], String> colEnProceso;
    @FXML
    private TableColumn<String[], String> colTerminadas;
    @FXML
    private TableColumn<String[], String> colCanceladas;

    private Conexion conexion;
    private ReparacionesDAO reparacionesDAO;
    private Stage ventanaPrincipal;

    public void configurarConexion(Conexion conexion) {
        this.conexion = conexion;
        this.reparacionesDAO = new ReparacionesDAO(conexion);
        actualizarReporte();
    }
    public void configurarVentanaPrincipal(Stage ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
    }
    @FXML
    public void initialize() {
        colTecnico.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[0]));
        colTotal.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[1]));
        colPendientes.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[2]));
        colEnProceso.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[3]));
        colTerminadas.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[4]));
        colCanceladas.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[5]));
    }
    @FXML
    public void actualizarReporte() {
        if (reparacionesDAO == null) {
            return;
        }
        ArrayList<String[]> resultados =
                reparacionesDAO.obtenerReparacionesPorTecnico();
        tablaReporte.getItems().clear();
        tablaReporte.getItems().addAll(resultados);
    }
    @FXML
    public void volver() {
        tablaReporte.getScene().getWindow().hide();
        if (ventanaPrincipal != null) {
            ventanaPrincipal.show();
        }
    }
}
