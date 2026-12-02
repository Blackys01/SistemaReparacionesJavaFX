package com.sistema.reparaciones.controller;
import com.sistema.reparaciones.dao.DAOException;
import com.sistema.reparaciones.dao.ClienteDAO;
import com.sistema.reparaciones.dao.EquipoDAO;
import com.sistema.reparaciones.database.Conexion;
import com.sistema.reparaciones.model.Cliente;
import com.sistema.reparaciones.model.Equipo;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.util.StringConverter;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import java.util.ArrayList;
public class EquipoController {
    @FXML
    private ComboBox<Cliente> cmbCliente;
    @FXML
    private TextField txtTipoEquipo;
    @FXML
    private TextField txtMarca;
    @FXML
    private TextField txtModelo;
    @FXML
    private TextArea txtDescripcion;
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
    private TableView<Equipo> tablaEquipo;
    @FXML
    private TableColumn<Equipo, Integer> columnaId;
    @FXML
    private TableColumn<Equipo, String> columnaCliente;
    @FXML
    private TableColumn<Equipo, String> columnaTipo;
    @FXML
    private TableColumn<Equipo, String> columnaMarca;
    @FXML
    private TableColumn<Equipo, String> columnaModelo;
    private ObservableList<Equipo> listarEquipos = FXCollections.observableArrayList();
    private ObservableList<Cliente> listarClientes = FXCollections.observableArrayList();
    private Conexion conexion;
    private EquipoDAO equipoDAO;
    private ClienteDAO clienteDAO;
    private Equipo equipoSeleccionado;
    private Stage ventanaPrincipal;
    @FXML
    public void initialize() {
        columnaId.setCellValueFactory(new PropertyValueFactory<>("equipoId"));
        columnaCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        columnaTipo.setCellValueFactory(new PropertyValueFactory<>("tipoEquipo"));
        columnaMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        columnaModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        tablaEquipo.setItems(listarEquipos);
        cmbCliente.setConverter(new StringConverter<Cliente>() {
            @Override
            public String toString(Cliente cliente) {
                if (cliente == null) {
                    return "";
                }
                return cliente.getNombre();
            }
            @Override
            public Cliente fromString(String nombre) {
                return null;
            }
        });
        tablaEquipo.getSelectionModel().selectedItemProperty().addListener((observable, anterior, seleccionado) -> {
            if (seleccionado != null) {
                seleccionarEquipo(seleccionado);
            }
        });
    }
    public void configurarConexion(Conexion conexion) {
        this.conexion = conexion;
        equipoDAO = new EquipoDAO(conexion);
        clienteDAO = new ClienteDAO(conexion);
        cargarClientes();
        cargarEquipos();
    }
    private void cargarClientes() {
        ArrayList<Cliente> clientes = clienteDAO.obtenerClientes();
        listarClientes.setAll(clientes);
        cmbCliente.setItems(listarClientes);
    }
    private void cargarEquipos() {
        ArrayList<Equipo> equipos = equipoDAO.obtenerEquipos();
        listarEquipos.setAll(equipos);
    }
    private void seleccionarEquipo(Equipo equipo) {
        equipoSeleccionado = equipo;
        txtTipoEquipo.setText(equipo.getTipoEquipo());
        txtMarca.setText(equipo.getMarca());
        txtModelo.setText(equipo.getModelo());
        txtDescripcion.setText(equipo.getDescripcion());
        for (Cliente cliente : listarClientes) {
            if (cliente.getClienteId() == equipo.getClienteId()) {
                cmbCliente.setValue(cliente);
                break;
            }
        }
    }
    @FXML
    private void guardarEquipo() {
        Cliente cliente = cmbCliente.getValue();
        String tipo = txtTipoEquipo.getText().trim();
        String marca = txtMarca.getText().trim();
        String modelo = txtModelo.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        if (cliente == null || tipo.isEmpty() || marca.isEmpty() || modelo.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Campos incompletos", "Selecciona un cliente y completa tipo, marca y modelo.");
            return;
        }
        try {
            equipoDAO.insertarEquipo(cliente.getClienteId(), tipo, marca, modelo, descripcion);
        } catch (DAOException ex) {
            mostrarAlerta(AlertType.ERROR, "Error", ex.getMessage());
            return;
        }
        cargarEquipos();
        limpiarFormulario();
        mostrarAlerta(AlertType.INFORMATION, "Registro exitoso", "El equipo se guardó correctamente.");
    }
    @FXML
    private void actualizarEquipo() {
        if (equipoSeleccionado == null) {
            mostrarAlerta(AlertType.WARNING, "Sin selección", "Selecciona un equipo de la tabla para actualizarlo.");
            return;
        }
        Cliente cliente = cmbCliente.getValue();
        String tipo = txtTipoEquipo.getText().trim();
        String marca = txtMarca.getText().trim();
        String modelo = txtModelo.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        if (cliente == null || tipo.isEmpty() || marca.isEmpty() || modelo.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Campos incompletos", "Selecciona un cliente y completa tipo, marca y modelo.");
            return;
        }
        try {
            equipoDAO.actualizarEquipo(equipoSeleccionado.getEquipoId(), cliente.getClienteId(), tipo, marca, modelo, descripcion);
        } catch (DAOException ex) {
            mostrarAlerta(AlertType.ERROR, "Error", ex.getMessage());
            return;
        }
        cargarEquipos();
        limpiarFormulario();
        mostrarAlerta(AlertType.INFORMATION, "Actualización exitosa", "El equipo se actualizó correctamente.");
    }
    @FXML
    private void eliminarEquipo() {
        if (equipoSeleccionado == null) {
            mostrarAlerta(AlertType.WARNING, "Sin selección", "Selecciona un equipo de la tabla para eliminarlo.");
            return;
        }
        Alert confirmacion = new Alert(AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Seguro que deseas eliminar el equipo seleccionado?");
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                equipoDAO.eliminarEquipo(equipoSeleccionado.getEquipoId());
            } catch (DAOException ex) {
                mostrarAlerta(AlertType.ERROR, "Error", ex.getMessage());
                return;
            }
            cargarEquipos();
            limpiarFormulario();
            mostrarAlerta(AlertType.INFORMATION, "Eliminación exitosa", "El equipo se eliminó correctamente.");
        }
    }
    @FXML
    private void limpiar() {
        limpiarFormulario();
    }
    private void limpiarFormulario() {
        cmbCliente.getSelectionModel().clearSelection();
        cmbCliente.setValue(null);
        txtTipoEquipo.clear();
        txtMarca.clear();
        txtModelo.clear();
        txtDescripcion.clear();
        tablaEquipo.getSelectionModel().clearSelection();
        equipoSeleccionado = null;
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
        Stage ventanaEquipos = (Stage) btnVolver.getScene().getWindow();
        ventanaEquipos.close();
        if (ventanaPrincipal != null) {
            ventanaPrincipal.show();
        }
    }
}