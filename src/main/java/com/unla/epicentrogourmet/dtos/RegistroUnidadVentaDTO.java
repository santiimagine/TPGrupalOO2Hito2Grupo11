package com.unla.epicentrogourmet.dtos;

import com.unla.epicentrogourmet.entities.enums.TipoUnidad;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor

public class RegistroUnidadVentaDTO {

    // ---- Datos del responsable ----
    @Schema(description = "Mail del responsable de la unidad (será su usuario)", example = "nuevo.responsable@example.com")
    @NotBlank(message = "El mail es obligatorio")
    @Email(message = "El mail no es válido")
    @Size(max = 100, message = "El mail no puede superar los 100 caracteres")
    private String mail;

    @Schema(description = "Contraseña del responsable (entre 6 y 50 caracteres)", example = "test1234")
    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 6, max = 50, message = "La contraseña debe tener entre 6 y 50 caracteres")
    private String contrasenia;

    @Schema(description = "Debe coincidir con la contraseña", example = "test1234")
    @NotBlank(message = "Debe repetir la contraseña")
    private String repetirContrasenia;

    // ---- Datos de la unidad de venta ----
    @Schema(description = "Nombre comercial de la unidad", example = "Burger Api Truck")
    @NotBlank(message = "El nombre comercial es obligatorio")
    @Size(max = 100, message = "El nombre comercial no puede superar los 100 caracteres")
    private String nombreComercial;

    @Schema(description = "Superficie que ocupa, en m2", example = "12.5")
    @NotNull(message = "La superficie es obligatoria")
    @Positive(message = "La superficie debe ser mayor a 0")
    private Double superficie;

    @Schema(description = "Código único de 10 caracteres (mayúsculas y números)", example = "API0000001")
    @NotNull(message = "El codigo es obligatorio")
    @Pattern(regexp = "^[A-Z0-9]{10}$", message = "El codigo debe tener 10 caracteres: solo mayusculas y numeros")
    private String codigo;

    @Schema(description = "Id del festival (tiene que estar vigente)", example = "2")
    @NotNull(message = "Debe elegir un festival")
    private Integer festivalId;

    @Schema(description = "Tipo de unidad", example = "FOOD_TRUCK")
    @NotNull(message = "Debe elegir el tipo de unidad")
    private TipoUnidad tipo;

    // ---- Solo si es Food Truck ----
    @Schema(description = "Patente. Solo para FOOD_TRUCK", example = "AB123CD")
    private String patente;

    @Schema(description = "Si necesita conexión eléctrica. Solo para FOOD_TRUCK", example = "true")
    private boolean requiereElectricidad;

    // ---- Solo si es Puesto Desarmable ----
    @Schema(description = "Cantidad de carpas. Solo para PUESTO_DESARMABLE", example = "3")
    @Min(value = 1, message = "Debe tener al menos 1 carpa")
    private Integer cantidadCarpas;

    @Schema(description = "Tiempo de montaje en minutos. Solo para PUESTO_DESARMABLE", example = "45")
    @Min(value = 0, message = "El tiempo de montaje no puede ser negativo")
    private Integer tiempoMontaje;

}
