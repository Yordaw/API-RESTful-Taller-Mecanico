package edu.alumno.yordan.taller_mecanico.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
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
public class ClienteList {
    @Schema(example = "1", description = "Identificador unico del cliente")
    private Long id;

    @Size(min = 2, max = 255, message = "El nombre debe tener entre 2 y 255 caracteres")
    @Schema(example = "Yordan", description = "Nombre del cliente")
    private String nombre;

    @Size(min = 2, max = 255, message = "Los apellidos deben tener entre 2 y 255 caracteres")
    @Schema(example = "Garcia Lopez", description = "Apellidos del cliente")
    private String apellidos;

    @Pattern(regexp = "[0-9]{8}[A-Za-z]{1}", message = "El DNI debe tener 8 numeros y una letra")
    @Schema(example = "12345678A", description = "DNI del cliente")
    private String dni;

    @Size(max = 20, message = "El telefono no puede tener mas de 20 caracteres")
    @Schema(example = "666777888", description = "Telefono del cliente")
    private String telefono;

    
}
