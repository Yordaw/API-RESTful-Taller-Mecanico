package edu.alumno.yordan.taller_mecanico.security.dto;

import java.time.LocalDateTime;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class UsuarioInfo {
    private Long id;
    private String nickname;
    private String email;
    private Boolean activo;
    private LocalDateTime fechaCreacion;
    private Set<RolInfo> roles;
}