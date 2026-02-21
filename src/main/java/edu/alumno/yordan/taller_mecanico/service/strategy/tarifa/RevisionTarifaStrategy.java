package edu.alumno.yordan.taller_mecanico.service.strategy.tarifa;

import java.math.BigDecimal;

import edu.alumno.yordan.taller_mecanico.model.dto.ServicioEdit;

public class RevisionTarifaStrategy implements TarifaStrategy {
    private static final BigDecimal TARIFA = new BigDecimal("45.00");

    @Override
    public BigDecimal calcularTarifaHora(ServicioEdit servicioEdit) {
        return TARIFA;
    }
}
