package com.sistema.reparaciones.controller;

import com.sistema.reparaciones.dao.ReparacionesDAO;
import com.sistema.reparaciones.database.Conexion;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.util.ArrayList;

public class ReporteEstadoController {
    @FXML
    private TableView<String[]> tablaReporte;
    @FXML
    private TableColumn<String[], String> colEstado;
    @FXML
    private TableColumn<String[], String> colCantidad;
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
        colEstado.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue()[0]));
        colCantidad.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue()[1]));
    }
    @FXML
    public void actualizarReporte() {
        if (reparacionesDAO == null) {
            return;
        }
        ArrayList<String[]> resultados =
                reparacionesDAO.obtenerReparacionesPorEstado();
        tablaReporte.getItems().clear();
        tablaReporte.getItems().addAll(resultados);
    }@FXML
    public void volver() {
        Stage actual = (Stage) tablaReporte.getScene().getWindow();
        actual.close();
        if (ventanaPrincipal != null) {
            ventanaPrincipal.show();
        }
    }
}
