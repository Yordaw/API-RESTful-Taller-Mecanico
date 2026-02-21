package edu.alumno.yordan.taller_mecanico.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

import edu.alumno.yordan.taller_mecanico.model.db.VehiculoDb;

@Repository
public interface VehiculoRepository extends JpaRepository<VehiculoDb, Long> {
	boolean existsByMatricula(String matricula);
	boolean existsByVin(String vin);
	List<VehiculoDb> findByClienteEmail(String email);
	Optional<VehiculoDb> findByIdAndClienteEmail(Long id, String email);
}
