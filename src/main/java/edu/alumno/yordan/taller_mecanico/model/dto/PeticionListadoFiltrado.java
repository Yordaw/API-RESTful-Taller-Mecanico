package edu.alumno.yordan.taller_mecanico.model.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class PeticionListadoFiltrado {
    private List<FiltroBusqueda> listaFiltros;
    private Integer page;
    private Integer size;
    private List<String> sort;

    public PeticionListadoFiltrado(List<FiltroBusqueda> listaFiltros, Integer page, Integer size, String[] sort) {
        this.listaFiltros = listaFiltros;
        this.page = page;
        this.size = size;
        if (sort != null && sort.length == 2 && ("asc".equalsIgnoreCase(sort[1]) || "desc".equalsIgnoreCase(sort[1]))) {
            this.sort = List.of(sort[0] + "," + sort[1]);
        } else {
            this.sort = List.of(sort);
        }
    }
}
