package edu.alumno.yordan.taller_mecanico.helper;

import org.springframework.stereotype.Component;


//Analiza los mensajes de excepciones de integridad de datos
//Traduce mensajes mas "técnicos" de BD a códigos y mensajes normales para el usuario.

@Component
public class DataIntegrityViolationAnalyzer {

    public String analyzeErrorCode(String detailedMessage) {
        if (detailedMessage != null && detailedMessage.contains("foreign key")) {
            return "FOREIGN_KEY_VIOLATION";
        } else if (detailedMessage != null && detailedMessage.contains("unique constraint")) {
            return "UNIQUE_CONSTRAINT_VIOLATION";
        }
        return "DATA_INTEGRITY_VIOLATION";
    }

    public String analyzeUserMessage(String detailedMessage) {
        if (detailedMessage != null && detailedMessage.contains("foreign key")) {
            return "El valor de clave ajena proporcionado no existe en la tabla relacionada.";
        } else if (detailedMessage != null && detailedMessage.contains("unique constraint")) {
            return "Ya existe un registro con el mismo valor unico.";
        }
        return "Se produjo una violacion de integridad de datos. Revisa los datos de entrada.";
    }
}
