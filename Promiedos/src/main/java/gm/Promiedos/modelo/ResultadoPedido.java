package gm.Promiedos.modelo;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ResultadoPedido {
    @NotNull(message = "Los goles del local son obligatorios")
    private Integer golesLocal;
    @NotNull(message = "Los goles del visitante son obligatorios")
    private Integer golesVisitante;
}
