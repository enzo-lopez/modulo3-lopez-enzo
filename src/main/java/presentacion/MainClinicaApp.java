package presentacion;

import modelo.*;
import persistencia.DisponibilidadMedicoDaoImpl;
import persistencia.MedicoDaoImp;
import persistencia.PacienteDaoImp;
import persistencia.TurnoDaoImp;
import servicios.*;

import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class MainClinicaApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
        PacienteDaoImp pDao = new PacienteDaoImp();
        PacienteService pacienteService = new PacienteServiceImpl(pDao);

        MedicoDaoImp mDao = new MedicoDaoImp();
        DisponibilidadMedicoDaoImpl dmDao = new DisponibilidadMedicoDaoImpl();
        MedicoService medicoService = new MedicoServiceImpl(mDao, dmDao);

        TurnoDaoImp tDao = new TurnoDaoImp();
        TurnoService turnoService = new TurnoServiceImp(tDao);

        int opcion;
        do {
            System.out.println("\n===== MENÚ CLÍNICA =====");
            System.out.println("1 - Crear paciente");
            System.out.println("2 - Crear médico");
            System.out.println("3 - Agregar disponibilidad a medico");
            System.out.println("4 - Crear turno");
            System.out.println("5 - Ver turnos de un paciente");
            System.out.println("6 - Cancelar turno");
            System.out.println("7 - Listar pacientes");
            System.out.println("8 - Listar medicos");
            System.out.println("0 - Salir");
            System.out.print("Seleccione una opción: ");
            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del paciente: ");
                    String nombreP = scanner.nextLine();
                    System.out.print("DNI: ");
                    String dni = scanner.nextLine();
                    System.out.print("Telefono: ");
                    String tel = scanner.nextLine();
                    pacienteService.guardarPaciente(new Paciente(nombreP,dni,tel));
                    break;
                case 2:
                    System.out.print("Nombre del médico: ");
                    String nombreM = scanner.nextLine();
                    System.out.print("Especialidad: ");
                    String especialidad = scanner.nextLine();
                    medicoService.registrarMedico(new Medico(nombreM, especialidad));
                    break;
                case 3:
                    System.out.print("ID del médico: ");
                    Long medId = Long.parseLong(scanner.nextLine());
                    System.out.print("Día de la semana (LUNES a VIERNES): ");
                    DiaSemana dia = DiaSemana.valueOf(scanner.nextLine().toUpperCase());
                    System.out.print("Hora desde (HH:MM): ");
                    LocalTime desde = LocalTime.parse(scanner.nextLine());
                    System.out.print("Hora hasta (HH:MM): ");
                    LocalTime hasta = LocalTime.parse(scanner.nextLine());
                    DisponibilidadMedico disp = new DisponibilidadMedico(medId, dia, Time.valueOf(desde), Time.valueOf(hasta));
                    medicoService.agregarDisponibilidad(medId, disp);
                    break;
                case 4:
                    System.out.print("ID del paciente: ");
                    Long idPaciente = Long.valueOf(scanner.nextLine());
                    Paciente paciente = pacienteService.buscarPacientePorId(idPaciente);
                    if (paciente == null) {
                        System.out.println("Paciente no encontrado.");
                        break;
                    }
                    System.out.print("ID del médico: ");
                    Long medicoId = Long.parseLong(scanner.nextLine());
                    System.out.print("Fecha del turno (YYYY-MM-DD): ");
                    LocalDate fechaTurno = LocalDate.parse(scanner.nextLine());
                    System.out.print("Hora del turno (HH:MM): ");
                    LocalTime horaTurno = LocalTime.parse(scanner.nextLine());
                    System.out.print("¿Es una urgencia? (true/false): ");
                    boolean urgencia = Boolean.parseBoolean(scanner.nextLine());
                    String estado = "Confirmado";
                    turnoService.registrarTurno(new Turno(paciente.getId(), medicoId, Date.valueOf(fechaTurno), Time.valueOf(horaTurno), urgencia, estado));
                    break;
                case 5:
                    System.out.print("ID del paciente: ");
                    Long idP = Long.valueOf(scanner.nextLine());
                    Paciente pac = pacienteService.buscarPacientePorId(idP);
                    if (pac == null) {
                        System.out.println("Paciente no encontrado.");
                        break;
                    }
                    List<Turno> turnos = turnoService.obtenerTurnosPorPaciente(pac.getId());
                    turnos.forEach(System.out::println);
                    break;
                case 6:
                    System.out.print("ID del turno a cancelar: ");
                    Long turnoId = Long.parseLong(scanner.nextLine());
                    turnoService.cancelarTurno(turnoId);
                    break;
                case 7:
                    List<Paciente> pacientes = pacienteService.listarPacientes();
                    System.out.println("\nListado de pacientes:");
                    for (Paciente p : pacientes) {
                        System.out.println(p);
                    }
                    break;
                case 8:
                    List<Medico> medicos = medicoService.listarTodos();
                    System.out.println("\nListado de médicos:");
                    for (Medico m : medicos) {
                        System.out.println(m);
                    }
                    break;
                case 0:
                    System.out.println("Saliendo de la aplicación...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        scanner.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
