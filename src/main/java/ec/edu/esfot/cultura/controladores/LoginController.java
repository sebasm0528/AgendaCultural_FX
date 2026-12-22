package ec.edu.esfot.cultura.controladores;

import ec.edu.esfot.cultura.HelloApplication;
import ec.edu.esfot.cultura.dao.UsuarioDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.IOException;
import java.sql.SQLException;

public class LoginController {
    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtClave;
    @FXML private Label lblMensaje;

    private final UsuarioDAO dao = new UsuarioDAO();

    @FXML
    private void ingresar() {
        String usuario = txtUsuario.getText().trim();
        String clave = txtClave.getText();
        if (usuario.isBlank() || clave.isBlank()) {
            lblMensaje.setText("Ingrese usuario y contraseña.");
            return;
        }
        try {
            if (dao.autenticar(usuario, clave)) {
                HelloApplication.abrirPrincipal(usuario);
            } else {
                lblMensaje.setText("Credenciales incorrectas.");
            }
        } catch (SQLException e) {
            lblMensaje.setText("Error de conexión o consulta.");
            e.printStackTrace();
        } catch (IOException e) {
            lblMensaje.setText("No se pudo abrir la pantalla.");
            e.printStackTrace();
        } finally {
            txtClave.clear();
        }
    }


}
