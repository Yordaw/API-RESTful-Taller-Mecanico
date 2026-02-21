package edu.alumno.yordan.taller_mecanico.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import edu.alumno.yordan.taller_mecanico.exception.EntityNotFoundException;
import edu.alumno.yordan.taller_mecanico.model.db.UsuarioDb;
import edu.alumno.yordan.taller_mecanico.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CurrentUserHelper {

    private final UsuarioRepository usuarioRepository;

    public String getCurrentUserNickname() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new EntityNotFoundException("USER_NOT_AUTHENTICATED", "Usuario no autenticado.");
        }
        return authentication.getName();
    }

    public String getCurrentUserEmail() {
        String nickname = getCurrentUserNickname();
        UsuarioDb usuario = usuarioRepository.findByNickname(nickname)
                .orElseThrow(() -> new EntityNotFoundException("USER_NOT_FOUND",
                        "No se encontro el usuario autenticado con nickname " + nickname + "."));
        return usuario.getEmail();
    }

    public boolean hasRole(String role) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> role.equals(authority.getAuthority()));
    }
}
