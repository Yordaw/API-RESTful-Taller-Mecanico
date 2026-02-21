package edu.alumno.yordan.taller_mecanico.security;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import edu.alumno.yordan.taller_mecanico.model.db.UsuarioDb;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class UsuarioPrincipal implements UserDetails {
    private static final long serialVersionUID = 1L;

    private String nickname;
    private String password;
    private Collection<? extends GrantedAuthority> authorities;

    public static UsuarioPrincipal build(UsuarioDb usuarioDb) {
        List<GrantedAuthority> authorities = usuarioDb.getRoles().stream()
                .map(r -> new SimpleGrantedAuthority(r.getNombre().name()))
                .collect(Collectors.toList());
        return new UsuarioPrincipal(usuarioDb.getNickname(), usuarioDb.getPassword(), authorities);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return nickname;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
