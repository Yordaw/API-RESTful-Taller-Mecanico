package edu.alumno.yordan.taller_mecanico.model.dto;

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
public class ServicioCountByMecanicoResponse {
    @Schema(example = "1", description = "Id del mecanico")
    private Long mecanicoId;

    @Size(max = 255, message = "El nickname del mecanico debe tener un tamano maximo de 255 caracteres")
    @Schema(example = "mecanico1", description = "Nickname del mecanico")
    private String mecanicoNickname;

    @Schema(example = "5", description = "Numero de servicios del mecanico")
    private Long serviciosCount;
}
