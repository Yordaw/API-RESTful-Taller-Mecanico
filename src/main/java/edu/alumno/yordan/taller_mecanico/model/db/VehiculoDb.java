package edu.alumno.yordan.taller_mecanico.model.db;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/* Aquí en los regex para las matrículas tuve que usar ayuda de la IA ya que no 
* conseguia hacerlos perfectos por mi mismo y se colaban formatos mal escritos*
*/
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "vehiculos")
public class VehiculoDb {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotNull(message = "El cliente no puede estar vacio")
    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteDb cliente;

    @NotBlank(message = "La matricula no puede estar vacia")
    @Pattern(regexp = "^([A-Z]{1,2}\\s?\\d{4}\\s?[A-Z]{2}|\\d{4}\\s?[A-Z]{3})$", 
             message = "La matricula debe tener formato valido (pre-2000: M 1234 AB, post-2000: 1234ABC)")
    @Column(nullable = false, unique = true, length = 15)
    private String matricula;

    @NotBlank(message = "El VIN no puede estar vacio")
    @Pattern(regexp = "^[A-HJ-NPR-Z0-9]{17}$", 
             message = "El VIN debe tener exactamente 17 caracteres sin I, O o Q")
    @Column(nullable = false, unique = true, length = 17)
    private String vin;

    @NotBlank(message = "La marca no puede estar vacia")
    @Size(min = 2, max = 100, message = "La marca debe tener entre 2 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String marca;

    @NotBlank(message = "El modelo no puede estar vacio")
    @Size(min = 1, max = 100, message = "El modelo debe tener entre 1 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String modelo;


    @NotNull(message = "El anio no puede estar vacio") //Lo dejo sin ñ en todos lados.. espero
    @Min(value = 1900, message = "El anio debe ser mayor o igual a 1900")
    @Column(nullable = false)
    private Integer anio;

    @NotNull(message = "El kilometraje no puede estar vacio")
    @Min(value = 0, message = "El kilometraje debe ser mayor o igual a 0")
    @Column(nullable = false)
    private Integer kilometraje;

    @Column(name = "fecha_alta", insertable = false, updatable = false)
    private LocalDate fechaAlta;
}
