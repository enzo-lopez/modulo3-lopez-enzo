package persistencia;

import modelo.DiaSemana;
import modelo.DisponibilidadMedico;
import persistencia.Util.MySQLUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DisponibilidadMedicoDaoImpl implements DisponibilidadMedicoDao {
    private final Connection connection;

    public DisponibilidadMedicoDaoImpl() throws SQLException {
        this.connection = MySQLUtil.obtenerConexion();
    }


    @Override
    public List<DisponibilidadMedico> buscarPorMedicoId(Long medicoId) throws SQLException {
        String sql = "SELECT * FROM DisponibilidadMedico WHERE medico_id = ?";
        List<DisponibilidadMedico> lista = new ArrayList<>();

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, medicoId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearEntidad(rs));
                }
            }
        }
        return lista;
    }

    @Override
    public void eliminarPorMedicoId(Long medicoId) throws SQLException {
        String sql = "DELETE FROM DisponibilidadMedico WHERE medico_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, medicoId);
            stmt.executeUpdate();
        }
    }

    @Override
    public void guardar(DisponibilidadMedico d) throws SQLException {
        String sql = "INSERT INTO DisponibilidadMedico (medico_id, dia_semana, hora_desde, hora_hasta) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setLong(1, d.getMedicoId());
            stmt.setString(2, d.getDiaSemana().name());
            stmt.setTime(3, Time.valueOf(d.getHoraDesde().toLocalTime()));
            stmt.setTime(4, Time.valueOf(d.getHoraHasta().toLocalTime()));

            stmt.executeUpdate();
        }
    }

    @Override
    public void eliminar(Long idDisponibilidad) throws SQLException {
        String sql = "DELETE FROM DisponibilidadMedico WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, idDisponibilidad);
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No se pudo eliminar la disponibilidad con id: " + idDisponibilidad);
            }
        }
    }

    @Override
    public DisponibilidadMedico buscarPorId(Long id) throws SQLException {
        String sql = "SELECT * FROM DisponibilidadMedico WHERE id = ?";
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
    public DisponibilidadMedico mapearEntidad(ResultSet rs) throws SQLException {
        DisponibilidadMedico disponibilidad = new DisponibilidadMedico();
        disponibilidad.setId(rs.getLong("id"));
        disponibilidad.setMedicoId(rs.getLong("medico_id"));
        disponibilidad.setDiaSemana(DiaSemana.valueOf(rs.getString("dia_semana").toUpperCase())); // enum
        disponibilidad.setHoraDesde(Time.valueOf(rs.getTime("hora_desde").toLocalTime()));
        disponibilidad.setHoraHasta(Time.valueOf(rs.getTime("hora_hasta").toLocalTime()));
        return disponibilidad;    }
}
