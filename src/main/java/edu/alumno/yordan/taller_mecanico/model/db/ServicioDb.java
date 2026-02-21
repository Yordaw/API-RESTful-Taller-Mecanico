package edu.alumno.yordan.taller_mecanico.model.db;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import edu.alumno.yordan.taller_mecanico.model.enums.EstadoServicio;
import edu.alumno.yordan.taller_mecanico.model.enums.TipoServicio;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "servicios")
public class ServicioDb {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El vehiculo no puede estar vacio")
    @ManyToOne
    @JoinColumn(name = "vehiculo_id", nullable = false)
    private VehiculoDb vehiculo;

    @NotNull(message = "El mecanico no puede estar vacio")
    @ManyToOne
    @JoinColumn(name = "mecanico_id", nullable = false)
    private UsuarioDb mecanico;

    @NotNull(message = "El tipo de servicio no puede estar vacio")
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_servicio", nullable = false, length = 20)
    private TipoServicio tipoServicio;


    @NotBlank(message = "La descripcion no puede estar vacia")
    @Column(nullable = false)
    private String descripcion;

    @Column(name = "fecha", insertable = false)
    private LocalDateTime fecha;

    @NotNull(message = "Las horas trabajadas no pueden estar vacias")
    @DecimalMin(value = "0.0", inclusive = true, message = "Las horas trabajadas deben ser mayores o iguales a 0")
    @Column(name = "horas_trabajadas", nullable = false)
    private BigDecimal horasTrabajadas;


    @NotNull(message = "La tarifa por hora no puede estar vacia")
    @DecimalMin(value = "0.01", inclusive = true, message = "La tarifa por hora debe ser mayor que 0")
    @Column(name = "tarifa_hora", nullable = false)
    private BigDecimal tarifaHora;

    @NotNull(message = "El estado no puede estar vacio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private EstadoServicio estado;


    
    @Column(name = "total_mano_obra", insertable = false, updatable = false)
    private BigDecimal totalManoObra;
}
