package edu.alumno.yordan.taller_mecanico.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.alumno.yordan.taller_mecanico.exception.BindingResultErrorsResponse;
import edu.alumno.yordan.taller_mecanico.exception.BindingResultException;
import edu.alumno.yordan.taller_mecanico.exception.CustomErrorResponse;
import edu.alumno.yordan.taller_mecanico.exception.DataValidationException;
import edu.alumno.yordan.taller_mecanico.exception.EntityNotFoundException;
import edu.alumno.yordan.taller_mecanico.helper.BindingResultHelper;
import edu.alumno.yordan.taller_mecanico.model.IdEntityLong;
import edu.alumno.yordan.taller_mecanico.model.dto.VehiculoEdit;
import edu.alumno.yordan.taller_mecanico.model.dto.VehiculoList;
import edu.alumno.yordan.taller_mecanico.model.dto.VehiculoResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.Mensaje;
import edu.alumno.yordan.taller_mecanico.security.CurrentUserHelper;
import edu.alumno.yordan.taller_mecanico.service.VehiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/vehiculos")
public class VehiculoController {

    private final VehiculoService vehiculoService;
    private final CurrentUserHelper currentUserHelper;

    /**
     * Crea un nuevo vehiculo en el sistema.
     *
     * @param vehiculoEdit Objeto que contiene los datos del vehiculo a crear. Debe cumplir con las validaciones definidas.
     * @param bindingResult Resultado de las validaciones de los datos proporcionados.
     * @return Un objeto VehiculoResponse con los datos creados, junto con un codigo de estado HTTP 201 (CREATED).
     * @throws BindingResultException Si hay errores de validacion en el objeto vehiculoEdit.
     * @throws HttpMessageNotReadableException Si no coincide el tipo de dato de algun atributo y no se puede parsear.
     */
    @Operation(summary = "Crea un nuevo registro de tipo vehiculo en el sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Created: 'Vehiculo' creado exitosamente", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = VehiculoResponse.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Errores de validacion en los datos proporcionados (errorCode='VEHICLE_CREATE_VALIDATION','DATA_CONVERSION_ERROR')", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = BindingResultErrorsResponse.class)) }),
        @ApiResponse(responseCode = "404", description = "Not Found: Cliente no encontrado (errorCode='CLIENT_NOT_FOUND')", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "409", description = "Conflict: Error al intentar crear un 'Vehiculo' (errorCodes: 'FOREIGN_KEY_VIOLATION', 'UNIQUE_CONSTRAINT_VIOLATION', 'DATA_INTEGRITY_VIOLATION')", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<VehiculoResponse> create(@Valid @RequestBody VehiculoEdit vehiculoEdit, BindingResult bindingResult) {
        // comprueba errores de validacion y si los hay lanza una BindingResultException con el errorCode
        BindingResultHelper.validateBindingResult(bindingResult, "VEHICLE_CREATE_VALIDATION");
        // no hay error de validacion y procedemos a crear el nuevo registro
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculoService.create(vehiculoEdit));
    }

    /**
     * Obtiene los datos de un vehiculo a partir de su id.
     *
     * @param id Id del vehiculo a buscar.
     * @return Un objeto VehiculoResponse con los datos del vehiculo, junto con un codigo de estado HTTP 200 (OK).
     * @throws DataValidationException Si el formato del id es incorrecto.
     * @throws EntityNotFoundException Si no se encuentra un vehiculo con el id especificado.
     */
    @Operation(summary = "Devuelve los datos de un vehiculo dado su ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Vehiculo encontrado con exito", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = VehiculoResponse.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Error de validacion en el ID proporcionado (errorCode='ID_FORMAT_INVALID'))", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "404", description = "Not Found: No se encontro el vehiculo con el ID proporcionado (errorCode='VEHICLE_NOT_FOUND')",  
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = CustomErrorResponse.class))}),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_CLIENTE','ROLE_MECANICO')")
    public ResponseEntity<VehiculoResponse> read(@PathVariable String id) {
        Long vehiculoId = new IdEntityLong(id).getValue();
        if (currentUserHelper.hasRole("ROLE_CLIENTE")) {
            String email = currentUserHelper.getCurrentUserEmail();
            return ResponseEntity.ok(vehiculoService.readForCliente(vehiculoId, email));
        }
        return ResponseEntity.ok(vehiculoService.read(vehiculoId));
    }

    /**
     * Actualiza los datos de un vehiculo existente.
     *
     * @param id Id del vehiculo a actualizar.
     * @param vehiculoEdit Objeto que contiene los datos actualizados del vehiculo.
     * @param bindingResult Resultado de las validaciones de los datos proporcionados.
     * @return Un objeto VehiculoResponse con los datos actualizados, junto con un codigo de estado HTTP 200 (OK).
     * @throws BindingResultException Si hay errores de validacion en el objeto vehiculoEdit.
     * @throws DataValidationException Si el formato del id es incorrecto.
     * @throws EntityNotFoundException Si no se encuentra un vehiculo con el id especificado.
     * @throws HttpMessageNotReadableException Si no coincide el tipo de dato de algun atributo y no se puede parsear.
     */
    @Operation(summary = "Actualiza los datos de un vehiculo existente en el sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Vehiculo actualizado con exito", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = VehiculoResponse.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Errores de validacion en los datos proporcionados (errorCodes='VEHICLE_UPDATE_VALIDATION','DATA_CONVERSION_ERROR')", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = BindingResultErrorsResponse.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Error de validacion en el ID proporcionado (errorCode='ID_FORMAT_INVALID'))", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "404", description = "Not Found: No se encontro el vehiculo o cliente con el ID proporcionado (errorCodes='VEHICLE_NOT_FOUND_FOR_UPDATE','CLIENT_NOT_FOUND')", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = CustomErrorResponse.class))}),
        @ApiResponse(responseCode = "409", description = "Conflict: Error al intentar actualizar un 'Vehiculo' (errorCodes: 'FOREIGN_KEY_VIOLATION', 'UNIQUE_CONSTRAINT_VIOLATION', 'DATA_INTEGRITY_VIOLATION')", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<VehiculoResponse> update(@PathVariable String id, @Valid @RequestBody VehiculoEdit vehiculoEdit, BindingResult bindingResult) {
        // comprueba errores de validacion y si los hay lanza una BindingResultException con el errorCode
        BindingResultHelper.validateBindingResult(bindingResult, "VEHICLE_UPDATE_VALIDATION");
        // no hay error de validacion y procedemos a modificar el registro
        return ResponseEntity.ok(vehiculoService.update(new IdEntityLong(id).getValue(), vehiculoEdit));
    }

    /**
     * Elimina un vehiculo del sistema.
     *
     * @param id Id del vehiculo a eliminar.
     * @return Un codigo de estado HTTP 204 (NO CONTENT) si la operacion es exitosa.
     * @throws DataValidationException Si el formato del id es incorrecto.
     */
    @Operation(summary = "Elimina un registro de vehiculo del sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Vehiculo eliminado",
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
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Mensaje> delete(@PathVariable String id) {
        vehiculoService.delete(new IdEntityLong(id).getValue());
        return ResponseEntity.ok(new Mensaje("Borrado con exito"));
    }

    /**
     * Obtiene la lista completa de vehiculos.
     *
     * @return Una lista de objetos VehiculoList, junto con un codigo de estado HTTP 200 (OK).
     */
    @Operation(summary = "Devuelve la lista completa de vehiculos.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Lista de vehiculos obtenida con exito", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = VehiculoList.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_MECANICO')")
    public ResponseEntity<List<VehiculoList>> findAll() {
        return ResponseEntity.ok(vehiculoService.findAll());
    }

    @Operation(summary = "Devuelve la lista de vehiculos del cliente autenticado.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Lista de vehiculos obtenida con exito",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = VehiculoList.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @GetMapping("/mios")
    @PreAuthorize("hasAuthority('ROLE_CLIENTE')")
    public ResponseEntity<List<VehiculoList>> findAllMine() {
        String email = currentUserHelper.getCurrentUserEmail();
        return ResponseEntity.ok(vehiculoService.findAllByClienteEmail(email));
    }
}
