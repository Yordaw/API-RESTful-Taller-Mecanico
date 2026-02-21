package edu.alumno.yordan.taller_mecanico.helper;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import edu.alumno.yordan.taller_mecanico.exception.FiltroException;
import edu.alumno.yordan.taller_mecanico.model.dto.FiltroBusqueda;
import edu.alumno.yordan.taller_mecanico.model.enums.TipoOperacionBusqueda;

/**
 * Factory que parsea strings de filtro en formato "field:operator:value" en objetos FiltroBusqueda.
 *valida que el formato sea correcto y genera excepciones si hay algun error.
 */

@Component
public class FiltroBusquedaFactory {

    private static final CharSequence SEPARADOR = ":";

    public List<FiltroBusqueda> crearListaFiltrosBusqueda(String[] filtros) throws FiltroException {
        if (filtros == null || filtros.length == 0) {
            return Collections.emptyList();
        }
        try {
            return Arrays.stream(filtros)
                    .map(FiltroBusquedaFactory::createFiltro)
                    .collect(Collectors.toList());
        } catch (IllegalArgumentException e) {
            throw new FiltroException("BAD_FILTER", "Error: Filtro incorrecto", e.getMessage());
        }
    }

    private static FiltroBusqueda createFiltro(String filtro) {
        if (filtro == null || !filtro.contains(SEPARADOR)) {
            throw new IllegalArgumentException("El filtro proporcionado no tiene el formato esperado "
                    + "(ATRIBUTO" + SEPARADOR.toString() + "OPERACION" + SEPARADOR.toString() + "VALOR).");
        }

        String[] partes = filtro.split(SEPARADOR.toString(), 3);
        if (partes.length < 3) {
            throw new IllegalArgumentException("El filtro proporcionado no tiene el formato esperado "
                    + "(ATRIBUTO" + SEPARADOR.toString() + "OPERACION" + SEPARADOR.toString() + "VALOR).");
        }

        String atributo = partes[0].trim();
        String operacionTexto = partes[1].trim();
        String valor = Arrays.stream(partes, 2, partes.length)
                .reduce((a, b) -> a + SEPARADOR.toString() + b)
                .orElse("")
                .trim();

        TipoOperacionBusqueda operacion = TipoOperacionBusqueda.valueOf(operacionTexto.toUpperCase());
        return new FiltroBusqueda(atributo, operacion, valor);
    }
}
