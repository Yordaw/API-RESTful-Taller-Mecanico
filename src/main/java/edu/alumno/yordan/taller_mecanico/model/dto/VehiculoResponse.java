package edu.alumno.yordan.taller_mecanico.model.dto;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class VehiculoResponse {
    @Schema(example = "1", description = "Identificador unico del vehiculo")
    private Long id;

    @NotNull(message = "El cliente no puede estar vacio")
    @Schema(example = "1", description = "ID del cliente propietario del vehiculo")
    private Long clienteId;

    @Schema(example = "Yordan Garcia Lopez", description = "Nombre completo del cliente propietario")
    private String clienteNombre;

    @NotBlank(message = "La matricula no puede estar vacia")
    @Pattern(regexp = "^([A-Z]{1,2}\\s?\\d{4}\\s?[A-Z]{2}|\\d{4}\\s?[A-Z]{3})$", 
             message = "La matricula debe tener formato valido (pre-2000: M 1234 AB, post-2000: 1234ABC)")
    @Schema(example = "1234ABC", description = "Matricula del vehiculo")
    private String matricula;

    @NotBlank(message = "El VIN no puede estar vacio")
    @Pattern(regexp = "^[A-HJ-NPR-Z0-9]{17}$", 
             message = "El VIN debe tener exactamente 17 caracteres sin I, O o Q")
    @Schema(example = "1HGBH41JXMN109186", description = "VIN de 17 caracteres")
    private String vin;

    @NotBlank(message = "La marca no puede estar vacia")
    @Size(min = 2, max = 100, message = "La marca debe tener entre 2 y 100 caracteres")
    @Schema(example = "Toyota", description = "Marca del vehiculo")
    private String marca;

    @NotBlank(message = "El modelo no puede estar vacio")
    @Size(min = 1, max = 100, message = "El modelo debe tener entre 1 y 100 caracteres")
    @Schema(example = "Corolla", description = "Modelo del vehiculo")
    private String modelo;

    @NotNull(message = "El anio no puede estar vacio")
    @Min(value = 1900, message = "El anio debe ser mayor o igual a 1900")
    @Schema(example = "2020", description = "Anio de fabricacion del vehiculo")
    private Integer anio;

    @NotNull(message = "El kilometraje no puede estar vacio")
    @Min(value = 0, message = "El kilometraje debe ser mayor o igual a 0")
    @Schema(example = "50000", description = "Kilometraje actual del vehiculo")
    private Integer kilometraje;

    @Schema(example = "2026-01-15", description = "Fecha de alta del vehiculo en el sistema")
    private LocalDate fechaAlta;
    
}
