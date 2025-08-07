package servicios;

import modelo.Turno;
import persistencia.TurnoDao;
import persistencia.TurnoDaoImp;

import java.sql.SQLException;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

public class TurnoServiceImp implements TurnoService {
    private final TurnoDao turnoDao;

    public TurnoServiceImp(TurnoDao  turnoDao) {
        this.turnoDao = turnoDao;
    }

    @Override
    public void registrarTurno(Turno turno) throws SQLException {
        if (turno.getPacienteid() == null || turno.getMedicoId() == null || turno.getFecha() == null || turno.getHora() == null) {
            throw new IllegalArgumentException("Todos los campos obligatorios del turno deben estar completos.");
        }
        // Si no es urgente, se valida el rango horario
        if (!turno.isUrgencia()) {
            LocalTime hora = turno.getHora().toLocalTime();
            LocalTime desde = LocalTime.of(8, 0);
            LocalTime hasta = LocalTime.of(18, 0);
            if (hora.isBefore(desde) || hora.isAfter(hasta)) {
                throw new IllegalArgumentException("Los turnos no urgentes deben estar entre las 08:00 y las 18:00.");
            }
        // Verificar si el medico ya tiene un turno en esa fecha y hora
        List<Turno> turnosMedico = turnoDao.buscarPorMedicoYFecha(turno.getMedicoId(), turno.getFecha());
        for (Turno t : turnosMedico) {
            if (t.getHora().equals(turno.getHora())) {
                throw new IllegalArgumentException("El médico ya tiene un turno asignado en esa fecha y hora.");
            }
        }
        turnoDao.guardar(turno);
    }
    }

    @Override
    public void cancelarTurno(Long turnoId) throws SQLException {
        Turno turno = turnoDao.buscarPorId(turnoId);
        if (turno == null) {
            throw new IllegalArgumentException("El turno no existe.");
        }
        turno.setEstado("Cancelado");
        turnoDao.actualizar(turno);
    }

    @Override
    public void actualizarEstado(Long turnoId, String nuevoEstado) throws SQLException {
        Turno turno = turnoDao.buscarPorId(turnoId);
        if (turno == null) {
            throw new IllegalArgumentException("Turno no encontrado.");
        }
        turno.setEstado(nuevoEstado);
        turnoDao.actualizar(turno);
    }

    @Override
    public List<Turno> obtenerTurnosPorPaciente(Long pacienteId) throws SQLException {
        return turnoDao.buscarPorPaciente(pacienteId);
    }

    @Override
    public List<Turno> obtenerTurnosPorMedico(Long medicoId) throws SQLException {
        return turnoDao.buscarPorMedico(medicoId);
    }

    @Override
    public List<Turno> obtenerTurnosPorFeha(Date fecha) throws SQLException {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha no puede ser nula.");
        }

        Date hoy = new Date(System.currentTimeMillis());
        if (fecha.before(hoy)) {
            throw new IllegalArgumentException("No se pueden obtener turnos de fechas pasadas.");
        }

        return turnoDao.buscarPorFecha(fecha);
    }

    @Override
    public Turno obtenerTurnoPorId(Long id) throws SQLException {
        return turnoDao.buscarPorId(id);
    }

    @Override
    public List<Turno> listarTodos() throws SQLException {
        return turnoDao.listarTodos();
    }
}
