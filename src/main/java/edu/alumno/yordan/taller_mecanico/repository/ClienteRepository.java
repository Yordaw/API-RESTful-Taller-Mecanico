package edu.alumno.yordan.taller_mecanico.repository;

import edu.alumno.yordan.taller_mecanico.model.db.ClienteDb;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<ClienteDb, Long>, JpaSpecificationExecutor<ClienteDb> {
    boolean existsByDni(String dni);
    boolean existsByDniAndIdNot(String dni, Long id);
    Optional<ClienteDb> findByEmail(String email);
}
