package edu.alumno.yordan.taller_mecanico.exception;

import lombok.Getter;

/**
 * Se lanza cuando no se encuentra una entidad en la BD
 * Se usa en operaciones de lectura, actualización o eliminacion cuando el ID no existe
 * Retorna HTTP 404
 */
@Getter
public class EntityNotFoundException extends RuntimeException{
    private final String errorCode;

    public EntityNotFoundException(String errorCode, String message){
        super(message);
        this.errorCode = errorCode;
    }
}
