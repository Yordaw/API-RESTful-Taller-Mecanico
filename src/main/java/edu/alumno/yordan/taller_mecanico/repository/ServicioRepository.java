package edu.alumno.yordan.taller_mecanico.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import edu.alumno.yordan.taller_mecanico.model.db.ServicioDb;

@Repository
public interface ServicioRepository extends JpaRepository<ServicioDb, Long>, JpaSpecificationExecutor<ServicioDb> {
	List<ServicioDb> findByVehiculoClienteEmail(String email);
	Optional<ServicioDb> findByIdAndVehiculoClienteEmail(Long id, String email);

	@Query("SELECT s.mecanico.id, s.mecanico.nickname, COUNT(s) FROM ServicioDb s GROUP BY s.mecanico.id, s.mecanico.nickname ORDER BY COUNT(s) DESC")
	// Agrupa por mecanico y cuenta los servicios.
	List<Object[]> countServiciosByMecanico();

	@Query("SELECT s.estado, COUNT(s) FROM ServicioDb s GROUP BY s.estado ORDER BY s.estado")
	//Agrupa por estado y cuenta los servicios.
	List<Object[]> countServiciosByEstado();

	@Query("SELECT s.mecanico.id, s.mecanico.nickname, SUM(s.horasTrabajadas) FROM ServicioDb s GROUP BY s.mecanico.id, s.mecanico.nickname ORDER BY SUM(s.horasTrabajadas) DESC")
	// Agrupa por mecanico y suma las horas.
	List<Object[]> sumHorasByMecanico();

}
