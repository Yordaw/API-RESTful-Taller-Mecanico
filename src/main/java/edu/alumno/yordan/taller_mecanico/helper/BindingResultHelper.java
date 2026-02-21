package edu.alumno.yordan.taller_mecanico.helper;

import java.util.HashMap;
import java.util.Map;

import edu.alumno.yordan.taller_mecanico.exception.BindingResultException;
import org.springframework.validation.BindingResult;


 //Es una Utilidad para validar BindingResult y sacar errores de validación de @Valid.
public class BindingResultHelper {
    private BindingResultHelper() {
        // Constructor privado para prevenir instanciacion
        throw new UnsupportedOperationException("Esta clase no puede ser instanciada.");
    }

    /**
     * Extrae los errores de validacion de un BindingResult y los organiza en un
     * mapa.
     *
     * @param bindingResult Resultado de la validacion, tipicamente asociado con
     *                      anotaciones como @Valid.
     * @return Un mapa donde las claves son los nombres de los campos y los valores
     *         son los mensajes de error.
     */
    public static Map<String, String> extractErrors(BindingResult bindingResult) {
        Map<String, String> errors = new HashMap<>();
        bindingResult.getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
        return errors;
    }

    /**
     * Valida el resultado de la vinculacion (binding) de un objeto y lanza una
     * excepcion si se detectan errores de validacion.
     *
     * @param bindingResult El objeto {@link BindingResult} que contiene los
     *                      resultados de la validacion realizada por el
     *                      framework Spring.
     * @param errorCode     Un codigo de error personalizado que identifica el
     *                      contexto o tipo de validacion que fallo.
     * @throws BindingResultException Si se detectan errores de validacion, lanza
     *                                 una excepcion con el codigo de error
     *                                 proporcionado y un mapa de los errores
     *                                 especificos.
     */
    public static void validateBindingResult(BindingResult bindingResult, String errorCode) {
        if (bindingResult.hasErrors()) {
            throw new BindingResultException(errorCode, BindingResultHelper.extractErrors(bindingResult));
        }
    }

}
