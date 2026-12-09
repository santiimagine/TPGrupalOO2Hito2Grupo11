package com.unla.epicentrogourmet.controllers.api.v1;

import com.unla.epicentrogourmet.dtos.ApiErrorDTO;
import com.unla.epicentrogourmet.dtos.EmpleadoFormDTO;
import com.unla.epicentrogourmet.dtos.EmpleadoGestionDTO;
import com.unla.epicentrogourmet.entities.enums.TipoEmpleado;
import com.unla.epicentrogourmet.services.IGestionEmpleadoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/empleados")
@Tag(name = "Empleados", description = "Personal de las unidades de venta")
public class EmpleadoApiController {

    private final IGestionEmpleadoService gestionEmpleadoService;

    public EmpleadoApiController(IGestionEmpleadoService gestionEmpleadoService) {
        this.gestionEmpleadoService = gestionEmpleadoService;
    }

    @PostMapping
    @Operation(summary = "Dar de alta un empleado en una unidad de venta",
            description = "Crea un cocinero o cajero y le envia por mail su contraseña inicial."
                    + "El festival de la unidad no puede haber terminado y el empleado debe ser mayor de edad.")
    @ApiResponse(responseCode = "201", description = "Empleado creado")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    public ResponseEntity<EmpleadoGestionDTO> crear (@Valid @RequestBody EmpleadoFormDTO empleadoFormDTO){

        EmpleadoGestionDTO creado = gestionEmpleadoService.altaPorUnidad(empleadoFormDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);

    }

    @GetMapping
    @Operation(summary = "Listar y filtrar empleados activos de una unidad de venta",
            description = "Los filtros son opcionales, se pueden combinar. El resultado se ordena por nombre y apellido.")
    @ApiResponse(responseCode = "200", description = "Empleados que coinciden con los filtros.")
    @ApiResponse(responseCode = "400", description = "Unidad inexistente, fecha invalida o parametro invalido.",
            content = @Content(schema = @Schema(implementation = ApiErrorDTO.class)))
    public ResponseEntity<List<EmpleadoGestionDTO>> listar(@Parameter(description = "Id unidad de venta", example = "1")
                                                           @RequestParam Integer unidadVentaId,
                                                           @Parameter(description = "nombre y apellido, o DNI")
                                                           @RequestParam(required = false) String texto,
                                                           @Parameter(description = "Fecha de ingreso desde (YYYY-MM-DD)", example = "2026-11-30")
                                                           @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaDesde,
                                                           @Parameter(description = "Fecha de ingreso hasta (YYYY-MM_DD)", example = "2026-12-30")
                                                           @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaHasta,
                                                           @Parameter(description = "Tipo de empleado")
                                                           @RequestParam(required = false) TipoEmpleado tipoEmpleado) {

        return ResponseEntity.ok(gestionEmpleadoService.traerActivosPorUnidad(unidadVentaId, texto, fechaDesde, fechaHasta, tipoEmpleado));

    }

    @ExceptionHandler(MailException.class)
    public ResponseEntity<ApiErrorDTO> errorMail(MailException e){
        return ResponseEntity.badRequest().body(new ApiErrorDTO(400, "No se pudo enviar el mail al empleado, no se completó el alta.", List.of()));
    }

    @ExceptionHandler({MissingServletRequestParameterException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ApiErrorDTO> parametroInvalido(Exception e){

        return ResponseEntity.badRequest().body(new ApiErrorDTO(400, "Parametro invalido", List.of()));

    }

}
