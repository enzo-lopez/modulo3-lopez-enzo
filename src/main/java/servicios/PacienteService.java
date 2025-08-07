package servicios;

import modelo.Paciente;

import java.sql.SQLException;
import java.util.List;

public interface PacienteService {
    void guardarPaciente(Paciente paciente) throws SQLException;
    List<Paciente> listarPacientes() throws SQLException;
    Paciente buscarPacientePorId(Long id) throws SQLException;
    void actualizarPaciente(Paciente paciente) throws SQLException;
    void eliminarPaciente(Long id) throws SQLException;
}
