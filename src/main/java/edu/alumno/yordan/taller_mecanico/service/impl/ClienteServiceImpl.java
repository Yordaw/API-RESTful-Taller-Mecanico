package edu.alumno.yordan.taller_mecanico.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import edu.alumno.yordan.taller_mecanico.exception.EntityAlreadyExistsException;
import edu.alumno.yordan.taller_mecanico.exception.EntityIllegalArgumentException;
import edu.alumno.yordan.taller_mecanico.exception.EntityNotFoundException;
import edu.alumno.yordan.taller_mecanico.model.db.ClienteDb;
import edu.alumno.yordan.taller_mecanico.model.dto.ClienteEdit;
import edu.alumno.yordan.taller_mecanico.model.dto.ClienteList;
import edu.alumno.yordan.taller_mecanico.model.dto.ClienteResponse;
import edu.alumno.yordan.taller_mecanico.repository.ClienteRepository;
import edu.alumno.yordan.taller_mecanico.service.ClienteService;
import edu.alumno.yordan.taller_mecanico.service.mapper.ClienteMapper;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    @Override
    public ClienteResponse create(ClienteEdit clienteEdit) {
        if (clienteRepository.existsByDni(clienteEdit.getDni())) {
            throw new EntityAlreadyExistsException("CLIENT_ALREADY_EXISTS",
                    "Ya existe un cliente con DNI " + clienteEdit.getDni() + ".");
        }

        ClienteDb entity = ClienteMapper.INSTANCE.clienteEditToClienteDb(clienteEdit);
        ClienteDb savedEntity = clienteRepository.save(entity);
        return ClienteMapper.INSTANCE.clienteDbToClienteResponse(savedEntity);
    }

    @Override
    public ClienteResponse read(Long id) {
        ClienteDb entity = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("CLIENT_NOT_FOUND",
                        "El cliente con ID " + id + " no existe."));
        return ClienteMapper.INSTANCE.clienteDbToClienteResponse(entity);
    }

    @Override
    public ClienteResponse readByEmail(String email) {
        ClienteDb entity = clienteRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("CLIENT_NOT_FOUND",
                        "El cliente con email " + email + " no existe."));
        return ClienteMapper.INSTANCE.clienteDbToClienteResponse(entity);
    }

    @Override
    public ClienteResponse update(Long id, ClienteEdit clienteEdit) {
        ClienteDb existingEntity = clienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("CLIENT_NOT_FOUND_FOR_UPDATE",
                        "No se puede actualizar. El cliente con ID " + id + " no existe."));

        if (!existingEntity.getDni().equalsIgnoreCase(clienteEdit.getDni())) {
            throw new EntityIllegalArgumentException("CLIENT_DNI_MISMATCH",
                    "No se puede modificar el DNI del cliente.");
        }

        if (clienteRepository.existsByDniAndIdNot(clienteEdit.getDni(), id)) {
            throw new EntityAlreadyExistsException("CLIENT_ALREADY_EXISTS",
                    "Ya existe un cliente con DNI " + clienteEdit.getDni() + ".");
        }

        ClienteMapper.INSTANCE.updateClienteDbFromClienteEdit(clienteEdit, existingEntity);
        ClienteDb updatedEntity = clienteRepository.save(existingEntity);
        return ClienteMapper.INSTANCE.clienteDbToClienteResponse(updatedEntity);
    }

    @Override
    public void delete(Long id) {
        if (clienteRepository.existsById(id)) {
            clienteRepository.deleteById(id);
        } // si no existe, no hacemos nada porque el estado final "registro no existe" ya esta logrado
    }

    @Override
    public List<ClienteList> findAll() {
        List<ClienteDb> clientes = clienteRepository.findAll();
        return ClienteMapper.INSTANCE.clientesDbToClientesList(clientes);
    }
}
