package persistencia;

import modelo.Paciente;

import java.sql.SQLException;

public interface PacienteDao extends EntityDao<Paciente>{
    Paciente buscarPorDni(String dni) throws SQLException;
}
