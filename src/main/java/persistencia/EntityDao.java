package persistencia;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public interface EntityDao<T> {
    void guardar(T entidad) throws SQLException;
    T buscarPorId(Long id) throws SQLException;
    List<T> listarTodos() throws SQLException;
    void actualizar(T entidad) throws SQLException;
    void eliminar(Long id) throws SQLException;
    T mapearEntidad(ResultSet rs) throws SQLException;
}
