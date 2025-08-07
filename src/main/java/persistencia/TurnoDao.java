package persistencia;

import modelo.Turno;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

public interface TurnoDao extends EntityDao<Turno> {
    List<Turno> buscarPorPaciente(Long pacienteId) throws SQLException;
    List<Turno> buscarPorMedico(Long medicoId) throws SQLException;
    List<Turno> buscarPorFecha(Date fecha) throws SQLException;
    List<Turno> buscarPorMedicoYFecha(Long medicoId, Date fecha) throws SQLException;

}
