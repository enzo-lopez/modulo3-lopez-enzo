package servicios;

import modelo.Paciente;
import persistencia.EntityDao;
import persistencia.PacienteDao;
import persistencia.PacienteDaoImp;

import java.sql.SQLException;
import java.util.List;

public class PacienteServiceImpl implements PacienteService {

    private final PacienteDao pacienteDao;

    public PacienteServiceImpl(PacienteDao pacienteDao){
        this.pacienteDao = pacienteDao;
    }

    @Override
    public void guardarPaciente(Paciente paciente) throws SQLException {
        Paciente existente = pacienteDao.buscarPorDni(paciente.getDni());
        if (existente != null) {
            throw new SQLException("Ya existe un paciente con ese DNI.");
        }
        pacienteDao.guardar(paciente);
    }

    @Override
    public List<Paciente> listarPacientes() throws SQLException {
        return pacienteDao.listarTodos();
    }

    @Override
    public Paciente buscarPacientePorId(Long id) throws SQLException {
        return pacienteDao.buscarPorId(id);
    }

    @Override
    public void actualizarPaciente(Paciente paciente) throws SQLException {
        if (pacienteDao.buscarPorId(paciente.getId()) == null) {
            System.out.println("No se puede actualizar: paciente no encontrado.");
        }
        pacienteDao.actualizar(paciente);
    }

    @Override
    public void eliminarPaciente(Long id) throws SQLException {
        pacienteDao.eliminar(id);
    }
}
