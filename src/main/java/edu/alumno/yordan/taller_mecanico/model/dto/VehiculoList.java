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
public class VehiculoList {
    
    @Schema(example = "1", description = "Identificador unico del vehiculo")
    private Long id;

    @Pattern(regexp = "^([A-Z]{1,2}\\s?\\d{4}\\s?[A-Z]{2}|\\d{4}\\s?[A-Z]{3})$", 
             message = "La matricula debe tener formato valido")
    @Schema(example = "1234ABC", description = "Matricula del vehiculo")
    private String matricula;

    @Size(min = 2, max = 100, message = "La marca debe tener entre 2 y 100 caracteres")
    @Schema(example = "Toyota", description = "Marca del vehiculo")
    private String marca;

    @Size(min = 1, max = 100, message = "El modelo debe tener entre 1 y 100 caracteres")
    @Schema(example = "Corolla", description = "Modelo del vehiculo")
    private String modelo;

    @Schema(example = "2020", description = "Anio del vehiculo")
    private Integer anio;

    @Schema(example = "Yordan Garcia Lopez", description = "Nombre del cliente propietario")
    private String clienteNombre;
}
