package com.unla.epicentrogourmet.controllers.api.v1;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unla.epicentrogourmet.dtos.ApiErrorDTO;
import com.unla.epicentrogourmet.dtos.PlatoApiRequestDTO;
import com.unla.epicentrogourmet.dtos.PlatoListadoDTO;
import com.unla.epicentrogourmet.services.IPlatoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/platos")
@Tag(name = "Platos", description = "Menú de las unidades de venta")
public class ApiPlatoController {

	private final IPlatoService platoService;

	public ApiPlatoController(IPlatoService platoService) {
		this.platoService = platoService;
	}

	@PostMapping
	@Operation(summary = "Agregar un plato al menú de una unidad de venta",
			description = "El nombre no puede repetirse en la unidad y el festival de la unidad no puede haber terminado.")
	@ApiResponse(responseCode = "201", description = "Plato creado")
	@ApiResponse(responseCode = "400", description = "Datos inválidos o regla de negocio incumplida",
			content = @Content(schema = @Schema(implementation = ApiErrorDTO.class)))
	public ResponseEntity<PlatoListadoDTO> crear(@Valid @RequestBody PlatoApiRequestDTO plato) {
		PlatoListadoDTO creado = platoService.altaPorUnidad(plato.getUnidadVentaId(), plato);
		return ResponseEntity.status(HttpStatus.CREATED).body(creado);
	}
}
