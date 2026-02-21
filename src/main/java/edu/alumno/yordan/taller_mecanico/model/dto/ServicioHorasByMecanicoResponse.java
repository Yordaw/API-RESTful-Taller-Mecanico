package edu.alumno.yordan.taller_mecanico.model.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ServicioHorasByMecanicoResponse {
    @Schema(example = "1", description = "Id del mecanico")
    private Long mecanicoId;

    @Size(max = 255, message = "El nickname del mecanico debe tener un tamano maximo de 255 caracteres")
    @Schema(example = "mecanico1", description = "Nickname del mecanico")
    private String mecanicoNickname;

    @Schema(example = "12.5", description = "Total de horas trabajadas por el mecanico")
    private BigDecimal totalHoras;
}
