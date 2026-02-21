package edu.alumno.yordan.taller_mecanico.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import edu.alumno.yordan.taller_mecanico.exception.DataValidationException;
import edu.alumno.yordan.taller_mecanico.exception.EntityIllegalArgumentException;
import edu.alumno.yordan.taller_mecanico.exception.EntityNotFoundException;
import edu.alumno.yordan.taller_mecanico.helper.PaginationHelper;
import edu.alumno.yordan.taller_mecanico.model.db.ServicioDb;
import edu.alumno.yordan.taller_mecanico.model.db.UsuarioDb;
import edu.alumno.yordan.taller_mecanico.model.db.VehiculoDb;
import edu.alumno.yordan.taller_mecanico.model.dto.PaginaDto;
import edu.alumno.yordan.taller_mecanico.model.dto.PeticionListadoFiltrado;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioCountByEstadoResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioCountByMecanicoResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioEdit;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioHorasByMecanicoResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioList;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioResponse;
import edu.alumno.yordan.taller_mecanico.model.enums.RolNombre;
import edu.alumno.yordan.taller_mecanico.repository.ServicioRepository;
import edu.alumno.yordan.taller_mecanico.repository.UsuarioRepository;
import edu.alumno.yordan.taller_mecanico.repository.VehiculoRepository;
import edu.alumno.yordan.taller_mecanico.service.ServicioService;
import edu.alumno.yordan.taller_mecanico.service.mapper.ServicioMapper;
import edu.alumno.yordan.taller_mecanico.service.specification.FiltroBusquedaSpecification;
import edu.alumno.yordan.taller_mecanico.service.strategy.tarifa.TarifaStrategyFactory;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ServicioServiceImpl implements ServicioService {

    private final ServicioRepository servicioRepository;
    private final VehiculoRepository vehiculoRepository;
    private final UsuarioRepository usuarioRepository;

    @Override
    public ServicioResponse create(ServicioEdit servicioEdit) {
        applyTarifaIfMissing(servicioEdit);
        VehiculoDb vehiculo = vehiculoRepository.findById(servicioEdit.getVehiculoId())
                .orElseThrow(() -> new EntityNotFoundException("VEHICLE_NOT_FOUND",
                        "El vehiculo con ID " + servicioEdit.getVehiculoId() + " no existe."));

        UsuarioDb mecanico = getMecanico(servicioEdit.getMecanicoId());

        ServicioDb entity = ServicioMapper.INSTANCE.servicioEditToServicioDb(servicioEdit);
        entity.setVehiculo(vehiculo);
        entity.setMecanico(mecanico);

        ServicioDb savedEntity = servicioRepository.save(entity);
        return ServicioMapper.INSTANCE.servicioDbToServicioResponse(savedEntity);
    }

    @Override
    public ServicioResponse read(Long id) {
        ServicioDb entity = servicioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("SERVICE_NOT_FOUND",
                        "El servicio con ID " + id + " no existe."));
        return ServicioMapper.INSTANCE.servicioDbToServicioResponse(entity);
    }

    @Override
    public ServicioResponse readForCliente(Long id, String email) {
        ServicioDb entity = servicioRepository.findByIdAndVehiculoClienteEmail(id, email)
                .orElseThrow(() -> new EntityNotFoundException("SERVICE_NOT_FOUND",
                        "El servicio con ID " + id + " no existe."));
        return ServicioMapper.INSTANCE.servicioDbToServicioResponse(entity);
    }

    @Override
    public ServicioResponse update(Long id, ServicioEdit servicioEdit) {
        ServicioDb existingEntity = servicioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("SERVICE_NOT_FOUND_FOR_UPDATE",
                        "No se puede actualizar. El servicio con ID " + id + " no existe."));

        applyTarifaIfMissing(servicioEdit);

        if (!existingEntity.getVehiculo().getId().equals(servicioEdit.getVehiculoId())) {
            throw new EntityIllegalArgumentException("SERVICE_VEHICLE_MISMATCH",
                "No se puede cambiar el vehiculo asociado al servicio.");
        }

        if (!existingEntity.getMecanico().getId().equals(servicioEdit.getMecanicoId())) {
            throw new EntityIllegalArgumentException("SERVICE_MECHANIC_MISMATCH",
                "No se puede cambiar el mecanico asignado al servicio.");
        }

        VehiculoDb vehiculo = vehiculoRepository.findById(servicioEdit.getVehiculoId())
                .orElseThrow(() -> new EntityNotFoundException("VEHICLE_NOT_FOUND",
                        "El vehiculo con ID " + servicioEdit.getVehiculoId() + " no existe."));

        UsuarioDb mecanico = getMecanico(servicioEdit.getMecanicoId());

        ServicioMapper.INSTANCE.updateServicioDbFromServicioEdit(servicioEdit, existingEntity);
        existingEntity.setVehiculo(vehiculo);
        existingEntity.setMecanico(mecanico);

        ServicioDb updatedEntity = servicioRepository.save(existingEntity);
        return ServicioMapper.INSTANCE.servicioDbToServicioResponse(updatedEntity);
    }

    @Override
    public void delete(Long id) {
        if (servicioRepository.existsById(id)) {
            servicioRepository.deleteById(id);
        }
    }

    @Override
    public PaginaDto<ServicioList> findAll(PeticionListadoFiltrado peticion) {
        String[] sort = peticion.getSort().toArray(new String[0]);
        Pageable pageable = PaginationHelper.createPageable(peticion.getPage(), peticion.getSize(), sort);
        Specification<ServicioDb> spec = new FiltroBusquedaSpecification<ServicioDb>(peticion.getListaFiltros())
                .build(peticion.getListaFiltros());
        Page<ServicioDb> page = servicioRepository.findAll(spec, pageable);
        List<ServicioList> content = ServicioMapper.INSTANCE.serviciosDbToServiciosList(page.getContent());
        return new PaginaDto<>(page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages(), content,
                page.getSort());
    }

    @Override
    public List<ServicioList> findAllByClienteEmail(String email) {
        List<ServicioDb> servicios = servicioRepository.findByVehiculoClienteEmail(email);
        return ServicioMapper.INSTANCE.serviciosDbToServiciosList(servicios);
    }

    @Override
    public List<ServicioCountByMecanicoResponse> countServiciosByMecanico() {
        // Consulta agrupada en BD y mapeo a DTO.
        List<Object[]> results = servicioRepository.countServiciosByMecanico();
        return ServicioMapper.toServicioCountByMecanico(results);
    }

    @Override
    public List<ServicioCountByEstadoResponse> countServiciosByEstado() {
        // Consulta agrupada en BD y mapeo a DTO.
        List<Object[]> results = servicioRepository.countServiciosByEstado();
        return ServicioMapper.toServicioCountByEstado(results);
    }

    @Override
    public List<ServicioHorasByMecanicoResponse> sumHorasByMecanico() {
        // Consulta agrupada en BD y mapeo a DTO.
        List<Object[]> results = servicioRepository.sumHorasByMecanico();
        return ServicioMapper.toServicioHorasByMecanico(results);
    }

    private UsuarioDb getMecanico(Long mecanicoId) {
        UsuarioDb mecanico = usuarioRepository.findById(mecanicoId)
                .orElseThrow(() -> new EntityNotFoundException("MECHANIC_NOT_FOUND",
                        "El mecanico con ID " + mecanicoId + " no existe."));

        boolean hasRole = mecanico.getRoles().stream()
                .anyMatch(rol -> rol.getNombre() == RolNombre.ROLE_MECANICO || rol.getNombre() == RolNombre.ROLE_ADMIN);
        if (!hasRole) {
            throw new DataValidationException("MECHANIC_ROLE_INVALID",
                    "El usuario con ID " + mecanicoId + " no tiene rol de mecanico.");
        }
        return mecanico;
    }

    private void applyTarifaIfMissing(ServicioEdit servicioEdit) {
        if (servicioEdit.getTarifaHora() == null) {
            servicioEdit.setTarifaHora(
                    TarifaStrategyFactory.getStrategy(servicioEdit.getTipoServicio())
                            .calcularTarifaHora(servicioEdit));
        }
    }
}
