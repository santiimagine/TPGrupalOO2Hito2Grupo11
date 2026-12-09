package com.unla.epicentrogourmet.controllers.api.v1;

import com.unla.epicentrogourmet.dtos.ApiErrorDTO;
import com.unla.epicentrogourmet.dtos.EmpleadoFormDTO;
import com.unla.epicentrogourmet.dtos.EmpleadoGestionDTO;
import com.unla.epicentrogourmet.services.IGestionEmpleadoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.web.bind.annotation.*;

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

    @ExceptionHandler(MailException.class)
    public ResponseEntity<ApiErrorDTO> errorMail(MailException e){
        return ResponseEntity.badRequest().body(new ApiErrorDTO(400, "No se pudo enviar el mail al empleado, no se completó el alta.", List.of()));
    }

}
