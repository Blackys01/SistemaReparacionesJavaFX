package com.sistema.reparaciones.controller;

import com.sistema.reparaciones.dao.DAOException;
import com.sistema.reparaciones.dao.ClienteDAO;
import com.sistema.reparaciones.database.Conexion;
import com.sistema.reparaciones.model.Cliente;

import java.util.ArrayList;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class ClienteController {

    @FXML
    private TableColumn<Cliente, Integer> columnaid;

    @FXML
    private TableColumn<Cliente, String> columnaNombre;

    @FXML
    private TableColumn<Cliente, String> columnaTelefono;

    @FXML
    private TableColumn<Cliente, String> columnaCorreo;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtTelefono;

    @FXML
    private TextField txtCorreo;

    @FXML
    private Button btnGuardar;

    @FXML
    private Button btnActualizar;

    @FXML
    private Button btnEliminar;

    @FXML
    private Button btnVolver;

    @FXML
    private TableView<Cliente> tablaCliente;

    // Lista observable de clientes para la TableView
    private ObservableList<Cliente> listarClientes =
            FXCollections.observableArrayList();
    private Conexion conexion;
    private ClienteDAO clienteDAO;
    private Cliente clienteSeleccionado;
    // Referencia a la ventana principal
    private Stage ventanaPrincipal;

    @FXML
    public void initialize() {
        // Vincular las columnas con los atributos de Cliente
        columnaid.setCellValueFactory(
                new PropertyValueFactory<>("clienteId"));

        columnaNombre.setCellValueFactory(
                new PropertyValueFactory<>("nombre"));

        columnaTelefono.setCellValueFactory(
                new PropertyValueFactory<>("telefono"));

        columnaCorreo.setCellValueFactory(
                new PropertyValueFactory<>("correo"));

        tablaCliente.setItems(listarClientes);
    }

    // Seleccionar un cliente de la tabla
    @FXML
    private void seleccionarCliente() {
        clienteSeleccionado = tablaCliente.getSelectionModel().getSelectedItem();
        if (clienteSeleccionado != null) {
            txtNombre.setText(clienteSeleccionado.getNombre());
            txtTelefono.setText(clienteSeleccionado.getTelefono());
            txtCorreo.setText(clienteSeleccionado.getCorreo());
        }
    }

    // Recibir la conexión a la base de datos
    public void configurarConexion(Conexion conexion) {
        this.conexion = conexion;
        clienteDAO = new ClienteDAO(conexion);
        cargarClientes();
    }

    // Recibir la ventana principal
    public void configurarVentanaPrincipal(Stage ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
    }

    // Cargar clientes en la tabla
    private void cargarClientes() {
        ArrayList<Cliente> clientes = clienteDAO.obtenerClientes();
        listarClientes.setAll(clientes);
    }

    // Guardar cliente
    @FXML
    private void guardarCliente() {
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        if (nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Datos incompletos");
            alerta.setHeaderText(null);
            alerta.setContentText("Llena todos los campos.");
            alerta.showAndWait();
            return;
        }
        try {
            clienteDAO.insertarCliente(nombre, telefono, correo);
        } catch (DAOException ex) {
            mostrarError(ex.getMessage());
            return;
        }
        cargarClientes();
        txtNombre.clear();
        txtTelefono.clear();
        txtCorreo.clear();
    }

    // Actualizar cliente
    @FXML
    private void actualizarCliente() {
        if (clienteSeleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Seleccionar cliente");
            alerta.setHeaderText(null);
            alerta.setContentText("Selecciona un cliente de la tabla para actualizarlo.");
            alerta.showAndWait();
            return;
        }
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        if (nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Datos incompletos");
            alerta.setHeaderText(null);
            alerta.setContentText("Llena todos los campos.");
            alerta.showAndWait();
            return;
        }
        try {
            clienteDAO.actualizarCliente(
                clienteSeleccionado.getClienteId(),
                nombre,
                telefono,
                correo
        );
        } catch (DAOException ex) {
            mostrarError(ex.getMessage());
            return;
        }

        cargarClientes();
        txtNombre.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        clienteSeleccionado = null;
        tablaCliente.getSelectionModel().clearSelection();
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Cliente actualizado");
        alerta.setHeaderText(null);
        alerta.setContentText(
                "Los datos del cliente se actualizaron correctamente.");
        alerta.showAndWait();
    }

    // Eliminar cliente
    @FXML
    private void eliminarCliente() {
        if (clienteSeleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Seleccionar cliente");
            alerta.setHeaderText(null);
            alerta.setContentText(
                    "Selecciona un cliente de la tabla para eliminarlo.");
            alerta.showAndWait();
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText(
                "¿Estás seguro de que deseas eliminar a "
                        + clienteSeleccionado.getNombre() + "?");
        var resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == javafx.scene.control.ButtonType.OK) {
            try {
                clienteDAO.eliminarCliente(clienteSeleccionado.getClienteId());
            } catch (DAOException ex) {
                mostrarError(ex.getMessage());
                return;
            }
            cargarClientes();
            txtNombre.clear();
            txtTelefono.clear();
            txtCorreo.clear();
            clienteSeleccionado = null;
            tablaCliente.getSelectionModel().clearSelection();
        }
    }

    // Regresar al menú principal
    @FXML
    private void volver() {
        Stage ventanaClientes =
                (Stage) btnVolver.getScene().getWindow();
        ventanaClientes.close();
        if (ventanaPrincipal != null) {
            ventanaPrincipal.show();
        }
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
