package edu.alumno.yordan.taller_mecanico.service;

import java.util.Optional;

import edu.alumno.yordan.taller_mecanico.model.db.RolDb;
import edu.alumno.yordan.taller_mecanico.model.enums.RolNombre;

public interface RolService {
    Optional<RolDb> getByRolNombre(RolNombre nombre);
}
