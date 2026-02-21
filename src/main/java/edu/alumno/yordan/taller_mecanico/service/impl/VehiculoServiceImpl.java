package edu.alumno.yordan.taller_mecanico.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.alumno.yordan.taller_mecanico.exception.EntityAlreadyExistsException;
import edu.alumno.yordan.taller_mecanico.exception.EntityIllegalArgumentException;
import edu.alumno.yordan.taller_mecanico.exception.EntityNotFoundException;
import edu.alumno.yordan.taller_mecanico.model.db.ClienteDb;
import edu.alumno.yordan.taller_mecanico.model.db.VehiculoDb;
import edu.alumno.yordan.taller_mecanico.model.dto.VehiculoEdit;
import edu.alumno.yordan.taller_mecanico.model.dto.VehiculoList;
import edu.alumno.yordan.taller_mecanico.model.dto.VehiculoResponse;
import edu.alumno.yordan.taller_mecanico.repository.ClienteRepository;
import edu.alumno.yordan.taller_mecanico.repository.VehiculoRepository;
import edu.alumno.yordan.taller_mecanico.service.VehiculoService;
import edu.alumno.yordan.taller_mecanico.service.mapper.VehiculoMapper;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VehiculoServiceImpl implements VehiculoService {

    private final VehiculoRepository vehiculoRepository;
    private final ClienteRepository clienteRepository;

    @Override
    public VehiculoResponse create(VehiculoEdit vehiculoEdit) {
        if (vehiculoRepository.existsByMatricula(vehiculoEdit.getMatricula())) {
            throw new EntityAlreadyExistsException("VEHICLE_ALREADY_EXISTS",
                "Ya existe un vehiculo con matricula " + vehiculoEdit.getMatricula() + ".");
        }

        if (vehiculoRepository.existsByVin(vehiculoEdit.getVin())) {
            throw new EntityAlreadyExistsException("VEHICLE_ALREADY_EXISTS",
                "Ya existe un vehiculo con VIN " + vehiculoEdit.getVin() + ".");
        }

        // buscar el cliente y validar que existe
        ClienteDb cliente = clienteRepository.findById(vehiculoEdit.getClienteId())
                .orElseThrow(() -> new EntityNotFoundException("CLIENT_NOT_FOUND",
                        "El cliente con ID " + vehiculoEdit.getClienteId() + " no existe."));

        // convertir el DTO a entidad
        VehiculoDb entity = VehiculoMapper.INSTANCE.vehiculoEditToVehiculoDb(vehiculoEdit);
        // asignar el cliente manualmente
        entity.setCliente(cliente);

        //guardar y devolver
        VehiculoDb savedEntity = vehiculoRepository.save(entity);
        return VehiculoMapper.INSTANCE.vehiculoDbToVehiculoResponse(savedEntity);
    }

    @Override
    public VehiculoResponse read(Long id) {
        VehiculoDb entity = vehiculoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("VEHICLE_NOT_FOUND",
                        "El vehiculo con ID " + id + " no existe."));
        return VehiculoMapper.INSTANCE.vehiculoDbToVehiculoResponse(entity);
    }

    @Override
    public VehiculoResponse readForCliente(Long id, String email) {
        VehiculoDb entity = vehiculoRepository.findByIdAndClienteEmail(id, email)
                .orElseThrow(() -> new EntityNotFoundException("VEHICLE_NOT_FOUND",
                        "El vehiculo con ID " + id + " no existe."));
        return VehiculoMapper.INSTANCE.vehiculoDbToVehiculoResponse(entity);
    }

    @Override
    public VehiculoResponse update(Long id, VehiculoEdit vehiculoEdit) {
        VehiculoDb existingEntity = vehiculoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("VEHICLE_NOT_FOUND_FOR_UPDATE",
                        "No se puede actualizar. El vehiculo con ID " + id + " no existe."));

        if (!existingEntity.getMatricula().equalsIgnoreCase(vehiculoEdit.getMatricula())) {
            throw new EntityIllegalArgumentException("VEHICLE_MATRICULA_MISMATCH",
                "No se puede modificar la matricula del vehiculo.");
        }

        if (!existingEntity.getVin().equalsIgnoreCase(vehiculoEdit.getVin())) {
            throw new EntityIllegalArgumentException("VEHICLE_VIN_MISMATCH",
                "No se puede modificar el VIN del vehiculo.");
        }

        // buscar el cliente y validar que existe
        ClienteDb cliente = clienteRepository.findById(vehiculoEdit.getClienteId())
                .orElseThrow(() -> new EntityNotFoundException("CLIENT_NOT_FOUND",
                        "El cliente con ID " + vehiculoEdit.getClienteId() + " no existe."));

        // actualizar los campos del vehiculo
        VehiculoMapper.INSTANCE.updateVehiculoDbFromVehiculoEdit(vehiculoEdit, existingEntity);
        // asignar el cliente manualmente
        existingEntity.setCliente(cliente);

        VehiculoDb updatedEntity = vehiculoRepository.save(existingEntity);
        return VehiculoMapper.INSTANCE.vehiculoDbToVehiculoResponse(updatedEntity);
    }

    @Override
    public void delete(Long id) {
        if (vehiculoRepository.existsById(id)) {
            vehiculoRepository.deleteById(id);
        } // si no existe, no hacemos nada que es lo mismo que borrarlo
    }

    @Override
    public List<VehiculoList> findAll() {
        List<VehiculoDb> vehiculos = vehiculoRepository.findAll();
        return VehiculoMapper.INSTANCE.vehiculosDbToVehiculosList(vehiculos);
    }

    @Override
    public List<VehiculoList> findAllByClienteEmail(String email) {
        List<VehiculoDb> vehiculos = vehiculoRepository.findByClienteEmail(email);
        return VehiculoMapper.INSTANCE.vehiculosDbToVehiculosList(vehiculos);
    }
}
