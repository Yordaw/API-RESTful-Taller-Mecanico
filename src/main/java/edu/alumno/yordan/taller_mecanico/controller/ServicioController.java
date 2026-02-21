package edu.alumno.yordan.taller_mecanico.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import edu.alumno.yordan.taller_mecanico.exception.BindingResultErrorsResponse;
import edu.alumno.yordan.taller_mecanico.exception.CustomErrorResponse;
import edu.alumno.yordan.taller_mecanico.exception.FiltroException;
import edu.alumno.yordan.taller_mecanico.helper.BindingResultHelper;
import edu.alumno.yordan.taller_mecanico.helper.PeticionListadoFiltradoConverter;
import edu.alumno.yordan.taller_mecanico.model.IdEntityLong;
import edu.alumno.yordan.taller_mecanico.model.dto.ListadoRespuesta;
import edu.alumno.yordan.taller_mecanico.model.dto.PaginaDto;
import edu.alumno.yordan.taller_mecanico.model.dto.PeticionListadoFiltrado;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioCountByEstadoResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioCountByMecanicoResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioEdit;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioHorasByMecanicoResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioList;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.Mensaje;
import edu.alumno.yordan.taller_mecanico.security.CurrentUserHelper;
import edu.alumno.yordan.taller_mecanico.service.ServicioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/servicios")
public class ServicioController {

    private final ServicioService servicioService;
    private final PeticionListadoFiltradoConverter peticionListadoFiltradoConverter;
    private final CurrentUserHelper currentUserHelper;

