package edu.alumno.yordan.taller_mecanico.security.dto;

import java.time.LocalDateTime;
import java.util.Set;

import edu.alumno.yordan.taller_mecanico.model.enums.RolNombre;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class UsuarioResponse {
    @Schema(example = "1", description = "Identificador unico del usuario")
    private Long id;

    private String nickname;
    private String email;
    private Boolean activo;
    private LocalDateTime fechaCreacion;
    private Set<RolNombre> roles;
}