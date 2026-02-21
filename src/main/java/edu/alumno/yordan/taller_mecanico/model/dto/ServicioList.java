package edu.alumno.yordan.taller_mecanico.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import edu.alumno.yordan.taller_mecanico.model.enums.EstadoServicio;
import edu.alumno.yordan.taller_mecanico.model.enums.TipoServicio;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ServicioList {
    @Schema(example = "1", description = "Identificador unico del servicio")
    private Long id;

    @Schema(example = "1234ABC", description = "Matricula del vehiculo")
    private String vehiculoMatricula;

    @Schema(example = "pedro_mecanico", description = "Nickname del mecanico asignado")
    private String mecanicoNickname;

    @Schema(example = "REPARACION", description = "Tipo de servicio")
    private TipoServicio tipoServicio;

    @Schema(example = "2026-02-10T14:00:00", description = "Fecha del servicio")
    private LocalDateTime fecha;

    @Schema(example = "EN_PROCESO", description = "Estado del servicio")
    private EstadoServicio estado;

    @Schema(example = "112.50", description = "Total de mano de obra calculado")
    private BigDecimal totalManoObra;
}
