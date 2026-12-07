package com.unla.epicentrogourmet.services;


import com.unla.epicentrogourmet.dtos.CajaDTO;
import com.unla.epicentrogourmet.entities.Caja;
import com.unla.epicentrogourmet.entities.Cajero;
import com.unla.epicentrogourmet.entities.UnidadVenta;
import com.unla.epicentrogourmet.entities.enums.EstadoCaja;

import java.time.LocalDate;
import java.util.List;

public interface ICajaService {

	Caja traerCajaActual(Integer cajeroId);

	String cerrarCaja(Integer cajaId, Integer cajeroId, Integer unidadVentaId, LocalDate fecha );

	Caja traerOAbrirCajaDelDia (Cajero cajero, UnidadVenta unidadVenta);

	List<CajaDTO> traerHistorial(Integer cajeroId);

	Double calcularTotalPedidosCaja(Integer cajaId);

	List<CajaDTO> buscar(Integer unidadVentaId, EstadoCaja estado,
								  LocalDate fechaDesde, LocalDate fechaHasta);
}