    @Operation(summary = "Crea un nuevo registro de tipo servicio en el sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Created: 'Servicio' creado exitosamente",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = ServicioResponse.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Errores de validacion en los datos proporcionados (errorCodes='SERVICE_CREATE_VALIDATION','DATA_CONVERSION_ERROR','MECHANIC_ROLE_INVALID')",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = BindingResultErrorsResponse.class)) }),
        @ApiResponse(responseCode = "404", description = "Not Found: Vehiculo o mecanico no encontrado (errorCodes='VEHICLE_NOT_FOUND','MECHANIC_NOT_FOUND')",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "409", description = "Conflict: Error al intentar crear un 'Servicio' (errorCodes: 'FOREIGN_KEY_VIOLATION', 'UNIQUE_CONSTRAINT_VIOLATION', 'DATA_INTEGRITY_VIOLATION')",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_MECANICO')")
    public ResponseEntity<ServicioResponse> create(@Valid @RequestBody ServicioEdit servicioEdit, BindingResult bindingResult) {
        BindingResultHelper.validateBindingResult(bindingResult, "SERVICE_CREATE_VALIDATION");
        return ResponseEntity.status(HttpStatus.CREATED).body(servicioService.create(servicioEdit));
    }

    @Operation(summary = "Devuelve los datos de un servicio dado su ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Servicio encontrado con exito",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = ServicioResponse.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Error de validacion en el ID proporcionado (errorCode='ID_FORMAT_INVALID'))",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "404", description = "Not Found: No se encontro el servicio con el ID proporcionado (errorCode='SERVICE_NOT_FOUND')",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_MECANICO','ROLE_CLIENTE')")
    public ResponseEntity<ServicioResponse> read(@PathVariable String id) {
        Long servicioId = new IdEntityLong(id).getValue();
        if (currentUserHelper.hasRole("ROLE_CLIENTE")) {
            String email = currentUserHelper.getCurrentUserEmail();
            return ResponseEntity.ok(servicioService.readForCliente(servicioId, email));
        }
        return ResponseEntity.ok(servicioService.read(servicioId));
    }

    @Operation(summary = "Actualiza los datos de un servicio existente en el sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Servicio actualizado con exito",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = ServicioResponse.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Errores de validacion en los datos proporcionados (errorCodes='SERVICE_UPDATE_VALIDATION','DATA_CONVERSION_ERROR','MECHANIC_ROLE_INVALID')",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = BindingResultErrorsResponse.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Error de validacion en el ID proporcionado (errorCode='ID_FORMAT_INVALID'))",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "404", description = "Not Found: No se encontro el servicio, vehiculo o mecanico con el ID proporcionado (errorCodes='SERVICE_NOT_FOUND_FOR_UPDATE','VEHICLE_NOT_FOUND','MECHANIC_NOT_FOUND')",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "409", description = "Conflict: Error al intentar actualizar un 'Servicio' (errorCodes: 'FOREIGN_KEY_VIOLATION', 'UNIQUE_CONSTRAINT_VIOLATION', 'DATA_INTEGRITY_VIOLATION')",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_MECANICO')")
    public ResponseEntity<ServicioResponse> update(@PathVariable String id, @Valid @RequestBody ServicioEdit servicioEdit,
            BindingResult bindingResult) {
        BindingResultHelper.validateBindingResult(bindingResult, "SERVICE_UPDATE_VALIDATION");
        return ResponseEntity.ok(servicioService.update(new IdEntityLong(id).getValue(), servicioEdit));
    }

    @Operation(summary = "Elimina un registro de servicio del sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Servicio eliminado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = Mensaje.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Error de validacion en el ID proporcionado (errorCode='ID_FORMAT_INVALID')",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_MECANICO')")
    public ResponseEntity<Mensaje> delete(@PathVariable String id) {
        servicioService.delete(new IdEntityLong(id).getValue());
        return ResponseEntity.ok(new Mensaje("Borrado con exito"));
    }

    @Operation(summary = "Devuelve un listado paginado de servicios con filtros.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Lista de servicios obtenida con exito",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = ServicioList.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Error en filtros (errorCode='BAD_FILTER')",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: No autorizado para acceder a este recurso",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_MECANICO')")
    public ResponseEntity<ListadoRespuesta<ServicioList>> findAll(
            @RequestParam(required = false) String[] filter,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "fecha,desc") String[] sort) throws FiltroException {
        PeticionListadoFiltrado peticion = peticionListadoFiltradoConverter.convertFromParams(filter, page, size, sort);
        PaginaDto<ServicioList> paginaServicios = servicioService.findAll(peticion);
        ListadoRespuesta<ServicioList> response = new ListadoRespuesta<>(
                paginaServicios.getNumber(),
                paginaServicios.getSize(),
                paginaServicios.getTotalElements(),
                paginaServicios.getTotalPages(),
                paginaServicios.getContent());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Devuelve la lista de servicios del cliente autenticado.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Lista de servicios obtenida con exito",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = ServicioList.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @GetMapping("/mios")
    @PreAuthorize("hasAuthority('ROLE_CLIENTE')")
    public ResponseEntity<java.util.List<ServicioList>> findAllMine() {
        String email = currentUserHelper.getCurrentUserEmail();
        return ResponseEntity.ok(servicioService.findAllByClienteEmail(email));
    }

    @Operation(summary = "Devuelve el numero de servicios por mecanico. (Agrupada)")
    /**
     * Consulta agrupada: numero de servicios por mecanico.
     */
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Lista agrupada de servicios por mecanico",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(type = "array", implementation = ServicioCountByMecanicoResponse.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @GetMapping("/count-by-mecanico")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<java.util.List<ServicioCountByMecanicoResponse>> countByMecanico() {
        return ResponseEntity.ok(servicioService.countServiciosByMecanico());
    }

    @Operation(summary = "Devuelve el numero de servicios por estado. (Agrupada)")
    /**
     * Consulta agrupada: numero de servicios por estado.
     */
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Lista agrupada de servicios por estado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(type = "array", implementation = ServicioCountByEstadoResponse.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @GetMapping("/count-by-estado")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<java.util.List<ServicioCountByEstadoResponse>> countByEstado() {
        return ResponseEntity.ok(servicioService.countServiciosByEstado());
    }

    @Operation(summary = "Devuelve el total de horas trabajadas por mecanico. (Agrupada)")
    /**
     * Consulta agrupada: total de horas trabajadas por mecanico.
     */
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Lista agrupada de horas trabajadas por mecanico",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(type = "array", implementation = ServicioHorasByMecanicoResponse.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @GetMapping("/horas-by-mecanico")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<java.util.List<ServicioHorasByMecanicoResponse>> horasByMecanico() {
        return ResponseEntity.ok(servicioService.sumHorasByMecanico());
    }
}
