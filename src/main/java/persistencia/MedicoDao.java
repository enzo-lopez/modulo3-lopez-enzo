package persistencia;

import modelo.DisponibilidadMedico;
import modelo.Medico;

import java.sql.SQLException;
import java.util.List;

public interface MedicoDao extends EntityDao<Medico> {
    void agregarDisponibilidad(Long medicoId, DisponibilidadMedico disponibilidad) throws SQLException;
    List<DisponibilidadMedico> obtenerDisponibilidad(Long medicoId) throws SQLException;
}
