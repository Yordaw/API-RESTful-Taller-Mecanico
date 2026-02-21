package edu.alumno.yordan.taller_mecanico.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.alumno.yordan.taller_mecanico.model.db.RolDb;
import edu.alumno.yordan.taller_mecanico.model.enums.RolNombre;

@Repository
public interface RolRepository extends JpaRepository<RolDb, Long> {
    Optional<RolDb> findByNombre(RolNombre nombre);
}
