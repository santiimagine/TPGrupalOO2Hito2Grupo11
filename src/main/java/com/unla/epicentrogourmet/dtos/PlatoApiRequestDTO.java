package com.unla.epicentrogourmet.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//Cuerpo del POST de plato en la API. Hereda los datos y validaciones del formulario web y suma la unidad.
@Getter @Setter @NoArgsConstructor
public class PlatoApiRequestDTO extends PlatoFormDTO {

	@Schema(description = "Id de la unidad de venta a la que se agrega el plato", example = "1")
	@NotNull(message = "La unidad de venta es obligatoria")
	private Integer unidadVentaId;
}
