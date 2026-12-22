package ec.edu.esfot.cultura.dao;

import ec.edu.esfot.cultura.conexiones.Conexion;
import ec.edu.esfot.cultura.modelos.Evento;
import ec.edu.esfot.cultura.excepciones.AforoInvalidoException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventoDAO {
    public List<Evento> listar() throws SQLException {
        String sql = "SELECT id, titulo, lugar, aforo, "
                + "categoria FROM eventos ORDER BY id";
        List<Evento> lista = new ArrayList<>();
        try (Connection cn = Conexion.obtener();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Evento(rs.getInt("id"),
                        rs.getString("titulo"), rs.getString("lugar"),
                        rs.getInt("aforo"), rs.getString("categoria")));
            }
        }
        return lista;
    }

    public int insertar(Evento registro)
            throws SQLException, AforoInvalidoException {
        validar(registro);
        String sql = "INSERT INTO eventos "
                + "(titulo, lugar, aforo, categoria) VALUES (?, ?, ?, ?)";
        try (Connection cn = Conexion.obtener();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            asignarCampos(ps, registro);
            return ps.executeUpdate();
        }
    }

    public int actualizar(Evento registro)
            throws SQLException, AforoInvalidoException {
        validar(registro);
        String sql = "UPDATE eventos SET titulo=?, lugar=?, "
                + "aforo=?, categoria=? WHERE id=?";
        try (Connection cn = Conexion.obtener();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            asignarCampos(ps, registro);
            ps.setInt(5, registro.getId());
            return ps.executeUpdate();
        }
    }

    public int eliminar(int id) throws SQLException {
        String sql = "DELETE FROM eventos WHERE id=?";
        try (Connection cn = Conexion.obtener();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    private void validar(Evento registro) throws AforoInvalidoException {
        if (registro.getAforo() < 1 || registro.getAforo() > 500) {
            throw new AforoInvalidoException(
                    "El aforo debe estar entre 1 y 500.");
        }
        if (registro.getTitulo().isBlank() || registro.getLugar().isBlank()
                || registro.getTitulo().length() > 80
                || registro.getLugar().length() > 100) {
            throw new IllegalArgumentException(
                    "Textos vacíos o demasiado largos.");
        }
        if (registro.getCategoria() == null
                || !List.of("Música", "Teatro", "Exposición")
                .contains(registro.getCategoria())) {
            throw new IllegalArgumentException("Seleccione una opción válida.");
        }
    }


    private void asignarCampos(PreparedStatement ps, Evento registro)
            throws SQLException {
        ps.setString(1, registro.getTitulo());
        ps.setString(2, registro.getLugar());
        ps.setInt(3, registro.getAforo());
        ps.setString(4, registro.getCategoria());
    }
}
