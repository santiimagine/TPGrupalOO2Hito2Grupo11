package com.unla.epicentrogourmet.controllers.api.v1;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unla.epicentrogourmet.dtos.ApiErrorDTO;
import com.unla.epicentrogourmet.dtos.RegistroUnidadVentaDTO;
import com.unla.epicentrogourmet.dtos.UnidadVentaDTO;
import com.unla.epicentrogourmet.services.IUnidadVentaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/unidades-venta")
@Tag(name = "Unidades de venta", description = "Registro y consulta de unidades de venta")
public class UnidadVentaApiController {

    private final IUnidadVentaService unidadVentaService;

    public UnidadVentaApiController(IUnidadVentaService unidadVentaService) {
        this.unidadVentaService = unidadVentaService;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Registrar una unidad de venta",
            description = "Registra una unidad de venta (food truck o puesto desarmable) junto con su responsable. "
                    + "Valida contraseñas, mail, código único y que el festival esté vigente.")
    @ApiResponse(responseCode = "201", description = "Unidad registrada")
    @ApiResponse(responseCode = "400", description = "Datos inválidos o regla de negocio incumplida",
            content = @Content(schema = @Schema(implementation = ApiErrorDTO.class)))
    public ResponseEntity<UnidadVentaDTO> registrar(@Valid @RequestBody RegistroUnidadVentaDTO dto) {
        return new ResponseEntity<>(unidadVentaService.registrar(dto), HttpStatus.CREATED);
    }
}