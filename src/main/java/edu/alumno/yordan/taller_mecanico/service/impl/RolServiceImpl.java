package edu.alumno.yordan.taller_mecanico.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import edu.alumno.yordan.taller_mecanico.model.db.RolDb;
import edu.alumno.yordan.taller_mecanico.model.enums.RolNombre;
import edu.alumno.yordan.taller_mecanico.repository.RolRepository;
import edu.alumno.yordan.taller_mecanico.service.RolService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RolServiceImpl implements RolService {

    private final RolRepository rolRepository;

    @Override
    public Optional<RolDb> getByRolNombre(RolNombre nombre) {
        return rolRepository.findByNombre(nombre);
    }
}
