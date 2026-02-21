package edu.alumno.yordan.taller_mecanico.service;

import edu.alumno.yordan.taller_mecanico.model.dto.PaginaDto;
import edu.alumno.yordan.taller_mecanico.model.dto.PeticionListadoFiltrado;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioCountByEstadoResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioCountByMecanicoResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioEdit;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioHorasByMecanicoResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioList;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioResponse;

import java.util.List;

public interface ServicioService {
    ServicioResponse create(ServicioEdit servicioEdit);
    ServicioResponse read(Long id);
    ServicioResponse readForCliente(Long id, String email);
    ServicioResponse update(Long id, ServicioEdit servicioEdit);
    void delete(Long id);
    PaginaDto<ServicioList> findAll(PeticionListadoFiltrado peticion);
    List<ServicioList> findAllByClienteEmail(String email);

    //Consulta agrupada para numero de servicios por mecanico.
    List<ServicioCountByMecanicoResponse> countServiciosByMecanico();

    // Consulta agrupada de numero de servicios por posible estado.
    List<ServicioCountByEstadoResponse> countServiciosByEstado();

    // Consulta agrupada del total de horas trabajadas por mecanico
    List<ServicioHorasByMecanicoResponse> sumHorasByMecanico();
}
