package com.unla.epicentrogourmet.services.implementation;

import java.time.LocalDate;
import java.util.List;
import java.util.Comparator;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.unla.epicentrogourmet.dtos.RegistroUnidadVentaDTO;
import com.unla.epicentrogourmet.dtos.UnidadVentaDTO;
import com.unla.epicentrogourmet.entities.Festival;
import com.unla.epicentrogourmet.entities.FoodTruck;
import com.unla.epicentrogourmet.entities.PuestoDesarmable;
import com.unla.epicentrogourmet.entities.UnidadVenta;
import com.unla.epicentrogourmet.entities.UserRol;
import com.unla.epicentrogourmet.entities.Usuario;
import com.unla.epicentrogourmet.entities.enums.Rol;
import com.unla.epicentrogourmet.entities.enums.TipoUnidad;
import com.unla.epicentrogourmet.repositories.IFestivalRepository;
import com.unla.epicentrogourmet.repositories.IUnidadVentaRepository;
import com.unla.epicentrogourmet.repositories.IUserRolRepository;
import com.unla.epicentrogourmet.repositories.IUsuarioRepository;
import com.unla.epicentrogourmet.services.IUnidadVentaService;
import com.unla.epicentrogourmet.dtos.PersonalDTO;
import com.unla.epicentrogourmet.entities.Cajero;
import com.unla.epicentrogourmet.entities.Cocinero;
import com.unla.epicentrogourmet.entities.Empleado;
import com.unla.epicentrogourmet.entities.enums.Turno;

@Service("unidadVentaService")
public class UnidadVentaService implements IUnidadVentaService {

    private final IUnidadVentaRepository unidadVentaRepository;

    private final IUsuarioRepository usuarioRepository;

    private final IUserRolRepository userRolRepository;

    private final IFestivalRepository festivalRepository;

    private final PasswordEncoder passwordEncoder;


