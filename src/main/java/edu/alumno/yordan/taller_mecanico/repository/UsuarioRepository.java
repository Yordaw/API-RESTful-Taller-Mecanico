package edu.alumno.yordan.taller_mecanico.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.alumno.yordan.taller_mecanico.model.db.UsuarioDb;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioDb, Long> {
    Optional<UsuarioDb> findByNickname(String nickname);
    Optional<UsuarioDb> findByEmail(String email);
    boolean existsByNickname(String nickname);
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
}
