package com.unla.epicentrogourmet.repositories;

import com.unla.epicentrogourmet.entities.Caja;
import com.unla.epicentrogourmet.entities.enums.EstadoCaja;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository("cajaRepository")
public interface ICajaRepository extends JpaRepository<Caja, Integer> {

    Optional<Caja> findFirstByCajeroIdAndEstadoOrderByFechaDescIdDesc(Integer cajeroId, EstadoCaja estado);

    Optional<Caja> findFirstByCajeroIdOrderByFechaDescIdDesc(Integer cajeroId);

    Optional<Caja> findFirstByCajeroIdAndUnidadVentaIdAndFecha(Integer cajeroId, Integer unidadVentaId, LocalDate fecha);

    List<Caja> findByCajeroIdAndEstadoAndFechaBefore(Integer cajeroId, EstadoCaja estado, LocalDate fecha);

    List<Caja> findByCajeroIdOrderByFechaDescIdDesc(Integer cajeroId);

    @Query("""
        SELECT c FROM Caja c
        WHERE (:unidadVentaId IS NULL OR c.unidadVenta.id = :unidadVentaId)
          AND (:estado IS NULL OR c.estado = :estado)
          AND (:fechaDesde IS NULL OR c.fecha >= :fechaDesde)
          AND (:fechaHasta IS NULL OR c.fecha <= :fechaHasta)
        ORDER BY c.fecha DESC
        """)
    List<Caja> filtrar(@Param("unidadVentaId") Integer unidadVentaId,
                       @Param("estado") EstadoCaja estado,
                       @Param("fechaDesde") LocalDate fechaDesde,
                       @Param("fechaHasta") LocalDate fechaHasta);

}