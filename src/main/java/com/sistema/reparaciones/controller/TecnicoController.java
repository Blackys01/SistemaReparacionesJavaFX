package com.sistema.reparaciones.controller;
import com.sistema.reparaciones.dao.DAOException;
import com.sistema.reparaciones.dao.TecnicoDAO;
import com.sistema.reparaciones.database.Conexion;
import com.sistema.reparaciones.model.Tecnico;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.stage.Stage;
import java.util.ArrayList;
public class TecnicoController {
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtEspecialidad;
    @FXML
    private TextField txtTelefono;
    @FXML
    private Button btnGuardar;
    @FXML
    private Button btnActualizar;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnLimpiar;
    @FXML
    private Button btnVolver;
    @FXML
    private TableView<Tecnico> tablaTecnico;
    @FXML
    private TableColumn<Tecnico, Integer> columnaId;
    @FXML
    private TableColumn<Tecnico, String> columnaNombre;
    @FXML
    private TableColumn<Tecnico, String> columnaEspecialidad;
    @FXML
    private TableColumn<Tecnico, String> columnaTelefono;
    private ObservableList<Tecnico> listarTecnicos = FXCollections.observableArrayList();
    private Conexion conexion;
    private TecnicoDAO tecnicoDAO;
    private Tecnico tecnicoSeleccionado;
    private Stage ventanaPrincipal;
    @FXML
    public void initialize() {
        columnaId.setCellValueFactory(new PropertyValueFactory<>("tecnicoId"));
        columnaNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columnaEspecialidad.setCellValueFactory(new PropertyValueFactory<>("especialidad"));
        columnaTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        tablaTecnico.setItems(listarTecnicos);
        tablaTecnico.getSelectionModel().selectedItemProperty().addListener((observable, anterior, seleccionado) -> {
            if (seleccionado != null) {
                seleccionarTecnico(seleccionado);
            }
        });
    }
    public void configurarConexion(Conexion conexion) {
        this.conexion = conexion;
        tecnicoDAO = new TecnicoDAO(conexion);
        cargarTecnicos();
    }
    private void cargarTecnicos() {
        ArrayList<Tecnico> tecnicos = tecnicoDAO.obtenerTecnicos();
        listarTecnicos.setAll(tecnicos);
    }
    private void seleccionarTecnico(Tecnico tecnico) {
        tecnicoSeleccionado = tecnico;
        txtNombre.setText(tecnico.getNombre());
        txtEspecialidad.setText(tecnico.getEspecialidad());
        txtTelefono.setText(tecnico.getTelefono());
    }
    @FXML
    private void guardarTecnico() {
        String nombre = txtNombre.getText().trim();
        String especialidad = txtEspecialidad.getText().trim();
        String telefono = txtTelefono.getText().trim();
        if (nombre.isEmpty() || especialidad.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Campos incompletos", "Completa el nombre y la especialidad del técnico.");
            return;
        }
        try {
            tecnicoDAO.insertarTecnico(nombre, especialidad, telefono.isEmpty() ? null : telefono);
        } catch (DAOException ex) {
            mostrarAlerta(AlertType.ERROR, "Error", ex.getMessage());
            return;
        }
        cargarTecnicos();
        limpiarFormulario();
        mostrarAlerta(AlertType.INFORMATION, "Registro exitoso", "El técnico se guardó correctamente.");
    }
    @FXML
    private void actualizarTecnico() {
        if (tecnicoSeleccionado == null) {
            mostrarAlerta(AlertType.WARNING, "Sin selección", "Selecciona un técnico de la tabla para actualizarlo.");
            return;
        }
        String nombre = txtNombre.getText().trim();
        String especialidad = txtEspecialidad.getText().trim();
        String telefono = txtTelefono.getText().trim();
        if (nombre.isEmpty() || especialidad.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Campos incompletos", "Completa el nombre y la especialidad del técnico.");
            return;
        }
        try {
            tecnicoDAO.actualizarTecnico(tecnicoSeleccionado.getTecnicoId(), nombre, especialidad, telefono.isEmpty() ? null : telefono);
        } catch (DAOException ex) {
            mostrarAlerta(AlertType.ERROR, "Error", ex.getMessage());
            return;
        }
        cargarTecnicos();
        limpiarFormulario();
        mostrarAlerta(AlertType.INFORMATION, "Actualización exitosa", "El técnico se actualizó correctamente.");
    }
    @FXML
    private void eliminarTecnico() {
        if (tecnicoSeleccionado == null) {
            mostrarAlerta(AlertType.WARNING, "Sin selección", "Selecciona un técnico de la tabla para eliminarlo.");
            return;
        }
        Alert confirmacion = new Alert(AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Seguro que deseas eliminar el técnico seleccionado?");
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                tecnicoDAO.eliminarTecnico(tecnicoSeleccionado.getTecnicoId());
            } catch (DAOException ex) {
                mostrarAlerta(AlertType.ERROR, "Error", ex.getMessage());
                return;
            }
            cargarTecnicos();
            limpiarFormulario();
            mostrarAlerta(AlertType.INFORMATION, "Eliminación exitosa", "El técnico se eliminó correctamente.");
        }
    }
    @FXML
    private void limpiar() {
        limpiarFormulario();
    }
    private void limpiarFormulario() {
        txtNombre.clear();
        txtEspecialidad.clear();
        txtTelefono.clear();
        tablaTecnico.getSelectionModel().clearSelection();
        tecnicoSeleccionado = null;
    }
    private void mostrarAlerta(AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
    public void configurarVentanaPrincipal(Stage ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
    }
    @FXML
    private void volver() {
        Stage ventanaTecnicos = (Stage) btnVolver.getScene().getWindow();
        ventanaTecnicos.close();
        if (ventanaPrincipal != null) {
            ventanaPrincipal.show();
        }
    }
}