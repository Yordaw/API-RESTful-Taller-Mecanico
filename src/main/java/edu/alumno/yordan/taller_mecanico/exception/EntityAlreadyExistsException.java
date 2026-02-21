package edu.alumno.yordan.taller_mecanico.exception;

import lombok.Getter;

/**
 * Se lanza cuando se intenta crear una entidad con una restricción unica que ya existe
 * Por ejemplo: DNI duplicado, Matrícula duplicada, VIN duplicado.
 * Retorna HTTP 409
 */


@Getter
public class EntityAlreadyExistsException extends RuntimeException{
    private final String errorCode;

    public EntityAlreadyExistsException(String errorCode, String message){
        super(message);
        this.errorCode = errorCode;
    }
}
