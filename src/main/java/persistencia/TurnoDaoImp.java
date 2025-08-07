package persistencia;

import modelo.Turno;
import persistencia.Util.MySQLUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TurnoDaoImp implements TurnoDao {
    private final Connection connection;

    public TurnoDaoImp() throws SQLException {
        this.connection = MySQLUtil.obtenerConexion();
    }

    @Override
    public List<Turno> buscarPorPaciente(Long pacienteId) throws SQLException {
        String sql = "SELECT * FROM Turno WHERE pacienteid = ?";
        List<Turno> turnos = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, pacienteId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    turnos.add(mapearEntidad(rs));
                }
            }
        }
        return turnos;
    }

    @Override
    public List<Turno> buscarPorMedico(Long medicoId) throws SQLException {
        String sql = "SELECT * FROM Turno WHERE medico_id = ?";
        List<Turno> turnos = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, medicoId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    turnos.add(mapearEntidad(rs));
                }
            }
        }
        return turnos;
    }

    @Override
    public List<Turno> buscarPorFecha(Date fecha) throws SQLException {
        String sql = "SELECT * FROM Turno WHERE fecha = ?";
        List<Turno> turnos = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDate(1, (java.sql.Date) fecha);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    turnos.add(mapearEntidad(rs));
                }
            }
        }
        return turnos;
    }

    @Override
    public List<Turno> buscarPorMedicoYFecha(Long medicoId, Date fecha) throws SQLException {
        List<Turno> turnos = new ArrayList<>();
        String sql = "SELECT * FROM turno WHERE medico_id = ? AND fecha = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, medicoId);
            ps.setDate(2, (java.sql.Date) fecha);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Turno turno = mapearEntidad(rs);
                    turnos.add(turno);
                }
            }
        }

        return turnos;
    }

    @Override
    public void guardar(Turno turno) throws SQLException {
        String sql = "INSERT INTO Turno (paciente_id, medico_id, fecha, hora, urgencia, estado) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setLong(1, turno.getPacienteid());
            stmt.setLong(2, turno.getMedicoId());
            stmt.setDate(3, (java.sql.Date) turno.getFecha());
            stmt.setTime(4, turno.getHora());
            stmt.setBoolean(5, turno.isUrgencia());
            stmt.setString(6, turno.getEstado());
            stmt.executeUpdate();
        }
    }

    @Override
    public Turno buscarPorId(Long id) throws SQLException {
        String sql = "SELECT * FROM Turno WHERE id = ?";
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
    public List<Turno> listarTodos() throws SQLException {
        String sql = "SELECT * FROM Turno";
        List<Turno> lista = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearEntidad(rs));
            }
        }
        return lista;
    }

    @Override
    public void actualizar(Turno turno) throws SQLException {
        String sql = "UPDATE Turno SET paciente_id = ?, medico_id = ?, fecha = ?, hora = ?, urgencia = ?, estado = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, turno.getPacienteid());
            stmt.setLong(2, turno.getMedicoId());
            stmt.setDate(3, (java.sql.Date) turno.getFecha());
            stmt.setTime(4, turno.getHora());
            stmt.setBoolean(5, turno.isUrgencia());
            stmt.setString(6, turno.getEstado());
            stmt.setLong(7, turno.getId());
            stmt.executeUpdate();
        }
    }

    @Override
    public void eliminar(Long id) throws SQLException {
        String sql = "DELETE FROM Turno WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    @Override
    public Turno mapearEntidad(ResultSet rs) throws SQLException {
        Turno turno = new Turno();
        turno.setId(rs.getLong("id"));
        turno.setPacienteid(rs.getLong("pacienteid"));
        turno.setMedicoId(rs.getLong("medicoId"));
        turno.setFecha(rs.getDate("fecha"));
        turno.setHora(rs.getTime("hora"));
        turno.setUrgencia(rs.getBoolean("urgencia"));
        turno.setEstado(rs.getString("estado"));
        return turno;
    }
}
