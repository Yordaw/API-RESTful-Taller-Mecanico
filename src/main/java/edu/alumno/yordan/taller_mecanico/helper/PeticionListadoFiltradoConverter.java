package edu.alumno.yordan.taller_mecanico.helper;

import java.util.List;

import org.springframework.stereotype.Component;

import edu.alumno.yordan.taller_mecanico.exception.FiltroException;
import edu.alumno.yordan.taller_mecanico.model.dto.FiltroBusqueda;
import edu.alumno.yordan.taller_mecanico.model.dto.PeticionListadoFiltrado;

/**
 * Convierte parametros "filter[], page, size, sort[]" en DTO PeticionListadoFiltrado
 * Gasta FiltroBusquedaFactory para parsear esos filtros.
 */


@Component
public class PeticionListadoFiltradoConverter {
    private final FiltroBusquedaFactory filtroBusquedaFactory;

    public PeticionListadoFiltradoConverter(FiltroBusquedaFactory filtroBusquedaFactory) {
        this.filtroBusquedaFactory = filtroBusquedaFactory;
    }

    
    public PeticionListadoFiltrado convertFromParams(String[] filter, int page, int size, String[] sort)
            throws FiltroException {
        List<FiltroBusqueda> filtros = filtroBusquedaFactory.crearListaFiltrosBusqueda(filter);
        return new PeticionListadoFiltrado(filtros, page, size, sort);
    }
}
