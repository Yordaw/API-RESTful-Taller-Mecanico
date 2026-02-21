package edu.alumno.yordan.taller_mecanico.model.dto;

import edu.alumno.yordan.taller_mecanico.model.enums.EstadoServicio;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ServicioCountByEstadoResponse {
    @Schema(example = "COMPLETADO", description = "Estado del servicio")
    private EstadoServicio estado;

    @Schema(example = "4", description = "Numero de servicios en ese estado")
    private Long serviciosCount;
}
