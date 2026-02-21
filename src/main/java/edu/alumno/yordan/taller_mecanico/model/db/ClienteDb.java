package edu.alumno.yordan.taller_mecanico.model.db;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Me informé y vi que la anotacion @NotBlank es mas restrictiva y se usa más en strings 
* y @NotNull para otro tipo de datos. Lo vi en el proyecto 03_Spring_Security_JWT en el archivo "NuevoUsuario" quise utilizarlo.
*/
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "clientes")
public class ClienteDb {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "El nombre no puede estar vacio")
    @Size(min = 2, max = 255, message = "El nombre debe tener entre 2 y 255 caracteres")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "Los apellidos no pueden estar vacios")
    @Size(min = 2, max = 255, message = "Los apellidos deben tener entre 2 y 255 caracteres")
    @Column(nullable = false)
    private String apellidos;

    @NotBlank(message = "El DNI no puede estar vacio")
    @Pattern(regexp = "[0-9]{8}[A-Za-z]{1}", message = "El DNI debe tener 8 numeros y una letra")
    @Column(nullable = false, unique = true, length = 9)
    private String dni;

    @Email(message = "El email debe tener un formato valido")
    @Column(unique = true)
    private String email;

    
    @NotBlank(message = "El telefono no puede estar vacio")
    @Size(max = 20, message = "El telefono no puede tener mas de 20 caracteres")
    @Column(nullable = false, length = 20)
    private String telefono;

    @Size(max = 500, message = "La direccion no puede tener mas de 500 caracteres")
    @Column(length = 500)
    private String direccion;

    @Column(name = "fecha_registro", insertable = false, updatable = false)
    private LocalDateTime fechaRegistro;
}
