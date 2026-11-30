
package com.sistema.reparaciones.controller;

import com.sistema.reparaciones.dao.ReparacionesDAO;
import com.sistema.reparaciones.database.Conexion;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.util.ArrayList;

public class HistorialReparacionesController {

    @FXML private TableView<String[]> tablaHistorial;

    @FXML private TableColumn<String[], String> colId;
    @FXML private TableColumn<String[], String> colCliente;
    @FXML private TableColumn<String[], String> colEquipo;
    @FXML private TableColumn<String[], String> colTecnico;
    @FXML private TableColumn<String[], String> colTipo;
    @FXML private TableColumn<String[], String> colIngreso;
    @FXML private TableColumn<String[], String> colFinalizacion;
    @FXML private TableColumn<String[], String> colEstado;
    @FXML private TableColumn<String[], String> colManoObra;
    @FXML private TableColumn<String[], String> colTotal;

    private Conexion conexion;
    private ReparacionesDAO reparacionesDAO;
    private Stage ventanaPrincipal;

    public void configurarConexion(Conexion conexion) {
        this.conexion = conexion;
        this.reparacionesDAO = new ReparacionesDAO(conexion);
        actualizarHistorial();
    }
    public void configurarVentanaPrincipal(Stage ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
    }
    @FXML
    public void initialize() {
        colId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[0]));
        colCliente.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[1]));
        colEquipo.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[2]));
        colTecnico.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[3]));
        colTipo.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue()[4]));
        colIngreso.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[5]));
        colFinalizacion.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[6]));
        colEstado.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[7]));
        colManoObra.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[8]));
        colTotal.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue()[9]));
    }
    @FXML
    public void actualizarHistorial() {
        if (reparacionesDAO == null) {
            return;
        }
        ArrayList<String[]> resultados =
                reparacionesDAO.obtenerHistorialReparaciones();
        tablaHistorial.getItems().clear();
        tablaHistorial.getItems().addAll(resultados);
    }
    @FXML
    public void volver() {
        tablaHistorial.getScene().getWindow().hide();
        if (ventanaPrincipal != null) {
            ventanaPrincipal.show();
        }
    }
}
