package edu.alumno.yordan.taller_mecanico.service.strategy.tarifa;

import edu.alumno.yordan.taller_mecanico.model.enums.TipoServicio;

public final class TarifaStrategyFactory {
    private TarifaStrategyFactory() {
    }

    public static TarifaStrategy getStrategy(TipoServicio tipoServicio) {
        if (tipoServicio == null) {
            throw new IllegalArgumentException("El tipo de servicio no puede ser nulo");
        }
        return switch (tipoServicio) {
            case REVISION -> new RevisionTarifaStrategy();
            case REPARACION -> new ReparacionTarifaStrategy();
            case ITV -> new ItvTarifaStrategy();
        };
    }
}
