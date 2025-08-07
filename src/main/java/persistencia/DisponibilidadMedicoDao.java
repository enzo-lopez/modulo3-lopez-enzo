package persistencia;

import modelo.DisponibilidadMedico;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public interface DisponibilidadMedicoDao{
    List<DisponibilidadMedico> buscarPorMedicoId(Long medicoId) throws SQLException;
    void eliminarPorMedicoId(Long medicoId) throws SQLException;
    void guardar(DisponibilidadMedico d) throws SQLException;
    void eliminar(Long idDisponibilidad) throws SQLException;
    DisponibilidadMedico buscarPorId(Long id) throws SQLException;
    DisponibilidadMedico mapearEntidad(ResultSet rs) throws SQLException;
}
