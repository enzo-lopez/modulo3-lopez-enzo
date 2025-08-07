package servicios;

import modelo.Turno;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

public interface TurnoService {
    void registrarTurno(Turno turno) throws SQLException;
    void cancelarTurno(Long turnoId) throws SQLException;
    void actualizarEstado(Long turnoId, String nuevoEstado) throws SQLException;
    List<Turno> obtenerTurnosPorPaciente(Long pacienteId) throws SQLException;
    List<Turno> obtenerTurnosPorMedico(Long medicoId) throws SQLException;
    List<Turno> obtenerTurnosPorFeha(Date fecha) throws SQLException;
    Turno obtenerTurnoPorId(Long id) throws SQLException;
    List<Turno> listarTodos() throws SQLException;
}
