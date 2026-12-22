package ec.edu.esfot.cultura.conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String url = "jdbc:mysql://localhost:3306/repaso_cultura";
    private static final String usuario = "root";
    private static final String password = "root";

    public static Connection obtener() throws SQLException {
        return DriverManager.getConnection(url, usuario, password);
    }
}
