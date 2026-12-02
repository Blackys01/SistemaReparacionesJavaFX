package com.sistema.reparaciones.controller;

import com.sistema.reparaciones.dao.DAOException;
import com.sistema.reparaciones.dao.DetalleReparacionDAO;
import com.sistema.reparaciones.dao.PiezaDAO;
import com.sistema.reparaciones.dao.ReparacionesDAO;
import com.sistema.reparaciones.database.Conexion;
import com.sistema.reparaciones.model.DetalleReparacion;
import com.sistema.reparaciones.model.Pieza;
import com.sistema.reparaciones.model.Reparaciones;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.math.BigDecimal;

/**
 * Pantalla de "Piezas usadas" de una reparacion.
 * Agregar / quitar una pieza es un proceso transaccional: inserta o borra el detalle y
 * recalcula el costo_total de la reparacion en la misma transaccion.
 */
public class DetalleReparacionController {
    @FXML private Label lblTitulo;
    @FXML private Label lblResumen;
    @FXML private ComboBox<Pieza> cbPieza;
    @FXML private TextField txtCantidad;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtMotivo;
    @FXML private TableView<DetalleReparacion> tablaDetalle;
    @FXML private TableColumn<DetalleReparacion, String> colPieza;
    @FXML private TableColumn<DetalleReparacion, Integer> colCantidad;
    @FXML private TableColumn<DetalleReparacion, BigDecimal> colPrecio;
    @FXML private TableColumn<DetalleReparacion, BigDecimal> colSubtotal;
    @FXML private TableColumn<DetalleReparacion, String> colMotivo;
    @FXML private Button btnCerrar;

    private DetalleReparacionDAO detalleDAO;
    private ReparacionesDAO reparacionesDAO;
    private int reparacionId;

    @FXML
    public void initialize() {
        colPieza.setCellValueFactory(new PropertyValueFactory<>("nombrePieza"));
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioUnitario"));
        colSubtotal.setCellValueFactory(new PropertyValueFactory<>("subtotal"));
        colMotivo.setCellValueFactory(new PropertyValueFactory<>("motivoCambio"));
    }

    public void configurar(Conexion conexion, int reparacionId) {
        this.reparacionId = reparacionId;
        this.detalleDAO = new DetalleReparacionDAO(conexion);
        this.reparacionesDAO = new ReparacionesDAO(conexion);
        lblTitulo.setText("Piezas usadas en la reparación #" + reparacionId);
        cbPieza.setItems(FXCollections.observableArrayList(new PiezaDAO(conexion).obtenerPiezas()));
        cargar();
    }

    private void cargar() {
        tablaDetalle.setItems(FXCollections.observableArrayList(detalleDAO.obtenerPorReparacion(reparacionId)));
        BigDecimal piezas = BigDecimal.ZERO;
        for (DetalleReparacion d : tablaDetalle.getItems()) {
            piezas = piezas.add(d.getSubtotal());
        }
        BigDecimal manoObra = BigDecimal.ZERO;
        for (Reparaciones r : reparacionesDAO.obtenerReparaciones()) {
            if (r.getReparacionId() == reparacionId && r.getCostoManoObra() != null) {
                manoObra = r.getCostoManoObra();
            }
        }
        lblResumen.setText("Mano de obra: $" + manoObra + "   |   Piezas: $" + piezas
                + "   |   Costo total: $" + manoObra.add(piezas));
    }

    @FXML
    private void agregarPieza() {
        if (cbPieza.getValue() == null || txtCantidad.getText().isBlank()
                || txtPrecio.getText().isBlank() || txtMotivo.getText().isBlank()) {
            mostrar(Alert.AlertType.WARNING, "Datos incompletos", "Completa pieza, cantidad, precio y motivo.");
            return;
        }
        int cantidad;
        BigDecimal precio;
        try {
            cantidad = Integer.parseInt(txtCantidad.getText().trim());
            precio = new BigDecimal(txtPrecio.getText().trim());
        } catch (NumberFormatException e) {
            mostrar(Alert.AlertType.WARNING, "Validación", "La cantidad debe ser entera y el precio un número válido.");
            return;
        }
        if (cantidad <= 0 || precio.compareTo(BigDecimal.ZERO) < 0) {
            mostrar(Alert.AlertType.WARNING, "Validación", "La cantidad debe ser mayor a 0 y el precio no puede ser negativo.");
            return;
        }
        try {
            detalleDAO.registrarPiezaUsada(reparacionId, cbPieza.getValue().getPiezaId(),
                    cantidad, txtMotivo.getText().trim(), precio);
        } catch (DAOException ex) {
            mostrar(Alert.AlertType.ERROR, "No se pudo agregar la pieza", ex.getMessage());
            return;
        }
        cbPieza.setValue(null);
        txtCantidad.clear();
        txtPrecio.clear();
        txtMotivo.clear();
        cargar();
    }

    @FXML
    private void quitarPieza() {
        DetalleReparacion seleccionado = tablaDetalle.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrar(Alert.AlertType.WARNING, "Aviso", "Selecciona una pieza de la tabla.");
            return;
        }
        try {
            detalleDAO.eliminarPiezaUsada(seleccionado.getDetalleId());
        } catch (DAOException ex) {
            mostrar(Alert.AlertType.ERROR, "No se pudo quitar la pieza", ex.getMessage());
            return;
        }
        cargar();
    }

    @FXML
    private void cerrar() {
        ((Stage) btnCerrar.getScene().getWindow()).close();
    }

    private void mostrar(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
