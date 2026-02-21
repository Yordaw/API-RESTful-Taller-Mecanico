package edu.alumno.yordan.taller_mecanico.service.specification.operacion;

import edu.alumno.yordan.taller_mecanico.model.dto.FiltroBusqueda;
import edu.alumno.yordan.taller_mecanico.model.enums.TipoOperacionBusqueda;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public interface OperacionBusquedaStrategy {
    Predicate crearPredicado(Root<?> root, CriteriaBuilder criteriaBuilder, FiltroBusqueda filtro);

    boolean soportaOperacion(TipoOperacionBusqueda operacion);
}
