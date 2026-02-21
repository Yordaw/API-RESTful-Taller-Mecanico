package edu.alumno.yordan.taller_mecanico.security.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class LoginRequest {
    @NotBlank(message = "El nickname no puede estar vacio")
    private String nickname;

    @NotBlank(message = "La password no puede estar vacia")
    private String password;
}