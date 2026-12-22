package ec.edu.esfot.cultura.controladores;

import ec.edu.esfot.cultura.HelloApplication;
import ec.edu.esfot.cultura.dao.EventoDAO;
import ec.edu.esfot.cultura.modelos.Evento;
import ec.edu.esfot.cultura.excepciones.AforoInvalidoException;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.IOException;
import java.sql.SQLException;

public class EventosController {
    @FXML private Label lblUsuario, lblMensaje;
    @FXML private TextField txtTitulo, txtLugar, txtAforo;
    @FXML private ComboBox<String> cmbCategoria;
    @FXML private TableView<Evento> tabla;
    @FXML private TableColumn<Evento, Integer> colId, colAforo;
    @FXML private TableColumn<Evento, String> colTitulo, colLugar, colCategoria;
    private final EventoDAO dao = new EventoDAO();

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colLugar.setCellValueFactory(new PropertyValueFactory<>("lugar"));
        colAforo.setCellValueFactory(new PropertyValueFactory<>("aforo"));
        colCategoria.setCellValueFactory(
                new PropertyValueFactory<>("categoria"));
        cmbCategoria.getItems().setAll("Música", "Teatro", "Exposición");
        cmbCategoria.setValue("Música");
        tabla.getSelectionModel().selectedItemProperty().addListener(
                (obs, anterior, actual) -> {
                    if (actual != null) llenarFormulario(actual);
                });
        recargar();
    }

    private void refrescar(String mensaje) {
        try {
            tabla.getItems().setAll(dao.listar());
            limpiar();
            lblMensaje.setText(mensaje + " Registros: "
                    + tabla.getItems().size());
        } catch (SQLException e) {
            error(mensaje + " No se pudo recargar la tabla.", e);
        }
    }

    @FXML
    private void insertar() {
        try {
            int filas = dao.insertar(leerFormulario(0));
            refrescar("Insertadas: " + filas + ".");
        } catch (NumberFormatException e) {
            error("Aforo debe ser un entero.", null);
        } catch (AforoInvalidoException e) {
            error(e.getMessage(), null);
        } catch (IllegalArgumentException e) {
            error(e.getMessage(), null);
        } catch (SQLException e) {
            error("No se pudo insertar.", e);
        }
    }

    @FXML
    private void actualizar() {
        Evento registro = tabla.getSelectionModel().getSelectedItem();
        if (registro == null) {
            error("Seleccione un registro para modificar.", null);
            return;
        }
        try {
            int filas = dao.actualizar(leerFormulario(registro.getId()));
            refrescar("Actualizadas: " + filas + ".");
        } catch (NumberFormatException e) {
            error("Aforo debe ser un entero.", null);
        } catch (AforoInvalidoException e) {
            error(e.getMessage(), null);
        } catch (IllegalArgumentException e) {
            error(e.getMessage(), null);
        } catch (SQLException e) {
            error("No se pudo actualizar.", e);
        }
    }

    @FXML
    private void eliminar() {
        Evento registro = tabla.getSelectionModel().getSelectedItem();
        if (registro == null) {
            error("Seleccione un registro para eliminar.", null);
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Eliminar " + registro.getTitulo() + "?");
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) return;
        try {
            int filas = dao.eliminar(registro.getId());
            refrescar("Eliminadas: " + filas + ".");
        } catch (SQLException e) {
            error("No se pudo eliminar.", e);
        }
    }

    public void setUsuario(String usuario) {
        lblUsuario.setText("Sesión: " + usuario);
    }

    @FXML
    private void recargar() {
        refrescar("");
    }

    private void llenarFormulario(Evento registro) {
        txtTitulo.setText(registro.getTitulo());
        txtLugar.setText(registro.getLugar());
        txtAforo.setText(String.valueOf(registro.getAforo()));
        cmbCategoria.setValue(registro.getCategoria());
    }

    private Evento leerFormulario(int id) {
        return new Evento(id, txtTitulo.getText().trim(),
                txtLugar.getText().trim(),
                Integer.parseInt(txtAforo.getText().trim()),
                cmbCategoria.getValue());
    }

    @FXML
    private void limpiar() {
        tabla.getSelectionModel().clearSelection();
        txtTitulo.clear();
        txtLugar.clear();
        txtAforo.clear();
        cmbCategoria.setValue("Música");
    }

    @FXML
    private void salir() {
        try {
            HelloApplication.abrirLogin();
        } catch (IOException e) {
            error("No se pudo volver al login.", e);
        }
    }

    private void error(String mensaje, Exception e) {
        lblMensaje.setText(mensaje);
        if (e != null) e.printStackTrace();
    }
}
