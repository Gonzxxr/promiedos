package gm.Promiedos.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Jugador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idJugador;
    @NotBlank(message ="El nombre del jugador es obligatorio")
    private String nombreJugador;
    @NotBlank(message ="El apellido del jugador es obligatorio")
    private String apellidoJugador;
    @NotBlank(message ="La posición del jugador es obligatoria")
    private String posicion;
    @NotNull(message ="El dorsal del jugador es obligatorio")
    private Integer dorsal;
    @NotNull(message = "El equipo del jugador es obligatorio")
    @ManyToOne
    @JoinColumn(name = "idEquipo")
    private Equipo equipo;
}
