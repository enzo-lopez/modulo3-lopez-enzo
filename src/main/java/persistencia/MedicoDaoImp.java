package persistencia;

import modelo.DiaSemana;
import modelo.DisponibilidadMedico;
import modelo.Medico;
import persistencia.Util.MySQLUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicoDaoImp implements MedicoDao {
    private final Connection connection;

    public MedicoDaoImp() throws SQLException {
        this.connection = MySQLUtil.obtenerConexion();
    }

    @Override
    public void guardar(Medico medico) throws SQLException {
        String sql = "INSERT INTO Medico (nombre, especialidad) VALUES (?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, medico.getNombre());
            stmt.setString(2, medico.getEspecialidad());
            stmt.executeUpdate();
        }
    }

    @Override
    public Medico buscarPorId(Long id) throws SQLException {
        String sql = "SELECT * FROM Medico WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearEntidad(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Medico> listarTodos() throws SQLException{
        List<Medico> lista = new ArrayList<>();
        String sql = "SELECT * FROM Medico";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
             while (rs.next()) {
                lista.add(mapearEntidad(rs));
             }
        }
        return lista;
    }

    @Override
    public void actualizar(Medico medico) throws SQLException {
        String sql = "UPDATE Medico SET nombre = ?, especialidad = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, medico.getNombre());
            stmt.setString(2, medico.getEspecialidad());
            stmt.setLong(3, medico.getId());
            stmt.executeUpdate();
        }
    }

    @Override
    public void eliminar(Long id) throws SQLException {
        String sql = "DELETE FROM Medico WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    @Override
    public Medico mapearEntidad(ResultSet rs) throws SQLException {
        Medico medico = new Medico();
        medico.setId(rs.getLong("id"));
        medico.setNombre(rs.getString("nombre"));
        medico.setEspecialidad(rs.getString("especialidad"));
        medico.setDisponibilidad(new ArrayList<>()); //arreglar
        return medico;
    }


    @Override
    public void agregarDisponibilidad(Long medicoId, DisponibilidadMedico disponibilidad) throws SQLException {
        String sql = "INSERT INTO DisponibilidadMedico (medico_id, dia_semana, hora_desde, hora_hasta) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, medicoId);
            stmt.setString(2, disponibilidad.getDiaSemana().name());
            stmt.setTime(3, disponibilidad.getHoraDesde());
            stmt.setTime(4, disponibilidad.getHoraHasta());
            stmt.executeUpdate();
        }
    }

    @Override
    public List<DisponibilidadMedico> obtenerDisponibilidad(Long medicoId) throws SQLException {
        List<DisponibilidadMedico> lista = new ArrayList<>();
        String sql = "SELECT * FROM DisponibilidadMedico WHERE medico_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, medicoId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    DisponibilidadMedico disp = new DisponibilidadMedico();
                    disp.setId(rs.getLong("id"));
                    disp.setDiaSemana(DiaSemana.valueOf(rs.getString("dia_semana")));
                    disp.setHoraDesde(rs.getTime("hora_desde"));
                    disp.setHoraHasta(rs.getTime("hora_hasta"));
                    lista.add(disp);
                }
            }
        }
        return lista;
    }
}
