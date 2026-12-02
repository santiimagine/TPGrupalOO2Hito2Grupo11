package com.unla.epicentrogourmet.services;

import com.unla.epicentrogourmet.dtos.RegistroUnidadVentaDTO;
import com.unla.epicentrogourmet.dtos.UnidadVentaDTO;
import com.unla.epicentrogourmet.entities.UnidadVenta;
import com.unla.epicentrogourmet.dtos.PersonalDTO;
import com.unla.epicentrogourmet.entities.enums.TipoUnidad;

import java.util.List;

public interface IUnidadVentaService {
    UnidadVentaDTO registrar(RegistroUnidadVentaDTO dto);

    List<UnidadVentaDTO> traerPorFestival(Integer festivalId);

    List<UnidadVentaDTO> buscar(Integer festivalId, TipoUnidad tipo, Double superficieMinima, String nombre);

    List<PersonalDTO> traerPersonal(Integer unidadVentaId);


}
