package edu.alumno.yordan.taller_mecanico.service;

import java.util.Optional;

import edu.alumno.yordan.taller_mecanico.model.db.UsuarioDb;
import edu.alumno.yordan.taller_mecanico.security.dto.UsuarioInfo;
import edu.alumno.yordan.taller_mecanico.security.dto.UsuarioResponse;
import edu.alumno.yordan.taller_mecanico.security.dto.UsuarioUpdateRequest;

public interface UsuarioService {
    Optional<UsuarioDb> getByNickname(String nickname);
    Optional<UsuarioInfo> getInfoByNickname(String nickname);
    Optional<UsuarioDb> getById(Long id);
    UsuarioResponse update(Long id, UsuarioUpdateRequest request);
    void delete(Long id);
    void save(UsuarioDb usuario);
    boolean existsByNickname(String nickname);
    boolean existsByEmail(String email);
}
