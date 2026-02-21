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
import edu.alumno.yordan.taller_mecanico.model.dto.ClienteEdit;
import edu.alumno.yordan.taller_mecanico.model.dto.ClienteList;
import edu.alumno.yordan.taller_mecanico.model.dto.ClienteResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.Mensaje;
import edu.alumno.yordan.taller_mecanico.security.CurrentUserHelper;
import edu.alumno.yordan.taller_mecanico.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    private final ClienteService clienteService;
    private final CurrentUserHelper currentUserHelper;

    /**
     * Crea un nuevo cliente en el sistema.
     *
     * @param clienteEdit Objeto que contiene los datos del cliente a crear. Debe cumplir con las validaciones definidas.
     * @param bindingResult Resultado de las validaciones de los datos proporcionados.
     * @return Un objeto ClienteResponse con los datos creados, junto con un codigo de estado HTTP 201 (CREATED).
     * @throws BindingResultException Si hay errores de validacion en el objeto clienteEdit.
     * @throws HttpMessageNotReadableException Si no coincide el tipo de dato de algun atributo y no se puede parsear.
     */
    @Operation(summary = "Crea un nuevo registro de tipo cliente en el sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Created: 'Cliente' creado exitosamente", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = ClienteResponse.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Errores de validacion en los datos proporcionados (errorCode='CLIENT_CREATE_VALIDATION','DATA_CONVERSION_ERROR')", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = BindingResultErrorsResponse.class)) }),
        @ApiResponse(responseCode = "409", description = "Conflict: Error al intentar crear un 'Cliente' (errorCodes: 'FOREIGN_KEY_VIOLATION', 'UNIQUE_CONSTRAINT_VIOLATION', 'DATA_INTEGRITY_VIOLATION')", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ClienteResponse> create(@Valid @RequestBody ClienteEdit clienteEdit, BindingResult bindingResult) {
        // comprueba errores de validacion y si los hay lanza una BindingResultException con el errorCode
        BindingResultHelper.validateBindingResult(bindingResult, "CLIENT_CREATE_VALIDATION");
        // no hay error de validacion y procedemos a crear el nuevo registro
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.create(clienteEdit));
    }

    /**
     * Obtiene los datos de un cliente a partir de su id.
     *
     * @param id Id del cliente a buscar.
     * @return Un objeto ClienteResponse con los datos del cliente, junto con un codigo de estado HTTP 200 (OK).
     * @throws DataValidationException Si el formato del id es incorrecto.
     * @throws EntityNotFoundException Si no se encuentra un cliente con el id especificado.
     */
    @Operation(summary = "Devuelve los datos de un cliente dado su ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Cliente encontrado con exito", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = ClienteResponse.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Error de validacion en el ID proporcionado (errorCode='ID_FORMAT_INVALID'))", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "404", description = "Not Found: No se encontro el cliente con el ID proporcionado (errorCode='CLIENT_NOT_FOUND')",  
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = CustomErrorResponse.class))}),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ClienteResponse> read(@PathVariable String id) {
        return ResponseEntity.ok(clienteService.read(new IdEntityLong(id).getValue()));
    }

    @Operation(summary = "Devuelve los datos del cliente autenticado.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Cliente encontrado con exito",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = ClienteResponse.class)) }),
        @ApiResponse(responseCode = "404", description = "Not Found: No se encontro el cliente autenticado (errorCode='CLIENT_NOT_FOUND')",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @GetMapping("/yo")
    @PreAuthorize("hasAuthority('ROLE_CLIENTE')")
    public ResponseEntity<ClienteResponse> readMe() {
        String email = currentUserHelper.getCurrentUserEmail();
        return ResponseEntity.ok(clienteService.readByEmail(email));
    }

    /**
     * Actualiza los datos de un cliente existente.
     *
     * @param id Id del cliente a actualizar.
     * @param clienteEdit Objeto que contiene los datos actualizados del cliente.
     * @param bindingResult Resultado de las validaciones de los datos proporcionados.
     * @return Un objeto ClienteResponse con los datos actualizados, junto con un codigo de estado HTTP 200 (OK).
     * @throws BindingResultException Si hay errores de validacion en el objeto clienteEdit.
     * @throws DataValidationException Si el formato del id es incorrecto.
     * @throws EntityNotFoundException Si no se encuentra un cliente con el id especificado.
     * @throws HttpMessageNotReadableException Si no coincide el tipo de dato de algun atributo y no se puede parsear.
     */
    @Operation(summary = "Actualiza los datos de un cliente existente en el sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Cliente actualizado con exito", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = ClienteResponse.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Errores de validacion en los datos proporcionados (errorCodes='CLIENT_UPDATE_VALIDATION','DATA_CONVERSION_ERROR')", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = BindingResultErrorsResponse.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Error de validacion en el ID proporcionado (errorCode='ID_FORMAT_INVALID'))", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "404", description = "Not Found: No se encontro el cliente con el ID proporcionado (errorCode='CLIENT_NOT_FOUND_FOR_UPDATE')", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = CustomErrorResponse.class))}),
        @ApiResponse(responseCode = "409", description = "Conflict: Error al intentar actualizar un 'Cliente' (errorCodes: 'FOREIGN_KEY_VIOLATION', 'UNIQUE_CONSTRAINT_VIOLATION', 'DATA_INTEGRITY_VIOLATION')", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ClienteResponse> update(@PathVariable String id, @Valid @RequestBody ClienteEdit clienteEdit, BindingResult bindingResult) {
        // comprueba errores de validacion y si los hay lanza una BindingResultException con el errorCode
        BindingResultHelper.validateBindingResult(bindingResult, "CLIENT_UPDATE_VALIDATION");
        // no hay error de validacion y procedemos a modificar el registro
        return ResponseEntity.ok(clienteService.update(new IdEntityLong(id).getValue(), clienteEdit));
    }

    /**
     * Elimina un cliente del sistema.
     *
     * @param id Id del cliente a eliminar.
     * @return Un codigo de estado HTTP 204 (NO CONTENT) si la operacion es exitosa.
     * @throws DataValidationException Si el formato del id es incorrecto.
     */
    @Operation(summary = "Elimina un registro de cliente del sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Cliente eliminado",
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
        clienteService.delete(new IdEntityLong(id).getValue());
        return ResponseEntity.ok(new Mensaje("Borrado con exito"));
    }

    /**
     * Obtiene la lista completa de clientes.
     *
     * @return Una lista de objetos ClienteList, junto con un codigo de estado HTTP 200 (OK).
     */
    @Operation(summary = "Devuelve la lista completa de clientes.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Lista de clientes obtenida con exito", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = ClienteList.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @GetMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<List<ClienteList>> findAll() {
        return ResponseEntity.ok(clienteService.findAll());
    }
}
