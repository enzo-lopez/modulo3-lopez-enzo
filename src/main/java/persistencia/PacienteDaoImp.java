package persistencia;

import modelo.Paciente;
import persistencia.Util.MySQLUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PacienteDaoImp implements PacienteDao {
    private final Connection connection;

    public PacienteDaoImp() throws SQLException {
        this.connection = MySQLUtil.obtenerConexion();
    }

    @Override
    public void guardar(Paciente paciente) throws SQLException {
        String sql = "INSERT INTO Paciente (nombre, dni, telefono) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, paciente.getNombre());
            ps.setString(2, paciente.getDni());
            ps.setString(3, paciente.getTelefono());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No se pudo insertar el paciente");
            }
        }
    }

    @Override
    public Paciente buscarPorId(Long id) throws SQLException {
        String sql = "SELECT * FROM Paciente WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearEntidad(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Paciente> listarTodos() throws SQLException {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT * FROM Paciente";
        try(PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while (rs.next()){
                lista.add(mapearEntidad(rs));
            }
        }

        return lista;
    }

    @Override
    public void actualizar(Paciente paciente) throws SQLException {
        String sql = "UPDATE Paciente SET nombre = ?, dni = ?, telefono = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, paciente.getNombre());
            ps.setString(2, paciente.getDni());
            ps.setString(3, paciente.getTelefono());
            ps.setLong(4, paciente.getId());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No se pudo actualizar el paciente con id: " + paciente.getId());
            }
        }
    }

    @Override
    public void eliminar(Long id) throws SQLException {
        String sql = "DELETE FROM Paciente WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No se pudo eliminar el paciente con id: " + id);
            }
        }
    }

    @Override
    public Paciente mapearEntidad(ResultSet rs) throws SQLException {
        Paciente p = new Paciente();
        p.setId(rs.getLong("id"));
        p.setNombre(rs.getString("nombre"));
        p.setDni(rs.getString("dni"));
        p.setTelefono(rs.getString("telefono"));
        return p;
    }

    @Override
    public Paciente buscarPorDni(String dni) throws SQLException {
        String sql = "SELECT * FROM paciente WHERE dni = ?";
        Paciente paciente = null;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, dni);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                paciente = mapearEntidad(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return paciente;
    }
}
