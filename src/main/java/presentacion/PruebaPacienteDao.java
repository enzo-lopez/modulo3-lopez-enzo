package presentacion;

import modelo.Paciente;
import persistencia.Util.MySQLUtil;
import persistencia.PacienteDaoImp;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaPacienteDao{
    public static void main(String[] args) throws SQLException {
        try(Connection conn = MySQLUtil.obtenerConexion()){
            PacienteDaoImp pacienteDao = new PacienteDaoImp();

            // Crear paciente
            Paciente p = new Paciente("Ana López", "33445566", "1144778899");
            pacienteDao.guardar(p);
            System.out.println("Paciente creado con ID: " + p.getId());

            // Buscar paciente
            Paciente p2 = pacienteDao.buscarPorId(p.getId());
            System.out.println("Paciente encontrado: " + p2.getNombre());

            // Actualizar paciente
            p2.setTelefono("1199998888");
            pacienteDao.actualizar(p2);

            // Listar pacientes
            pacienteDao.listarTodos().forEach(pac -> System.out.println(pac.getNombre()));

            // Eliminar paciente
            pacienteDao.eliminar(p2.getId());
            System.out.println("Paciente eliminado.");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
