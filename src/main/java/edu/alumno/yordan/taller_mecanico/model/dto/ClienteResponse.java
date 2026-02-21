package edu.alumno.yordan.taller_mecanico.model.dto;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ClienteResponse {
    @Schema(example = "1", description = "Identificador unico del cliente")
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacio")
    @Size(min = 2, max = 255, message = "El nombre debe tener entre 2 y 255 caracteres")
    @Schema(example = "Yordan", description = "Nombre del cliente entre 2 y 255 caracteres")
    private String nombre;

    @NotBlank(message = "Los apellidos no pueden estar vacios")
    @Size(min = 2, max = 255, message = "Los apellidos deben tener entre 2 y 255 caracteres")
    @Schema(example = "Garcia Lopez", description = "Apellidos del cliente entre 2 y 255 caracteres")
    private String apellidos;

    @NotBlank(message = "El DNI no puede estar vacio")
    @Pattern(regexp = "[0-9]{8}[A-Za-z]{1}", message = "El DNI debe tener 8 numeros y una letra")
    @Schema(example = "12345678A", description = "DNI formado por 8 numeros y una letra")
    private String dni;

    
    @Email(message = "El email debe tener un formato valido")
    @Schema(example = "yordan.garcia@example.com", description = "Email del cliente")
    private String email;

    @NotBlank(message = "El telefono no puede estar vacio")
    @Size(max = 20, message = "El telefono no puede tener mas de 20 caracteres")
    @Schema(example = "666777888", description = "Telefono del cliente")
    private String telefono;

    @Size(max = 500, message = "La direccion no puede tener mas de 500 caracteres")
    @Schema(example = "Calle Mayor 123, 28001 Madrid", description = "Direccion completa del cliente")
    private String direccion;

    @Schema(example = "2026-02-13T10:30:00", description = "Fecha y hora de registro del cliente en el sistema")
    private LocalDateTime fechaRegistro;


}
