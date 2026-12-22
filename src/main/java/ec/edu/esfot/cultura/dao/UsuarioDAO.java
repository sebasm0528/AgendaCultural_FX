package ec.edu.esfot.cultura.dao;

import ec.edu.esfot.cultura.conexiones.Conexion;
import java.sql.*;

public class UsuarioDAO {
    public boolean autenticar(String usuario, String clave)
            throws SQLException {
        String sql = "SELECT id FROM usuarios WHERE usuario = ? "
                + "AND password = SHA2(?, 256)";
        try (Connection cn = Conexion.obtener();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, clave);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