    public UnidadVentaService(IUnidadVentaRepository unidadVentaRepository, IUsuarioRepository usuarioRepository,
                              IUserRolRepository userRolRepository, IFestivalRepository festivalRepository,
                              PasswordEncoder passwordEncoder) {
        this.unidadVentaRepository = unidadVentaRepository;
        this.usuarioRepository = usuarioRepository;
        this.userRolRepository = userRolRepository;
        this.festivalRepository = festivalRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public UnidadVentaDTO registrar(RegistroUnidadVentaDTO dto) {
        if (!dto.getContrasenia().equals(dto.getRepetirContrasenia())) {
            throw new IllegalArgumentException("Las contraseñas no coinciden");
        }
        if (usuarioRepository.existsByMail(dto.getMail())) {
            throw new IllegalArgumentException("El mail ya está registrado");
        }
        if (unidadVentaRepository.existsByCodigo(dto.getCodigo())) {
            throw new IllegalArgumentException("El código ya está en uso");
        }
        Festival festival = festivalRepository.findById(dto.getFestivalId())
                .filter(f -> !f.getFechaFin().isBefore(LocalDate.now()))
                .orElseThrow(() -> new IllegalArgumentException("El festival elegido no existe o ya terminó"));

        if (dto.getTipo() == TipoUnidad.FOOD_TRUCK
                && (dto.getPatente() == null || dto.getPatente().isBlank())) {
            throw new IllegalArgumentException("La patente es obligatoria para un food truck");
        }
        if (dto.getTipo() == TipoUnidad.PUESTO_DESARMABLE
                && (dto.getCantidadCarpas() == null || dto.getTiempoMontaje() == null)) {
            throw new IllegalArgumentException(
                    "La cantidad de carpas y el tiempo de montaje son obligatorios para un puesto desarmable");
        }

        Usuario usuario = new Usuario(dto.getMail(), passwordEncoder.encode(dto.getContrasenia()));
        usuarioRepository.save(usuario);

        UserRol userRol = new UserRol();
        userRol.setUsuario(usuario);
        userRol.setRol(Rol.RESPONSABLE);
        userRolRepository.save(userRol);

        UnidadVenta unidad;
        if (dto.getTipo() == TipoUnidad.FOOD_TRUCK) {
            FoodTruck foodTruck = new FoodTruck();
            foodTruck.setPatente(dto.getPatente());
            foodTruck.setRequiereElectricidad(dto.isRequiereElectricidad());
            unidad = foodTruck;
        } else {
            PuestoDesarmable puesto = new PuestoDesarmable();
            puesto.setCantidadCarpas(dto.getCantidadCarpas());
            puesto.setTiempoMontaje(dto.getTiempoMontaje());
            unidad = puesto;
        }
        unidad.setNombreComercial(dto.getNombreComercial());
        unidad.setSuperficie(dto.getSuperficie());
        unidad.setCodigo(dto.getCodigo());
        unidad.setFestival(festival);
        unidad.setResponsable(usuario);

        return toUnidadVentaDTO(unidadVentaRepository.save(unidad));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UnidadVentaDTO> traerPorFestival(Integer festivalId) {
        return unidadVentaRepository.findByFestivalId(festivalId).stream()
                .map(this::toUnidadVentaDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<UnidadVentaDTO> buscar(Integer festivalId, TipoUnidad tipo, Double superficieMinima, String nombre) {
        if (!festivalRepository.existsById(festivalId)) {
            throw new IllegalArgumentException("El festival no existe");
        }
        return unidadVentaRepository.findByFestivalId(festivalId).stream()
                .filter(unidad -> tipo == null || esDelTipo(unidad, tipo))
                .filter(unidad -> superficieMinima == null || unidad.getSuperficie() >= superficieMinima)
                .filter(unidad -> nombre == null || nombre.isBlank()
                        || unidad.getNombreComercial().toLowerCase().contains(nombre.trim().toLowerCase()))
                .map(this::toUnidadVentaDTO)
                .toList();
    }

    private boolean esDelTipo(UnidadVenta unidad, TipoUnidad tipo) {
        return switch (tipo) {
            case FOOD_TRUCK -> unidad instanceof FoodTruck;
            case PUESTO_DESARMABLE -> unidad instanceof PuestoDesarmable;
        };
    }

    @Override
    @Transactional(readOnly = true)
    public List<PersonalDTO> traerPersonal(Integer unidadVentaId) {
        UnidadVenta unidad = unidadVentaRepository.findById(unidadVentaId)
                .orElseThrow(() -> new IllegalArgumentException("La unidad de venta no existe"));
        return unidad.getPersonal().stream()
                .map(this::toPersonalDTO)
                .sorted(Comparator.comparing(PersonalDTO::getNombreCompleto))
                .toList();
    }

    private UnidadVentaDTO toUnidadVentaDTO(UnidadVenta u) {
        UnidadVentaDTO dto = new UnidadVentaDTO();
        dto.setId(u.getId());
        dto.setNombreComercial(u.getNombreComercial());
        dto.setTipo(u instanceof FoodTruck ? "Food truck" : "Puesto desarmable");
        dto.setCodigo(u.getCodigo());
        dto.setSuperficie(u.getSuperficie());
        dto.setResponsableMail(u.getResponsable().getMail());
        return dto;
    }

    private PersonalDTO toPersonalDTO(Empleado e) {
        PersonalDTO dto = new PersonalDTO();
        dto.setNombreCompleto(e.getApellido() + ", " + e.getNombre());
        dto.setDni(e.getDni());
        dto.setActivo(e.isActivo());
        if (e instanceof Cocinero c) {
            dto.setPuesto("Cocinero");
            dto.setDetalle(c.getEspecialidad());
        } else if (e instanceof Cajero c) {
            dto.setPuesto("Cajero");
            dto.setDetalle(c.getTurno() == null ? null : (c.getTurno() == Turno.MANIANA ? "Mañana" : "Noche"));
        }
        return dto;
    }
}