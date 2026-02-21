package edu.alumno.yordan.taller_mecanico.exception;

import lombok.Getter;

/**
 * Se lanza cuando falla la validacipn de formato o tipo de datos.
 * Ejemplos: el formato del ID esta mal, el rol es invalido, conversión de tipo fallida.
 * Retorna HTTP 400
 */
@Getter
public class DataValidationException extends RuntimeException{

    private final String errorCode;

    public DataValidationException(String errorCode, String message){
        super(message);
        this.errorCode = errorCode;
    }
}
