package controladores;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import modelo.Paciente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import servicios.PacienteService;

import java.sql.SQLException;

@Tag(name = "Paciente", description = "Operaciones ABML sobre pacientes")
@RestController@RequestMapping("/api/pacientes")
public class PacienteControllerSimulado {

    @Autowired
    private PacienteService pacienteService;

    @Operation(
            summary = "Agrega un nuevo paciente",
            description = "Agrega un paciente a la bd solicitando" +
                    "su nombre(String), dni(String) y telefono(String).",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Paciente agregado correctamente",
                            content = @Content(
                                schema = @Schema(implementation = Paciente.class)
                            )
                    ),
                    @ApiResponse(responseCode = "400", description = "Datos nulos o invalidos")
            }
    )
    @PostMapping
    public String agregarPaciente(
            @Parameter(description = "Objeto Paciente con todos sus datos")
            Paciente paciente) throws SQLException {
                pacienteService.guardarPaciente(paciente);
        return "3312 Simulacro terminado";
    }
// -------------------------------------------------------
    @Operation(
            summary = "Obtener un paciente por ID",
            description = "Busca un paciente existente en la bd a partir de su ID (tipo Long).",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Paciente encontrado correctamente",
                            content = @Content(
                                    schema = @Schema(implementation = Paciente.class)
                            )
                    ),
                    @ApiResponse(responseCode = "404", description = "Paciente no encontrado")
            }
    )
    @GetMapping("/{id}")
    public Paciente obtenerPacientePorId(
            @Parameter(description = "ID del paciente a buscar") @PathVariable Long id
    ) throws SQLException {
        return pacienteService.buscarPacientePorId(id);
    }
    // -------------------------------------------------------
    @Operation(
            summary = "Eliminar un paciente por ID",
            description = "Elimina un paciente existente en la bd mediante su ID.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Paciente eliminado correctamente"),
                    @ApiResponse(responseCode = "404", description = "Paciente no encontrado")
            }
    )
    @DeleteMapping("/{id}")
    public String eliminarPaciente(
            @Parameter(description = "ID del paciente a eliminar") @PathVariable Long id
    ) throws SQLException {
        pacienteService.eliminarPaciente(id);
        return "Paciente con ID " + id + " eliminado.";
    }

}
