package com.unla.epicentrogourmet.controllers.api.v1;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.unla.epicentrogourmet.dtos.ApiErrorDTO; // ajustá al paquete real
import com.unla.epicentrogourmet.services.ICajaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/cajas")
@Tag(name = "Cajas", description = "Operaciones relacionadas con las cajas")
public class CajaApiController {

    private final ICajaService cajaService;

    public CajaApiController(ICajaService cajaService) {
        this.cajaService = cajaService;
    }

    @PostMapping("/cerrar")
    @Operation(summary = "Cerrar la caja de un cajero",
            description = "La caja debe pertenecer al cajero y a la unidad de venta indicados, tener la fecha informada y no estar cerrada.")
    @ApiResponse(responseCode = "200", description = "Caja cerrada correctamente")
    @ApiResponse(responseCode = "400", description = "Datos inválidos o regla de negocio incumplida",
            content = @Content(schema = @Schema(implementation = ApiErrorDTO.class)))
    public ResponseEntity<String> cerrarCaja(
            @Parameter(description = "Id de la caja", example = "817")
            @RequestParam Integer cajaId,
            @Parameter(description = "Id del cajero dueño de la caja", example = "14")
            @RequestParam Integer cajeroId,
            @Parameter(description = "Id de la unidad de venta de la caja", example = "5")
            @RequestParam Integer unidadVentaId,
            @Parameter(description = "Fecha de la caja (yyyy-MM-dd)", example = "2026-12-03")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {

        return ResponseEntity.ok(cajaService.cerrarCaja(cajaId, cajeroId, unidadVentaId, fecha));
    }
}