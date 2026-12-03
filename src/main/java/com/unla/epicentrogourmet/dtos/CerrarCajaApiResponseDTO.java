package com.unla.epicentrogourmet.dtos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor
public class CerrarCajaApiResponseDTO {

    private boolean success;
    private String mensaje;
    private Integer cajeroId;
    private Integer cajaId;
    private String resultado;
}