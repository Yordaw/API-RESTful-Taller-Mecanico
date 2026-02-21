package edu.alumno.yordan.taller_mecanico.model.dto;

import edu.alumno.yordan.taller_mecanico.model.enums.TipoOperacionBusqueda;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class FiltroBusqueda {
    @Size(min = 1, message = "Debe especificar un atributo")
    private String atributo;

    @NotNull(message = "Debe especificar una operacion")
    private TipoOperacionBusqueda operacion;

    @NotNull(message = "El valor no puede estar vacio")
    private Object valor;
}
