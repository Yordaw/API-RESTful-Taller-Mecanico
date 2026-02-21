package edu.alumno.yordan.taller_mecanico.exception;

import lombok.Getter;

/**
 * Se lanza cuando los parámetros del filtro o del ordenamiento en una consulta de lista no son validos
 * Retorna HTTP 400
 */

@Getter
public class FiltroException extends RuntimeException {
    private final String errorCode;
    private final String message;
    private final String detailedMessage;

    public FiltroException(String errorCode, String message, String detailedMessage) {
        super(message);
        this.errorCode = errorCode;
        this.message = message;
        this.detailedMessage = detailedMessage;
    }
}
