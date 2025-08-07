package controladores;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import modelo.Turno;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import servicios.TurnoService;

import java.sql.SQLException;
import java.util.List;

@Tag(name = "Turno", description = "Operaciones ABML sobre los turnos.")
@RestController@RequestMapping("/api/turnos")
public class TurnoControllerSimulado {
    @Autowired
    private TurnoService turnoService;

    @Operation(summary = "Obtener todos los turnos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de turnos obtenida correctamente")
    })
    @GetMapping
    public ResponseEntity<List<Turno>> obtenerTurnos() throws SQLException {
        return ResponseEntity.ok(turnoService.listarTodos());
    }
// -------------------------------------------------------

    @Operation(summary = "Crear un nuevo turno")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Turno creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos")
    })
    @PostMapping
    public ResponseEntity<Turno> createTurno(
            @Parameter(
            description = "idPaciente(Long), idMedico(Long)" +
                    "fecha(Date), hora(Time)", required = true)
            @RequestBody Turno turno) throws SQLException {
        Turno nuevoTurno = new Turno(); //turnoService.registrarTurno(turno);
        return ResponseEntity.status(201).body(nuevoTurno);
    }
// -------------------------------------------------------

    @Operation(summary = "Eliminar un turno por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Turno eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Turno no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelarTurno(
            @Parameter(description = "ID del turno a eliminar", required = true)
            @PathVariable Long id) throws SQLException {
        turnoService.cancelarTurno(id);
        return ResponseEntity.ok().build();
    }
}
