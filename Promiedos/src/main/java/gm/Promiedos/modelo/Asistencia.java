package gm.Promiedos.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Asistencia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAsistencia;
    @NotNull(message = "El jugador es obligatorio")
    @ManyToOne
    @JoinColumn(name = "idJugador")
    private Jugador jugador;
    @NotNull(message = "El partido es obligatorio")
    @ManyToOne
    @JoinColumn(name = "idPartido")
    private Partido partido;
}
