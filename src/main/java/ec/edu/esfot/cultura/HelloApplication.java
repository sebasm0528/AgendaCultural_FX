package ec.edu.esfot.cultura;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ec.edu.esfot.cultura.controladores.EventosController;
import java.io.IOException;

public class HelloApplication extends Application {
    private static Stage ventana;

    @Override
    public void start(Stage stage) throws IOException {
        ventana = stage;
        abrirLogin();
    }

    public static void abrirLogin() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                HelloApplication.class.getResource("login-view.fxml"));
        ventana.setScene(new Scene(loader.load(), 440, 330));
        ventana.setTitle("AgendaCultural - Acceso");
        ventana.show();
    }

    public static void abrirPrincipal(String usuario) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                HelloApplication.class.getResource("eventos-view.fxml"));
        Scene escena = new Scene(loader.load(), 840, 600);
        EventosController controller = loader.getController();
        controller.setUsuario(usuario);
        ventana.setScene(escena);
        ventana.setTitle("Agenda de eventos culturales");
        ventana.show();
    }
}
