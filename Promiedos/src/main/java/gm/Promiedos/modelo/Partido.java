package gm.Promiedos.modelo;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Partido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPartido;
    @NotNull(message = "El equipo local es obligatorio")
    @ManyToOne
    @JoinColumn(name = "idEquipoLocal")
    private Equipo equipoLocal;
    @NotNull(message = "El equipo visitante es obligatorio")
    @ManyToOne
    @JoinColumn(name = "idEquipoVisitante")
    private Equipo equipoVisitante;
    private Integer golesLocal;
    private Integer golesVisitante;
    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;
    @NotNull(message = "El estado del partido es obligatorio")
    @Enumerated(EnumType.STRING)
    private EstadoPartido estadoPartido;
}
