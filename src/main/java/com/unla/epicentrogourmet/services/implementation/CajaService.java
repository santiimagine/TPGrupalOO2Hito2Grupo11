package com.unla.epicentrogourmet.services.implementation;

import com.unla.epicentrogourmet.dtos.CajaDTO;
import com.unla.epicentrogourmet.entities.Cajero;
import com.unla.epicentrogourmet.entities.UnidadVenta;
import com.unla.epicentrogourmet.repositories.IPedidoRepository;
import com.unla.epicentrogourmet.repositories.IUnidadVentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.unla.epicentrogourmet.entities.Caja;
import com.unla.epicentrogourmet.entities.enums.EstadoCaja;
import com.unla.epicentrogourmet.services.ICajaService;
import com.unla.epicentrogourmet.repositories.ICajaRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class CajaService implements ICajaService {

    private final ICajaRepository cajaRepository;
    private final IPedidoRepository pedidoRepository;
    private final IUnidadVentaRepository unidadVentaRepository;

    public CajaService(ICajaRepository cajaRepository,
                       IPedidoRepository pedidoRepository,
                       IUnidadVentaRepository unidadVentaRepository) {
        this.cajaRepository = cajaRepository;
        this.pedidoRepository = pedidoRepository;
        this.unidadVentaRepository = unidadVentaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Caja traerCajaActual(Integer cajeroId) {
        return cajaRepository.findFirstByCajeroIdAndEstadoOrderByFechaDescIdDesc(cajeroId, EstadoCaja.ABIERTA)
                .or(() -> cajaRepository.findFirstByCajeroIdOrderByFechaDescIdDesc(cajeroId))
                .orElse(null);
    }

    @Transactional
    @Override
    public String cerrarCaja(Integer cajaId, Integer cajeroId, Integer unidadVentaId, LocalDate fecha) {

        Caja caja = cajaRepository.findById(cajaId)
                .orElseThrow(() ->
                        new IllegalArgumentException("La caja no existe"));

        if (!caja.getCajero().getId().equals(cajeroId)) {
            throw new IllegalArgumentException("La caja no pertenece al cajero");
        }

        if (EstadoCaja.CERRADA.equals(caja.getEstado())) {
            throw new IllegalArgumentException("La caja ya se encuentra cerrada");
        }

        if (!caja.getUnidadVenta().getId().equals(unidadVentaId)) {
            throw new IllegalArgumentException("La unidad de venta no coincide");
        }

        if(!caja.getFecha().equals((fecha)))
        {
            throw new IllegalArgumentException("La fecha no coincide");
        }

        caja.setEstado(EstadoCaja.CERRADA);
        cajaRepository.save(caja);

        return "Caja cerrada correctamente";
    }

    @Override
    @Transactional
    public Caja traerOAbrirCajaDelDia(Cajero cajero, UnidadVenta unidadVenta) {

        return cajaRepository.findFirstByCajeroIdAndUnidadVentaIdAndFecha(cajero.getId(), unidadVenta.getId(), LocalDate.now())
                .orElseGet(() -> {

                    for (Caja cajaVieja : cajaRepository.findByCajeroIdAndEstadoAndFechaBefore(cajero.getId(), EstadoCaja.ABIERTA, LocalDate.now())){
                        cajaVieja.setEstado(EstadoCaja.CERRADA);
                    }

                    Caja caja = new Caja();
                    caja.setFecha(LocalDate.now());
                    caja.setCajero(cajero);
                    caja.setUnidadVenta(unidadVenta);
                    caja.setEstado(EstadoCaja.ABIERTA);
                    caja.setMontoTotal(0);
                    return cajaRepository.save(caja);
                });

    }

    @Override
    @Transactional(readOnly = true)
    public List<CajaDTO> traerHistorial(Integer cajeroId) {

        List<CajaDTO> resultado = new ArrayList<>();

        for (Caja caja : cajaRepository.findByCajeroIdOrderByFechaDescIdDesc(cajeroId)){
            CajaDTO dto = new CajaDTO();
            dto.setId(caja.getId());
            dto.setFecha(caja.getFecha());
            dto.setUnidadVenta(caja.getUnidadVenta().getNombreComercial() + " (" + caja.getUnidadVenta().getFestival().getNombre() + ")");
            dto.setMontoTotal(caja.getMontoTotal());
            dto.setEstado(caja.getEstado().name());
            resultado.add(dto);
        }

        return resultado;

    }

    @Transactional(readOnly = true)
    @Override
    public Double calcularTotalPedidosCaja(Integer cajaId) {

        Caja caja = cajaRepository.findById(cajaId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Caja inexistente"));

        Double total = pedidoRepository.calcularTotalDelDia(
                caja.getUnidadVenta().getId(),
                caja.getFecha()
        );

        System.out.println("CAJA ID = " + caja.getId());
        System.out.println("UNIDAD = " + caja.getUnidadVenta().getId());
        System.out.println("FECHA = " + caja.getFecha());
        System.out.println("TOTAL PEDIDOS = " + total);

        return total;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CajaDTO> buscar(Integer unidadVentaId, EstadoCaja estado,
                                LocalDate fechaDesde, LocalDate fechaHasta) {


        if (!unidadVentaRepository.existsById(unidadVentaId)) {
            throw new IllegalArgumentException("La unidad de venta no existe");
        }

        if (fechaDesde != null && fechaHasta != null && fechaDesde.isAfter(fechaHasta)) {
            throw new IllegalArgumentException("La fecha desde no puede ser posterior a la fecha hasta");
        }

        return cajaRepository.filtrar(unidadVentaId, estado, fechaDesde, fechaHasta)
                .stream()
                .map(this::aDTO)
                .toList();
    }

    private CajaDTO aDTO(Caja caja) {
        CajaDTO dto = new CajaDTO();
        dto.setId(caja.getId());
        dto.setFecha(caja.getFecha());
        dto.setUnidadVenta(caja.getUnidadVenta().getNombreComercial()
                + " (" + caja.getUnidadVenta().getFestival().getNombre() + ")");
        dto.setMontoTotal(caja.getMontoTotal());
        dto.setEstado(caja.getEstado().name());
        return dto;
    }



}