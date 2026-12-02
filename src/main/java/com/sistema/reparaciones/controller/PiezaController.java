package com.sistema.reparaciones.controller;

import com.sistema.reparaciones.dao.DAOException;
import com.sistema.reparaciones.dao.PiezaDAO;
import com.sistema.reparaciones.database.Conexion;
import com.sistema.reparaciones.model.Pieza;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class PiezaController {
    @FXML private TextField txtNombre;
    @FXML private TextField txtDescripcion;
    @FXML private TableView<Pieza> tablaPiezas;
    @FXML private TableColumn<Pieza, Integer> colId;
    @FXML private TableColumn<Pieza, String> colNombre;
    @FXML private TableColumn<Pieza, String> colDescripcion;
    @FXML private Button btnVolver;

    private PiezaDAO piezaDAO;
    private Stage ventanaPrincipal;
    private Pieza piezaSeleccionada;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("piezaId"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        tablaPiezas.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionada) -> {
            piezaSeleccionada = seleccionada;
            if (seleccionada != null) {
                txtNombre.setText(seleccionada.getNombre());
                txtDescripcion.setText(seleccionada.getDescripcion() == null ? "" : seleccionada.getDescripcion());
            }
        });
    }

    public void configurarConexion(Conexion conexion) {
        piezaDAO = new PiezaDAO(conexion);
        cargarPiezas();
    }

    public void configurarVentanaPrincipal(Stage ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
    }

    private void cargarPiezas() {
        tablaPiezas.setItems(FXCollections.observableArrayList(piezaDAO.obtenerPiezas()));
    }

    @FXML
    private void guardarPieza() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            mostrar(Alert.AlertType.WARNING, "Datos incompletos", "El nombre de la pieza es obligatorio.");
            return;
        }
        try {
            piezaDAO.insertarPieza(nombre, descripcionONulo());
        } catch (DAOException ex) {
            mostrar(Alert.AlertType.ERROR, "Error", ex.getMessage());
            return;
        }
        cargarPiezas();
        limpiar();
    }

    @FXML
    private void actualizarPieza() {
        if (piezaSeleccionada == null) {
            mostrar(Alert.AlertType.WARNING, "Aviso", "Selecciona una pieza de la tabla.");
            return;
        }
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            mostrar(Alert.AlertType.WARNING, "Datos incompletos", "El nombre de la pieza es obligatorio.");
            return;
        }
        try {
            piezaDAO.actualizarPieza(piezaSeleccionada.getPiezaId(), nombre, descripcionONulo());
        } catch (DAOException ex) {
            mostrar(Alert.AlertType.ERROR, "Error", ex.getMessage());
            return;
        }
        cargarPiezas();
        limpiar();
        mostrar(Alert.AlertType.INFORMATION, "Actualización exitosa", "La pieza se actualizó correctamente.");
    }

    @FXML
    private void eliminarPieza() {
        if (piezaSeleccionada == null) {
            mostrar(Alert.AlertType.WARNING, "Aviso", "Selecciona una pieza de la tabla.");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Seguro que deseas eliminar la pieza seleccionada?");
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
            return;
        }
        try {
            piezaDAO.eliminarPieza(piezaSeleccionada.getPiezaId());
        } catch (DAOException ex) {
            mostrar(Alert.AlertType.ERROR, "No se pudo eliminar",
                    "La pieza no se puede eliminar si ya fue usada en alguna reparación.\n" + ex.getMessage());
            return;
        }
        cargarPiezas();
        limpiar();
        mostrar(Alert.AlertType.INFORMATION, "Eliminación exitosa", "La pieza se eliminó correctamente.");
    }

    @FXML
    private void limpiar() {
        tablaPiezas.getSelectionModel().clearSelection();
        piezaSeleccionada = null;
        txtNombre.clear();
        txtDescripcion.clear();
    }

    @FXML
    private void volver() {
        Stage actual = (Stage) btnVolver.getScene().getWindow();
        actual.close();
        if (ventanaPrincipal != null) {
            ventanaPrincipal.show();
        }
    }

    private String descripcionONulo() {
        String d = txtDescripcion.getText().trim();
        return d.isEmpty() ? null : d;
    }

    private void mostrar(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
