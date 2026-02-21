package edu.alumno.yordan.taller_mecanico.service.strategy.tarifa;

import java.math.BigDecimal;

import edu.alumno.yordan.taller_mecanico.model.dto.ServicioEdit;

public interface TarifaStrategy {
    BigDecimal calcularTarifaHora(ServicioEdit servicioEdit);
}
