package servicios;

import modelo.DisponibilidadMedico;
import modelo.Medico;

import java.sql.SQLException;
import java.util.List;

public interface MedicoService {
    void registrarMedico(Medico medico) throws SQLException;
    Medico buscarPorId(Long id) throws SQLException;
    List<Medico> listarTodos() throws SQLException;
    void eliminarMedico(Long id) throws SQLException;

    void agregarDisponibilidad(Long medicoId, DisponibilidadMedico disponibilidad) throws SQLException;
    List<DisponibilidadMedico> listarDisponibilidad(Long medicoId) throws SQLException;
    void eliminarDisponibilidad(Long disponibilidadId) throws SQLException;
}
