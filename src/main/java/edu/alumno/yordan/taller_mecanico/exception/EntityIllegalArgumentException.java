package edu.alumno.yordan.taller_mecanico.exception;

import lombok.Getter;

/**
 * Se lanza cuando se intenta modificar un campo que es "inmutable"
 * por ejemplo:cambiar DNI de cliente, cambiar matricula o VIN de vehículo.
 * Retorna HTTP 400
 */

@Getter
public class EntityIllegalArgumentException extends RuntimeException{
    private final String errorCode;

    public EntityIllegalArgumentException(String errorCode, String message){
        super(message);
        this.errorCode = errorCode;
    }
}
