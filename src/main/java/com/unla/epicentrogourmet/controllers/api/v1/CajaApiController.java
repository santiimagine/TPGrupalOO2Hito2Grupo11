package com.unla.epicentrogourmet.controllers.api.v1;

import com.unla.epicentrogourmet.services.ICajaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cajas")
@Tag(name = "Cajas", description = "Operaciones relacionadas con las cajas")
public class CajaApiController {

    private static final Integer CAJERO_ID = 10;
    private static final Integer CAJA_ID = 154;

    private final ICajaService cajaService;

    public CajaApiController(ICajaService cajaService) {
        this.cajaService = cajaService;
    }

    @PostMapping("/cerrar")
    public ResponseEntity<?> cerrarCaja(
            @RequestParam Integer cajaId,
            @RequestParam Integer cajeroId) {

        try {
            String resultado = cajaService.cerrarCaja(cajaId, cajeroId);
            return ResponseEntity.ok(resultado);

        } catch (IllegalStateException e) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(e.getMessage());

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }
}