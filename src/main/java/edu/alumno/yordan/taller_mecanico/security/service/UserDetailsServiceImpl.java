package edu.alumno.yordan.taller_mecanico.security.service;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import edu.alumno.yordan.taller_mecanico.model.db.UsuarioDb;
import edu.alumno.yordan.taller_mecanico.security.UsuarioPrincipal;
import edu.alumno.yordan.taller_mecanico.service.UsuarioService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UsuarioService usuarioService;

    @Override
    public UserDetails loadUserByUsername(String nickname) throws UsernameNotFoundException {
        // Metodo requerido por UserDetailsService: busca por nickname y devuelve el principal.
        
        Optional<UsuarioDb> usuarioOpt = usuarioService.getByNickname(nickname);
        UsuarioDb usuario = usuarioOpt.orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + nickname));
        return UsuarioPrincipal.build(usuario);
    }
}
