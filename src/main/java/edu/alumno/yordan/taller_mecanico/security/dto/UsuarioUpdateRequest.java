package edu.alumno.yordan.taller_mecanico.security.dto;

import java.util.Set;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class UsuarioUpdateRequest {
    @Email(message = "El email debe tener un formato valido")
    @NotBlank(message = "El email no puede estar vacio")
    private String email;

    @NotNull(message = "El estado activo no puede estar vacio")
    private Boolean activo;

    // Si este dato viene, se actualiza y se cifra, si no lo envias de nuevo se mantiene el anterior
    private String password;

    // Si viene, reemplaza los roles, si es nulo, se mantienen.
    private Set<String> roles;
}
