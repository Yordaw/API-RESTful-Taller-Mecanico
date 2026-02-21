package edu.alumno.yordan.taller_mecanico.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;

import edu.alumno.yordan.taller_mecanico.exception.DataValidationException;
import edu.alumno.yordan.taller_mecanico.exception.EntityAlreadyExistsException;
import edu.alumno.yordan.taller_mecanico.exception.EntityNotFoundException;
import edu.alumno.yordan.taller_mecanico.model.db.RolDb;
import edu.alumno.yordan.taller_mecanico.model.db.UsuarioDb;
import edu.alumno.yordan.taller_mecanico.model.enums.RolNombre;
import edu.alumno.yordan.taller_mecanico.repository.UsuarioRepository;
import edu.alumno.yordan.taller_mecanico.security.dto.UsuarioInfo;
import edu.alumno.yordan.taller_mecanico.security.dto.UsuarioResponse;
import edu.alumno.yordan.taller_mecanico.security.dto.UsuarioUpdateRequest;
import edu.alumno.yordan.taller_mecanico.service.RolService;
import edu.alumno.yordan.taller_mecanico.service.UsuarioService;
import edu.alumno.yordan.taller_mecanico.service.mapper.UsuarioMapper;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;
    private final RolService rolService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Optional<UsuarioDb> getByNickname(String nickname) {
        return usuarioRepository.findByNickname(nickname);
    }

    @Override
    public Optional<UsuarioInfo> getInfoByNickname(String nickname) {
        return usuarioRepository.findByNickname(nickname)
                .map(usuarioMapper::usuarioDbToUsuarioInfo);
    }

    @Override
    public Optional<UsuarioDb> getById(Long id) {
        return usuarioRepository.findById(id);
    }

    @Override
    public UsuarioResponse update(Long id, UsuarioUpdateRequest request) {
        UsuarioDb usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("USER_NOT_FOUND",
                        "El usuario con ID " + id + " no existe."));

        if (usuarioRepository.existsByEmailAndIdNot(request.getEmail(), id)) {
            throw new EntityAlreadyExistsException("USER_EMAIL_ALREADY_EXISTS",
                    "Ya existe un usuario con email " + request.getEmail() + ".");
        }

        usuario.setEmail(request.getEmail());
        usuario.setActivo(request.getActivo());

        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        if (request.getRoles() != null) {
            Set<RolDb> rolesDb = new HashSet<>();
            for (String roleName : request.getRoles()) {
                RolNombre rolNombre;
                try {
                    rolNombre = RolNombre.valueOf(roleName);
                } catch (IllegalArgumentException ex) {
                    throw new DataValidationException("ROLE_INVALID",
                            "El rol " + roleName + " no es valido.");
                }
                RolDb rolDb = rolService.getByRolNombre(rolNombre)
                        .orElseThrow(() -> new DataValidationException("ROLE_NOT_FOUND",
                                "El rol " + roleName + " no existe."));
                rolesDb.add(rolDb);
            }
            usuario.setRoles(rolesDb);
        }

        UsuarioDb saved = usuarioRepository.save(usuario);
        return usuarioMapper.usuarioDbToUsuarioResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
        }
    }

    @Override
    public void save(UsuarioDb usuario) {
        usuarioRepository.save(usuario);
    }

    @Override
    public boolean existsByNickname(String nickname) {
        return usuarioRepository.existsByNickname(nickname);
    }

    @Override
    public boolean existsByEmail(String email) {
        return usuarioRepository.existsByEmail(email);
    }
}
