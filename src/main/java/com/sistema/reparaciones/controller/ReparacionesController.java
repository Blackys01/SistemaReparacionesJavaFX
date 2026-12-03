
package com.sistema.reparaciones.controller;
import com.sistema.reparaciones.database.Conexion;
import com.sistema.reparaciones.dao.ReparacionesDAO;
import com.sistema.reparaciones.dao.EquipoDAO;
import com.sistema.reparaciones.dao.TecnicoDAO;
import com.sistema.reparaciones.model.Reparaciones;
import com.sistema.reparaciones.model.Equipo;
import com.sistema.reparaciones.model.Tecnico;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.ComboBoxListCell;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import javafx.beans.property.SimpleStringProperty;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

public class ReparacionesController {
    @FXML private ComboBox<Equipo> cbEquipo;
    @FXML private ComboBox<Tecnico> cbTecnico;
    @FXML private DatePicker dpFechaIngreso;
    @FXML private DatePicker dpFechaInicio;
    @FXML private DatePicker dpFechaFinalizacion;
    @FXML private TextField txtTiempoEstimado;
    @FXML private ComboBox<String> cbEstado;
    @FXML private TextField txtTipoReparacion;
    @FXML private TextField txtCostoManoObra;
    @FXML private TextField txtCostoTotal;
    @FXML private TextArea txtProblemaReportado;
    @FXML private TextArea txtEstadoFisicoIngreso;
    @FXML private TableView<Reparaciones> tablaReparaciones;
    @FXML private TableColumn<Reparaciones, Integer> colReparacionId;
    @FXML private TableColumn<Reparaciones, String> colEquipo;
    @FXML private TableColumn<Reparaciones, String> colTecnico;
    @FXML private TableColumn<Reparaciones, LocalDate> colFechaIngreso;
    @FXML private TableColumn<Reparaciones, LocalDate> colFechaInicio;
    @FXML private TableColumn<Reparaciones, LocalDate> colFechaFinalizacion;
    @FXML private TableColumn<Reparaciones, Integer> colTiempoEstimado;
    @FXML private TableColumn<Reparaciones, String> colEstado;
    @FXML private TableColumn<Reparaciones, String> colTipoReparacion;
    @FXML private TableColumn<Reparaciones, BigDecimal> colCostoTotal;
    private Conexion conexion;
    private ReparacionesDAO reparacionesDAO;
    private EquipoDAO equipoDAO;
    private TecnicoDAO tecnicoDAO;
    private Stage ventanaPrincipal;
    private int reparacionSeleccionada = -1;
    @FXML
    public void initialize() {
        cbEstado.setItems(FXCollections.observableArrayList(
                "Pendiente",
                "En proceso",
                "Finalizada",
                "Cancelada"
        ));
        configurarTabla();
        configurarComboEquipo();
        configurarComboTecnico();
        tablaReparaciones.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, anterior, seleccionada) -> {
                    if (seleccionada != null) {
                        cargarDatos(seleccionada);
                    }
                });
    }
    private void configurarTabla() {
        colReparacionId.setCellValueFactory(
                new PropertyValueFactory<>("reparacionId"));
        colFechaIngreso.setCellValueFactory(
                new PropertyValueFactory<>("fechaIngreso"));
        colFechaInicio.setCellValueFactory(
                new PropertyValueFactory<>("fechaInicio"));
        colFechaFinalizacion.setCellValueFactory(
                new PropertyValueFactory<>("fechaFinalizacion"));
        colTiempoEstimado.setCellValueFactory(
                new PropertyValueFactory<>("tiempoEstimado"));
        colEstado.setCellValueFactory(
                new PropertyValueFactory<>("estado"));
        colTipoReparacion.setCellValueFactory(
                new PropertyValueFactory<>("tipoReparacion"));
        colCostoTotal.setCellValueFactory(
                new PropertyValueFactory<>("costoTotal"));
        colEquipo.setCellValueFactory(datos -> {
            int id = datos.getValue().getEquipoId();
            Equipo equipo = cbEquipo.getItems()
                    .stream()
                    .filter(e -> e.getEquipoId() == id)
                    .findFirst()
                    .orElse(null);
            return new SimpleStringProperty(
                    equipo == null
                            ? String.valueOf(id)
                            : equipo.getMarca() + " " + equipo.getModelo()
            );
        });
        colTecnico.setCellValueFactory(datos -> {
            int id = datos.getValue().getTecnicoId();
            Tecnico tecnico = cbTecnico.getItems()
                    .stream()
                    .filter(t -> t.getTecnicoId() == id)
                    .findFirst()
                    .orElse(null);
            return new SimpleStringProperty(
                    tecnico == null
                            ? String.valueOf(id)
                            : tecnico.getNombre()
            );
        });
    }
    private void configurarComboEquipo() {
        cbEquipo.setCellFactory(lista -> new ComboBoxListCell<Equipo>() {
            @Override
            public void updateItem(Equipo equipo, boolean vacio) {
                super.updateItem(equipo, vacio);
                setText(vacio || equipo == null
                        ? ""
                        : equipo.getMarca() + " "
                        + equipo.getModelo() + " ("
                        + equipo.getTipoEquipo() + ")");
            }
        });
        cbEquipo.setConverter(new StringConverter<Equipo>() {
            @Override
            public String toString(Equipo equipo) {
                return equipo == null
                        ? ""
                        : equipo.getMarca() + " "
                        + equipo.getModelo() + " ("
                        + equipo.getTipoEquipo() + ")";
            }
            @Override
            public Equipo fromString(String texto) {
                return null;
            }
        });
    }
    private void configurarComboTecnico() {
        cbTecnico.setCellFactory(lista -> new ComboBoxListCell<Tecnico>() {
            @Override
            public void updateItem(Tecnico tecnico, boolean vacio) {
                super.updateItem(tecnico, vacio);
                setText(vacio || tecnico == null ? "" : tecnico.getNombre());
            }
        });
        cbTecnico.setConverter(new StringConverter<Tecnico>() {
            @Override
            public String toString(Tecnico tecnico) {
                return tecnico == null
                        ? ""
                        : tecnico.getNombre();
            }
            @Override
            public Tecnico fromString(String texto) {
                return null;
            }
        });
    }
    public void configurarConexion(Conexion conexion) {
        this.conexion = conexion;
        reparacionesDAO = new ReparacionesDAO(conexion);
        equipoDAO = new EquipoDAO(conexion);
        tecnicoDAO = new TecnicoDAO(conexion);
        cargarEquipos();
        cargarTecnicos();
        cargarReparaciones();
    }
    private void cargarEquipos() {
        cbEquipo.setItems(
                FXCollections.observableArrayList(
                        equipoDAO.obtenerEquipos()
                )
        );
    }
    private void cargarTecnicos() {
        cbTecnico.setItems(
                FXCollections.observableArrayList(
                        tecnicoDAO.obtenerTecnicos()
                )
        );
    }
    private void cargarReparaciones() {
        tablaReparaciones.setItems(
                FXCollections.observableArrayList(
                        reparacionesDAO.obtenerReparaciones()
                )
        );
    }
    private void cargarDatos(Reparaciones reparacion) {
        reparacionSeleccionada = reparacion.getReparacionId();
        cbEquipo.getItems().stream().filter(e -> e.getEquipoId() == reparacion.getEquipoId())
                .findFirst().ifPresent(cbEquipo::setValue);
        cbTecnico.getItems().stream()
                .filter(t -> t.getTecnicoId() == reparacion.getTecnicoId()).findFirst().ifPresent(cbTecnico::setValue);
        dpFechaIngreso.setValue(reparacion.getFechaIngreso());
        dpFechaInicio.setValue(reparacion.getFechaInicio());
        dpFechaFinalizacion.setValue(reparacion.getFechaFinalizacion());
        txtTiempoEstimado.setText(String.valueOf(reparacion.getTiempoEstimado()));
        cbEstado.setValue(reparacion.getEstado());
        txtTipoReparacion.setText(reparacion.getTipoReparacion());
        txtProblemaReportado.setText(reparacion.getProblemaReportado());
        txtEstadoFisicoIngreso.setText(reparacion.getEstadoFisicoIngreso());
        txtCostoManoObra.setText(reparacion.getCostoManoObra() == null ? ""
                        : reparacion.getCostoManoObra().toString());
        txtCostoTotal.setText(reparacion.getCostoTotal() == null ? "" : reparacion.getCostoTotal().toString());
    }
    @FXML
    private void guardarReparacion() {
        if (!validarCampos()) {
            return;
        }
        reparacionesDAO.insertarReparacion(
                cbEquipo.getValue().getEquipoId(),
                cbTecnico.getValue().getTecnicoId(),
                dpFechaIngreso.getValue(),
                dpFechaInicio.getValue(),
                dpFechaFinalizacion.getValue(),
                Integer.parseInt(txtTiempoEstimado.getText().trim()),
                cbEstado.getValue(),
                txtTipoReparacion.getText().trim(),
                txtProblemaReportado.getText().trim(),
                txtEstadoFisicoIngreso.getText().trim(),
                new BigDecimal(txtCostoManoObra.getText().trim()),
                new BigDecimal(txtCostoTotal.getText().trim())
        );
        mostrarMensaje(
                "Registro",
                "Reparación guardada correctamente."
        );
        cargarReparaciones();
        limpiarCampos();
    }
    @FXML
    private void actualizarReparacion() {
        if (reparacionSeleccionada == -1) {
            mostrarMensaje(
                    "Aviso",
                    "Selecciona una reparación de la tabla."
            );
            return;
        }
        if (!validarCampos()) {
            return;
        }
        reparacionesDAO.actualizarReparacion(
                reparacionSeleccionada,
                cbEquipo.getValue().getEquipoId(),
                cbTecnico.getValue().getTecnicoId(),
                dpFechaIngreso.getValue(),
                dpFechaInicio.getValue(),
                dpFechaFinalizacion.getValue(),
                Integer.parseInt(txtTiempoEstimado.getText().trim()),
                cbEstado.getValue(),
                txtTipoReparacion.getText().trim(),
                txtProblemaReportado.getText().trim(),
                txtEstadoFisicoIngreso.getText().trim(),
                new BigDecimal(txtCostoManoObra.getText().trim()),
                new BigDecimal(txtCostoTotal.getText().trim())
        );
        mostrarMensaje(
                "Actualización",
                "Reparación actualizada correctamente."
        );
        cargarReparaciones();
        limpiarCampos();
    }
    @FXML
    private void eliminarReparacion() {
        if (reparacionSeleccionada == -1) {
            mostrarMensaje(
                    "Aviso",
                    "Selecciona una reparación de la tabla."
            );
            return;
        }
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmar eliminación");
        alerta.setHeaderText(null);
        alerta.setContentText(
                "¿Deseas eliminar esta reparación?"
        );
        Optional<ButtonType> resultado = alerta.showAndWait();
        if (resultado.isPresent()
                && resultado.get() == ButtonType.OK) {
            reparacionesDAO.eliminarReparacion(
                    reparacionSeleccionada
            );
            cargarReparaciones();
            limpiarCampos();
            mostrarMensaje(
                    "Eliminación",
                    "Reparación eliminada correctamente."
            );
        }
    }
    @FXML
    private void iniciarReparacion() {
        Reparaciones seleccionada =
                tablaReparaciones.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {mostrarMensaje(
                    "Aviso",
                    "Selecciona una reparación de la tabla."
            );
            return;
        }
        if (!"Pendiente".equals(seleccionada.getEstado())) {
            mostrarMensaje(
                    "Aviso",
                    "Solo se pueden iniciar reparaciones pendientes."
            );
            return;
        }
        reparacionesDAO.actualizarReparacion(
                seleccionada.getReparacionId(),
                seleccionada.getEquipoId(),
                seleccionada.getTecnicoId(),
                seleccionada.getFechaIngreso(),
                LocalDate.now(),
                seleccionada.getFechaFinalizacion(),
                seleccionada.getTiempoEstimado(),
                "En proceso",
                seleccionada.getTipoReparacion(),
                seleccionada.getProblemaReportado(),
                seleccionada.getEstadoFisicoIngreso(),
                seleccionada.getCostoManoObra(),
                seleccionada.getCostoTotal()
        );
        mostrarMensaje(
                "Reparación iniciada",
                "La reparación se inició correctamente."
        );
        cargarReparaciones();
        limpiarCampos();
    }
    @FXML
    private void finalizarReparacion() {
        Reparaciones seleccionada =
                tablaReparaciones.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarMensaje(
                    "Aviso",
                    "Selecciona una reparación de la tabla."
            );
            return;
        }
        if (!"En proceso".equals(seleccionada.getEstado())) {
            mostrarMensaje(
                    "Aviso",
                    "Solo se pueden finalizar reparaciones en proceso."
            );

            return;
        }
        reparacionesDAO.actualizarReparacion(
                seleccionada.getReparacionId(),
                seleccionada.getEquipoId(),
                seleccionada.getTecnicoId(),
                seleccionada.getFechaIngreso(),
                seleccionada.getFechaInicio(),
                LocalDate.now(),
                seleccionada.getTiempoEstimado(),
                "Finalizada",
                seleccionada.getTipoReparacion(),
                seleccionada.getProblemaReportado(),
                seleccionada.getEstadoFisicoIngreso(),
                seleccionada.getCostoManoObra(),
                seleccionada.getCostoTotal()
        );
        mostrarMensaje(
                "Reparación finalizada",
                "La reparación se finalizó correctamente."
        );
        cargarReparaciones();
        limpiarCampos();
    }
    private boolean validarCampos() {
        if (cbEquipo.getValue() == null
                || cbTecnico.getValue() == null
                || dpFechaIngreso.getValue() == null
                || txtTiempoEstimado.getText().isBlank()
                || cbEstado.getValue() == null
                || txtTipoReparacion.getText().isBlank()
                || txtProblemaReportado.getText().isBlank()
                || txtEstadoFisicoIngreso.getText().isBlank()
                || txtCostoManoObra.getText().isBlank()
                || txtCostoTotal.getText().isBlank()) {
            mostrarMensaje(
                    "Validación",
                    "Completa los campos obligatorios."
            );
            return false;
        }
        try {
            int tiempo = Integer.parseInt(
                    txtTiempoEstimado.getText().trim());
            BigDecimal manoObra = new BigDecimal(
                    txtCostoManoObra.getText().trim());
            BigDecimal total = new BigDecimal(
                    txtCostoTotal.getText().trim());
            if (tiempo < 0
                    || manoObra.compareTo(BigDecimal.ZERO) < 0
                    || total.compareTo(BigDecimal.ZERO) < 0) {
                mostrarMensaje(
                        "Validación",
                        "El tiempo y los costos no pueden ser negativos."
                );
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarMensaje(
                    "Validación",
                    "El tiempo debe ser entero y los costos deben ser números válidos."
            );
            return false;
        }
        return true;
    }
    @FXML
    private void limpiarCampos() {
        tablaReparaciones.getSelectionModel().clearSelection();
        reparacionSeleccionada = -1;
        cbEquipo.setValue(null);
        cbTecnico.setValue(null);
        dpFechaIngreso.setValue(null);
        dpFechaInicio.setValue(null);
        dpFechaFinalizacion.setValue(null);
        txtTiempoEstimado.clear();
        cbEstado.setValue(null);
        txtTipoReparacion.clear();
        txtProblemaReportado.clear();
        txtEstadoFisicoIngreso.clear();
        txtCostoManoObra.clear();
        txtCostoTotal.clear();
    }
    public void configurarVentanaPrincipal(Stage ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
    }
    @FXML
    private void volver() {
        Stage actual = (Stage) tablaReparaciones
                .getScene()
                .getWindow();
        actual.close();
        if (ventanaPrincipal != null) {
            ventanaPrincipal.show();
        }
    }
    @FXML
    private void abrirPiezasUsadas() {
        if (reparacionSeleccionada == -1) {
            mostrarMensaje(
                    "Aviso",
                    "Selecciona una reparación de la tabla."
            );
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/fxml/DetalleReparacion.fxml"
                    )
            );
            Parent root = loader.load();
            DetalleReparacionController controller =
                    loader.getController();
            controller.configurar(
                    conexion,
                    reparacionSeleccionada
            );
            Stage ventana = new Stage();
            ventana.setTitle("Piezas usadas");
            ventana.setScene(new Scene(root));
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.showAndWait();
            cargarReparaciones();
        } catch (IOException e) {
            mostrarMensaje(
                    "Error",
                    "No se pudo abrir el módulo de piezas usadas: "
                            + e.getMessage()
            );
            e.printStackTrace();
        }
    }
    private void mostrarMensaje(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
