package com.unla.epicentrogourmet.controllers.api.v1;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.unla.epicentrogourmet.dtos.ApiErrorDTO;
import com.unla.epicentrogourmet.dtos.PlatoApiRequestDTO;
import com.unla.epicentrogourmet.dtos.PlatoListadoDTO;
import com.unla.epicentrogourmet.services.IPlatoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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

	@GetMapping
	@Operation(summary = "Listar y filtrar los platos activos de una unidad de venta",
			description = "Los filtros de nombre y precio son opcionales y se pueden combinar. El resultado sale ordenado por nombre.")
	@ApiResponse(responseCode = "200", description = "Platos que cumplen los filtros (la lista puede venir vacía)")
	@ApiResponse(responseCode = "400", description = "Unidad inexistente o rango de precios inválido",
			content = @Content(schema = @Schema(implementation = ApiErrorDTO.class)))
	public ResponseEntity<List<PlatoListadoDTO>> listar(
			@Parameter(description = "Id de la unidad de venta", example = "1")
			@RequestParam Integer unidadVentaId,
			@Parameter(description = "Parte del nombre del plato, sin distinguir mayúsculas")
			@RequestParam(required = false) String nombre,
			@Parameter(description = "Precio de venta mínimo")
			@RequestParam(required = false) Double precioMin,
			@Parameter(description = "Precio de venta máximo")
			@RequestParam(required = false) Double precioMax) {
		return ResponseEntity.ok(platoService.listarPorUnidad(unidadVentaId, nombre, precioMin, precioMax));
	}

	//Sin esto, un parámetro faltante o mal escrito termina en la pantalla de login en vez de un error JSON
	@ExceptionHandler({ MissingServletRequestParameterException.class, MethodArgumentTypeMismatchException.class })
	public ResponseEntity<ApiErrorDTO> parametroInvalido(Exception e) {
		return ResponseEntity.badRequest().body(new ApiErrorDTO(400,
				"Falta unidadVentaId o algún parámetro tiene un formato inválido", List.of()));
	}
}
