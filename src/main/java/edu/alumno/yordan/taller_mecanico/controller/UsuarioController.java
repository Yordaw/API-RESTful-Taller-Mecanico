package edu.alumno.yordan.taller_mecanico.controller;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import edu.alumno.yordan.taller_mecanico.exception.BindingResultErrorsResponse;
import edu.alumno.yordan.taller_mecanico.exception.BindingResultException;
import edu.alumno.yordan.taller_mecanico.exception.CustomErrorResponse;
import edu.alumno.yordan.taller_mecanico.exception.DataValidationException;
import edu.alumno.yordan.taller_mecanico.exception.EntityAlreadyExistsException;
import edu.alumno.yordan.taller_mecanico.exception.EntityNotFoundException;
import edu.alumno.yordan.taller_mecanico.helper.BindingResultHelper;
import edu.alumno.yordan.taller_mecanico.model.dto.Mensaje;
import edu.alumno.yordan.taller_mecanico.security.dto.UsuarioInfo;
import edu.alumno.yordan.taller_mecanico.security.dto.UsuarioResponse;
import edu.alumno.yordan.taller_mecanico.security.dto.UsuarioUpdateRequest;
import edu.alumno.yordan.taller_mecanico.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Obtiene la información de un usuario dado su nickname.
     *
     * @param nickname Nickname del usuario a buscar.
     * @return Un objeto UsuarioInfo con los datos del usuario, junto con un codigo de estado HTTP 200 (OK).
     * @throws EntityNotFoundException Si no existe un usuario con el nickname especificado.
     */
    @Operation(summary = "Devuelve la información de un usuario dado su nickname.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Usuario encontrado exitosamente", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = UsuarioInfo.class)) }),
        @ApiResponse(responseCode = "404", description = "Not Found: No se encontró el usuario con el nickname proporcionado (errorCode='USER_NOT_FOUND')", 
        content = { @Content(mediaType = "application/json", 
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @GetMapping("/byNickname/{nickname}")
    public ResponseEntity<UsuarioInfo> getUsuarioInfo(@PathVariable("nickname") String nickname) {
        Optional<UsuarioInfo> usuarioInfo = usuarioService.getInfoByNickname(nickname);
        return usuarioInfo.map(ResponseEntity::ok).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    /**
     * Actualiza los datos de un usuario existente.
     *
     * @param id Id del usuario a actualizar.
     * @param request Datos actualizados del usuario.
     * @param bindingResult Resultado de las validaciones de los datos proporcionados.
     * @return Un objeto UsuarioResponse con los datos actualizados.
     * @throws BindingResultException Si hay errores de validacion.
     * @throws EntityNotFoundException Si el usuario no existe.
     * @throws EntityAlreadyExistsException Si el email ya existe.
     * @throws DataValidationException Si el rol no es valido o no existe.
     */
    @Operation(summary = "Actualiza los datos de un usuario existente.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Usuario actualizado con exito",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = UsuarioResponse.class)) }),
        @ApiResponse(responseCode = "400", description = "Bad Request: Errores de validacion en los datos proporcionados (errorCodes='USER_UPDATE_VALIDATION','ROLE_INVALID','ROLE_NOT_FOUND')",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = BindingResultErrorsResponse.class)) }),
        @ApiResponse(responseCode = "404", description = "Not Found: No se encontro el usuario (errorCode='USER_NOT_FOUND')",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "409", description = "Conflict: Email duplicado (errorCode='USER_EMAIL_ALREADY_EXISTS')",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<UsuarioResponse> update(@PathVariable Long id,
            @Valid @RequestBody UsuarioUpdateRequest request,
            BindingResult bindingResult) {
        BindingResultHelper.validateBindingResult(bindingResult, "USER_UPDATE_VALIDATION");
        return ResponseEntity.ok(usuarioService.update(id, request));
    }

    /**
     * Elimina un usuario existente.
     *
     * @param id Id del usuario a eliminar.
     * @return Codigo HTTP 204 (No Content).
     */
    @Operation(summary = "Elimina un usuario existente.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OK: Usuario eliminado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = Mensaje.class)) }),
        @ApiResponse(responseCode = "403", description = "Forbidden: Acceso denegado",
        content = { @Content(mediaType = "application/json",
        schema = @Schema(implementation = CustomErrorResponse.class)) })
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Mensaje> delete(@PathVariable Long id) {
        usuarioService.delete(id);
        return ResponseEntity.ok(new Mensaje("Borrado con exito"));
    }
}
