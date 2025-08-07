package servicios;

import modelo.DisponibilidadMedico;
import modelo.Medico;
import persistencia.DisponibilidadMedicoDao;
import persistencia.MedicoDao;

import java.sql.SQLException;
import java.util.List;

public class MedicoServiceImpl implements MedicoService {
    private final MedicoDao medicoDao;
    private final DisponibilidadMedicoDao disponibilidadDao;

    public MedicoServiceImpl(MedicoDao medicoDao, DisponibilidadMedicoDao disponibilidadDao){
        this.medicoDao = medicoDao;
        this.disponibilidadDao = disponibilidadDao;
    }
    @Override
    public void registrarMedico(Medico medico) throws SQLException {
        if (medico.getNombre() == null || medico.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre del médico es obligatorio");
        }
        if (medico.getEspecialidad() == null || medico.getEspecialidad().isEmpty()) {
            throw new IllegalArgumentException("La especialidad del médico es obligatoria");
        }
        medicoDao.guardar(medico);
    }

    @Override
    public Medico buscarPorId(Long id) throws SQLException {
        Medico medico = medicoDao.buscarPorId(id);
        if (medico == null) {
            throw new IllegalArgumentException("No se encontró un médico con id: " + id);
        }
        return medico;
    }

    @Override
    public List<Medico> listarTodos() throws SQLException {
        return medicoDao.listarTodos();
    }

    @Override
    public void eliminarMedico(Long id) throws SQLException {
        medicoDao.eliminar(id);
    }

    @Override
    public void agregarDisponibilidad(Long medicoId, DisponibilidadMedico disponibilidad) throws SQLException {
        Medico medico = medicoDao.buscarPorId(medicoId);
        if (medico == null) {
            throw new IllegalArgumentException("El médico con ID " + medicoId + " no existe.");
        }
        disponibilidad.setMedicoId(medicoId);
        disponibilidadDao.guardar(disponibilidad);
    }

    @Override
    public List<DisponibilidadMedico> listarDisponibilidad(Long medicoId) throws SQLException {
        return disponibilidadDao.buscarPorMedicoId(medicoId);
    }

    @Override
    public void eliminarDisponibilidad(Long disponibilidadId) throws SQLException {
        disponibilidadDao.eliminar(disponibilidadId);
    }
}
