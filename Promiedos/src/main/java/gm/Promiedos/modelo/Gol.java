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
public class Gol {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idGol;
    @NotNull(message = "El jugador es obligatorio")
    @ManyToOne
    @JoinColumn(name = "idJugador")
    private Jugador jugador;
    @NotNull(message = "El partido es obligatorio")
    @ManyToOne
    @JoinColumn(name = "idPartido")
    private Partido partido;
    @NotNull(message = "El tipo de gol es obligatorio")
    @Enumerated(EnumType.STRING)
    private TipoGol tipoGol;
}
