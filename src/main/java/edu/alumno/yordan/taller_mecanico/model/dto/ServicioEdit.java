package edu.alumno.yordan.taller_mecanico.model.dto;

import java.math.BigDecimal;

import edu.alumno.yordan.taller_mecanico.model.enums.EstadoServicio;
import edu.alumno.yordan.taller_mecanico.model.enums.TipoServicio;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ServicioEdit {
    @NotNull(message = "El vehiculo no puede estar vacio")
    @Schema(example = "1", description = "ID del vehiculo asociado")
    private Long vehiculoId;

    @NotNull(message = "El mecanico no puede estar vacio")
    @Schema(example = "2", description = "ID del mecanico asignado")
    private Long mecanicoId;

    @NotNull(message = "El tipo de servicio no puede estar vacio")
    @Schema(example = "REPARACION", description = "Tipo de servicio")
    private TipoServicio tipoServicio;

    @NotBlank(message = "La descripcion no puede estar vacia")
    @Schema(example = "Cambio de pastillas de freno", description = "Descripcion del servicio")
    private String descripcion;

    @NotNull(message = "Las horas trabajadas no pueden estar vacias")
    @DecimalMin(value = "0.0", inclusive = true, message = "Las horas trabajadas deben ser mayores o iguales a 0")
    @Schema(example = "2.5", description = "Horas trabajadas")
    private BigDecimal horasTrabajadas;

    @DecimalMin(value = "0.01", inclusive = true, message = "La tarifa por hora debe ser mayor que 0")
    @Schema(example = "45.00", description = "Tarifa por hora (si no se envia, se calcula por tipo)")
    private BigDecimal tarifaHora;

    @NotNull(message = "El estado no puede estar vacio")
    @Schema(example = "EN_PROCESO", description = "Estado del servicio")
    private EstadoServicio estado;
    
}
