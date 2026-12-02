package com.sistema.reparaciones.controller;

import com.sistema.reparaciones.dao.DetalleReparacionDAO;
import com.sistema.reparaciones.database.Conexion;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.util.ArrayList;

public class ReportePiezasController {
    @FXML private TableView<String[]> tablaReporte;
    @FXML private TableColumn<String[], String> colReparacion;
    @FXML private TableColumn<String[], String> colEquipo;
    @FXML private TableColumn<String[], String> colPieza;
    @FXML private TableColumn<String[], String> colCantidad;
    @FXML private TableColumn<String[], String> colPrecio;
    @FXML private TableColumn<String[], String> colSubtotal;
    @FXML private TableColumn<String[], String> colMotivo;
    @FXML private Label lblTotal;

    private DetalleReparacionDAO detalleDAO;
    private Stage ventanaPrincipal;

    @FXML
    public void initialize() {
        colReparacion.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[0]));
        colEquipo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[1]));
        colPieza.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[2]));
        colCantidad.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[3]));
        colPrecio.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[4]));
        colSubtotal.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[5]));
        colMotivo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[6]));
    }

    public void configurarConexion(Conexion conexion) {
        detalleDAO = new DetalleReparacionDAO(conexion);
        actualizarReporte();
    }

    public void configurarVentanaPrincipal(Stage ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
    }

    @FXML
    public void actualizarReporte() {
        if (detalleDAO == null) {
            return;
        }
        ArrayList<String[]> resultados = detalleDAO.obtenerReportePiezas();
        tablaReporte.getItems().setAll(resultados);
        BigDecimal total = BigDecimal.ZERO;
        for (String[] fila : resultados) {
            total = total.add(new BigDecimal(fila[5]));
        }
        lblTotal.setText("Total en piezas: $" + total);
    }

    @FXML
    public void volver() {
        tablaReporte.getScene().getWindow().hide();
        if (ventanaPrincipal != null) {
            ventanaPrincipal.show();
        }
    }
}
